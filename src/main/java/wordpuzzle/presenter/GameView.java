package wordpuzzle.presenter;

public interface GameView {

    void setListener(Listener listener);

    /** Полная перерисовка: новое слово — новые панели. */
    void showRound(RoundViewModel viewModel);

    /** Точечное обновление состояния того же слова. */
    void updateRound(RoundViewModel viewModel);

    /** Все слова пройдены — показать финальный экран «Победа». */
    void showVictory();

    interface Listener {
        void onLetterSelected(int poolIndex);
        void onPositionSelected(int positionIndex);
    }
}
