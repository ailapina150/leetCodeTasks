package sortingrace;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Окно игры «Гонка сортировки».
 * <p>
 * Только UI: рисует карты, ловит клики, обновляет статус.
 * Логика — в SortingRace. Вид карты — в CardView.
 */
public class SortingRaceView {

    private final JFrame frame;
    private final JLabel statusLabel;
    private final JPanel boardPanel;
    private final int handSize;;
    private SortingRace game;
    private CardView[] cardViews;

    public SortingRaceView(SortingRace game, int handSize) {
        this.game = game;
        this.handSize = handSize;
        this.frame = new JFrame("Sorting Race — Cards ♠♥♦♣");
        this.statusLabel = new JLabel("Обменов: 0", SwingConstants.CENTER);
        this.boardPanel = new JPanel();
        buildUI();
    }

    public void show() {
        frame.setVisible(true);
    }

    private void buildUI() {
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addBoardPanel();
        addStatusLabel();
        addNewGamePanel();
        frame.pack();
    }

    private void addStatusLabel() {
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(statusLabel, BorderLayout.SOUTH);
    }

    private void addBoardPanel() {
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(boardPanel, BorderLayout.CENTER);
        addCards();
    }

    private void addCards() {
        cardViews = new CardView[handSize];
        for (int i = 0; i < handSize; i++) {
            cardViews[i] = new CardView(game.getCards()[i]);
            cardViews[i].button().addActionListener(cardClickListener(i));
            boardPanel.add(cardViews[i].button());
        }
    }

    private void addNewGamePanel() {
        JPanel newGamePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton newGame = new JButton("Новая игра");
        newGame.addActionListener(newGameButtonListener());
        newGamePanel.add(newGame);
        frame.add(newGamePanel, BorderLayout.NORTH);
    }

    private ActionListener cardClickListener(int idx) {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (game.isSorted()) return;
                if (idx >= cardViews.length - 1) return;
                game.swapAdjacent(idx);
                refresh();            }
        };
    }

    private ActionListener newGameButtonListener() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game = new SortingRace(Deck.randomHand(handSize));
                refresh();
            }
        };
    }

    private void refresh() {
        for (int i = 0; i < cardViews.length; i++) {
            cardViews[i].setCard(game.getCards()[i]);
        }
        if (game.isSorted()) {
            statusLabel.setText("Победа! Ходов " + game.getSwaps() + ". Рекорд" + game.getMinSwaps());
        } else {
            statusLabel.setText("Обменов: " + game.getSwaps());
        }
    }
}