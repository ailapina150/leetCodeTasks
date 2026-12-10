package wordpuzzle.view;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {
    private final JLabel titleLabel;
    private final JLabel translationLabel;

    public HeaderPanel() {
        setLayout(new GridLayout(2, 1));
        titleLabel = new JLabel("", SwingConstants.CENTER);
        translationLabel = new JLabel("", SwingConstants.CENTER);
        translationLabel.setFont(translationLabel.getFont().deriveFont(Font.BOLD, 20f));
        add(titleLabel);
        add(translationLabel);
    }

    public void setTitle(String text) {
        titleLabel.setText(text);
    }

    public void setTranslation(String text) {
        translationLabel.setText("Перевод: " + text);
    }

    public void clear() {
        titleLabel.setText("");
        translationLabel.setText("");
    }
}
