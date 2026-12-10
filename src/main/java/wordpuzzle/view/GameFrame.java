package wordpuzzle.view;

import javax.swing.*;
import java.awt.*;

public record GameFrame(JFrame frame) {

    public GameFrame(JPanel content) {
        this(new JFrame("Собери слово"));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.add(content, BorderLayout.CENTER);
        frame.setSize(new Dimension(700,280));
        frame.setLocationRelativeTo(null);
    }

    public void show() {
        frame.setVisible(true);
    }
}
