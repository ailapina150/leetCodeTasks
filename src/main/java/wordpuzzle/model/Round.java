package wordpuzzle.model;

public class Round {
    private final WordPair pair;
    private final LetterPool pool;
    private final WordProgress progress;

    public Round(WordPair pair, char[] shuffledLetters) {
        this.pair = pair;
        this.pool = new LetterPool(shuffledLetters);
        this.progress = new WordProgress(pair);
    }

    public WordPair getPair() { return pair; }

    public int wordLength() { return progress.length(); }
    public boolean isFull() { return progress.isFull(); }
    public char letterAtPosition(int i) { return progress.charAt(i); }
    public boolean isPositionFilled(int i) { return progress.isFilledAt(i); }

    public int poolSize() { return pool.size(); }
    public char poolLetterAt(int i) { return pool.letterAt(i); }
    public boolean isPoolLetterUsed(int i) { return pool.isUsed(i); }

    /** Взять букву из пула → поставить в следующую позицию. */
    public boolean takeLetter(int poolIndex) {
        if (progress.isFull()) return false;
        if (!pool.take(poolIndex)) return false;
        progress.push(pool.letterAt(poolIndex));
        return true;
    }

    /** Снять буквы с позиции index и правее, вернув их в пул. */
    public boolean releaseFrom(int index) {
        if (!progress.isFilledAt(index)) return false;
        char[] removed = progress.removeFrom(index);
        for (char c : removed) {
            pool.giveBack(c);
        }
        return true;
    }

    public boolean isCorrect() { return progress.isCorrect(); }
    public int firstMismatchIndex() { return progress.firstMismatchIndex(); }
}
