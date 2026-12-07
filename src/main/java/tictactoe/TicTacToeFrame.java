package tictactoe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame {
    private final JFrame frame = new JFrame("Крестики-нолики");
    private final JButton[] cells = new JButton[9];
    private final JLabel statusLabel = new JLabel("Ход: X");
    private final GameLogic logic = new GameLogic();

    public TicTacToeFrame() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);
        frame.setLocationRelativeTo(null);
        frame.add(createGridPanel(), BorderLayout.CENTER);
        frame.add(createStatusPanel(), BorderLayout.SOUTH);
    }

    public void show() {
        frame.setVisible(true);
    }

    private JPanel createGridPanel() {
        JPanel gridPanel = new JPanel(new GridLayout(3, 3));
        gridPanel.setBorder(BorderFactory.createLoweredBevelBorder());
        for (int i = 0; i < 9; i++) {
            cells[i] = new JButton("");
            cells[i].addActionListener(createCellListener(i));
            cells[i].setFont(new Font("Arial", Font.BOLD, 72));
            cells[i].setFocusPainted(false);
            gridPanel.add(cells[i]);
        }
        return gridPanel;
    }

    private ActionListener createCellListener(final int index) {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (logic.makeMove(index)) {
                    refresh();
                    if (logic.isGameOver()) onGameEnd();
                }
            }
        };
    }

    private JPanel createStatusPanel() {
        JPanel statusPanel = new JPanel(new FlowLayout());
        JButton newGame = new JButton("Новая игра");
        newGame.addActionListener(createButtonListener());
        statusPanel.add(statusLabel);
        statusPanel.add(newGame);
        return statusPanel;
    }

    private ActionListener createButtonListener() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logic.reset();
                for (JButton b : cells) b.setText("");
                statusLabel.setText("Ход: X");
            }
        };
    }

    private void refresh() {
        for (int i = 0; i < 9; i++) {
            Player p = logic.getCell(i);
            cells[i].setText(p == null ? "" : p.name());
            cells[i].setBackground(null);          // ← сброс фона у всех
        }
        int[] line = logic.getWinningLine();
        if (line != null) {
            for (int idx : line) {
                cells[idx].setBackground(Color.YELLOW);   // ← подсветка
            }
        }
        statusLabel.setText("Ход: " + logic.getCurrent().name());

    }

    private void onGameEnd() {
        Player p = logic.getWinner();
        if (p != null) {
            JOptionPane.showMessageDialog(frame, "Победил " + p.name());
        } else {
            JOptionPane.showMessageDialog(frame, "Ничья");
        }
    }
}
