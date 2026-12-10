package wordpuzzle.view;

import wordpuzzle.presenter.GameView;
import wordpuzzle.presenter.RoundViewModel;

import javax.swing.*;
import java.awt.*;

public class SwingGameView extends JPanel implements GameView {

    private final HeaderPanel header = new HeaderPanel();
    private final WordPanel wordPanel;
    private final LetterButtonsPanel lettersPanel;

    private Listener listener;

    public SwingGameView() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        wordPanel = new WordPanel(index -> {
            if (listener != null) listener.onPositionSelected(index);
        });
        lettersPanel = new LetterButtonsPanel(buttonIndex -> {
            if (listener != null) listener.onLetterSelected(buttonIndex);
        });

        add(header, BorderLayout.NORTH);
        add(wordPanel, BorderLayout.CENTER);
        add(lettersPanel, BorderLayout.SOUTH);
    }

    @Override
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    @Override
    public void showRound(RoundViewModel viewModel) {
        header.setTitle("Слово " + viewModel.currentNumber() + " из " + viewModel.total());
        header.setTranslation(viewModel.translation());
        wordPanel.build(viewModel.wordLength());
        lettersPanel.build(viewModel.poolLetters());
        lettersPanel.setVisible(true);
        updateRound(viewModel);
    }

    @Override
    public void updateRound(RoundViewModel viewModel) {
        for (int i = 0; i < wordPanel.length(); i++) {
            boolean filled = viewModel.positionFilled()[i];
            wordPanel.setCell(i, filled ? viewModel.positionLetters()[i] : '\0', filled);
        }
        for (int i = 0; i < lettersPanel.count(); i++) {
            lettersPanel.setButtonVisible(i, !viewModel.poolUsed()[i]);
        }
    }

    @Override
    public void showVictory() {
        header.clear();
        lettersPanel.setVisible(false);
        wordPanel.showMessage("Победа!");
    }
}
