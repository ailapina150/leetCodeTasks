package wordpuzzle.view;

import javax.swing.*;
import java.awt.*;

public class WordPanel extends JPanel {

    public interface CellClickListener {
        void onCellClicked(int index);
    }

    private final CellClickListener listener;
    private final FlowLayout cellsLayout = new FlowLayout(FlowLayout.CENTER, 6, 6);
    private JButton[] cells = new JButton[0];

    public WordPanel(CellClickListener listener) {
        this.listener = listener;
        setLayout(cellsLayout);
    }

    public void build(int length) {
        removeAll();
        setLayout(cellsLayout);
        cells = new JButton[length];
        for (int i = 0; i < length; i++) {
            final int index = i;
            JButton cell = new JButton();
            cell.setPreferredSize(new Dimension(60, 60));
            cell.setFont(cell.getFont().deriveFont(Font.BOLD, 20f));
            cell.setFocusPainted(false);
            cell.addActionListener(e -> listener.onCellClicked(index));
            cells[i] = cell;
            add(cell);
        }
        revalidate();
        repaint();
    }

    public void setCell(int index, char letter, boolean filled) {
        if (index < 0 || index >= cells.length) return;
        cells[index].setText(filled ? String.valueOf(letter) : "");
        cells[index].setEnabled(filled);
    }

    public int length() {
        return cells.length;
    }

    /**
     * Показать крупную надпись по центру панели (например, «Победа»).
     */
    public void showMessage(String message) {
        removeAll();
        setLayout(new BorderLayout());
        JLabel label = new JLabel(message, SwingConstants.CENTER);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 48f));
        add(label, BorderLayout.CENTER);
        cells = new JButton[0];
        revalidate();
        repaint();
    }
}

