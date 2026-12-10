package wordpuzzle.model;

public class GameSession {
    private final WordDeck deck;
    private final Shuffler shuffler;
    private Round round;
    private boolean finished;

    public GameSession(WordDeck deck, Shuffler shuffler) {
        this.deck = deck;
        this.shuffler = shuffler;
        this.finished = !deck.hasCurrent();
        if (!finished) {
            startCurrentWord();
        }
    }

    private void startCurrentWord() {
        WordPair pair = deck.current();
        char[] shuffled = shuffler.shuffle(pair.original());
        round = new Round(pair, shuffled);
    }

    public boolean isFinished() { return finished; }
    public Round getRound() { return round; }
    public int currentNumber() { return deck.currentNumber(); }
    public int total() { return deck.total(); }

    /**
     * Нажали букву пула. Возвращает результат хода —
     * чтобы презентер решил, что делать дальше.
     */
    public MoveResult pressPoolLetter(int poolIndex) {
        if (finished || round == null) return MoveResult.IGNORED;
        if (!round.takeLetter(poolIndex)) return MoveResult.IGNORED;

        if (!round.isFull()) return MoveResult.UPDATED;

        if (round.isCorrect()) {
            return MoveResult.WORD_SOLVED;
        } else {
            int bad = round.firstMismatchIndex();
            if (bad >= 0) round.releaseFrom(bad);
            return MoveResult.MISTAKE_CLEARED;
        }
    }

    /** Клик по позиции слова. */
    public MoveResult pressPosition(int index) {
        if (finished || round == null) return MoveResult.IGNORED;
        return round.releaseFrom(index) ? MoveResult.UPDATED : MoveResult.IGNORED;
    }

    /**
     * Перейти к следующему слову. Вызывается презентером
     * только после того, как пользователь согласился.
     * Возвращает false, если больше слов нет.
     */
    public boolean advanceToNextWord() {
        deck.advance();
        if (!deck.hasCurrent()) {
            finished = true;
            round = null;
            return false;
        }
        startCurrentWord();
        return true;
    }
}
