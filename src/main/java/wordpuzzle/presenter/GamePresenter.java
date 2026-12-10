package wordpuzzle.presenter;

import wordpuzzle.model.GameSession;
import wordpuzzle.model.MoveResult;
import wordpuzzle.model.Round;

public class GamePresenter implements GameView.Listener {

    private static final int VICTORY_PAUSE_MS = 1000;

    private final GameSession session;
    private final GameView view;
    private final Delayer delayer;

    public GamePresenter(GameSession session, GameView view, Delayer delayer) {
        this.session = session;
        this.view = view;
        this.delayer = delayer;
        view.setListener(this);
        initialRender();
    }

    private void initialRender() {
        if (session.isFinished()) view.showVictory();
        else view.showRound(buildViewModel());
    }

    @Override
    public void onLetterSelected(int poolIndex) {
        handle(session.pressPoolLetter(poolIndex));
    }

    @Override
    public void onPositionSelected(int positionIndex) {
        handle(session.pressPosition(positionIndex));
    }

    private void handle(MoveResult result) {
        if (result == MoveResult.IGNORED) return;
        if (result == MoveResult.UPDATED || result == MoveResult.MISTAKE_CLEARED) {
            view.updateRound(buildViewModel());
            return;
        }
        if (result == MoveResult.WORD_SOLVED) {
            handleSolved();
        }
    }

    private void handleSolved() {
        // показываем слово собранным целиком (updateRound уже вызван
        // не был — вызываем явно, чтобы игрок увидел правильное слово)
        view.updateRound(buildViewModel());

        // через паузу — переход к следующему слову или финальный экран
        delayer.delay(VICTORY_PAUSE_MS, new Runnable() {
            @Override
            public void run() {
                boolean hasNext = session.advanceToNextWord();
                if (hasNext) view.showRound(buildViewModel());
                else view.showVictory();
            }
        });
    }

    private RoundViewModel buildViewModel() {
        Round r = session.getRound();
        int wordLen = r.wordLength();
        char[] posLetters = new char[wordLen];
        boolean[] posFilled = new boolean[wordLen];
        for (int i = 0; i < wordLen; i++) {
            posFilled[i] = r.isPositionFilled(i);
            posLetters[i] = posFilled[i] ? r.letterAtPosition(i) : '\0';
        }
        int poolSize = r.poolSize();
        char[] poolLetters = new char[poolSize];
        boolean[] poolUsed = new boolean[poolSize];
        for (int i = 0; i < poolSize; i++) {
            poolLetters[i] = r.poolLetterAt(i);
            poolUsed[i] = r.isPoolLetterUsed(i);
        }
        return new RoundViewModel(
                session.currentNumber(),
                session.total(),
                r.getPair().translation(),
                posLetters, posFilled,
                poolLetters, poolUsed);
    }
}