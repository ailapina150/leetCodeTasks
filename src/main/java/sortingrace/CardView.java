package sortingrace;

import javax.swing.*;
import java.awt.*;


public record CardView(JButton button) {

    public CardView(Card card) {
        this(new JButton());
        button.setFont(new Font("Arial Unicode MS", Font.BOLD, 18));
        button.setPreferredSize(new Dimension(70, 110));
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        setCard(card);
    }

    public void setCard(Card card) {
        button.setText(card.toString());
        button.setForeground(card.suit().isRed() ? Color.RED : Color.BLACK);
    }
}
