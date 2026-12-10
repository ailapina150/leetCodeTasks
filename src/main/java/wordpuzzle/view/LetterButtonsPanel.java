package wordpuzzle.view;

import javax.swing.*;
import java.awt.*;

public class LetterButtonsPanel extends JPanel {

    public interface LetterClickListener {
        void onLetterClicked(int buttonIndex);
    }

    private final LetterClickListener listener;
    private LetterButton[] buttons = new LetterButton[0];

    public LetterButtonsPanel(LetterClickListener listener) {
        this.listener = listener;
        setLayout(new FlowLayout(FlowLayout.CENTER, 6, 6));
    }

    public void build(char[] letters) {
        removeAll();
        buttons = new LetterButton[letters.length];
        for (int i = 0; i < letters.length; i++) {
            final int buttonIndex = i;
            LetterButton btn = new LetterButton(letters[i]);
            btn.setPreferredSize(new Dimension(60, 60));
            btn.setFont(btn.getFont().deriveFont(Font.BOLD, 20f));
            btn.setFocusPainted(false);
            btn.addActionListener(_ -> listener.onLetterClicked(buttonIndex));
            buttons[i] = btn;
            add(btn);
        }
        revalidate();
        repaint();
    }

    public void setButtonVisible(int index, boolean visible) {
        if (index < 0 || index >= buttons.length) return;
        buttons[index].setVisible(visible);
    }

    public int count() { return buttons.length; }

    public static class LetterButton extends JButton {
        public LetterButton(char letter) {
            super(String.valueOf(letter));
        }
    }
}
