package tamagotchi.ui;

import tamagotchi.model.pet.Pet;

import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {
    public ControlPanel(Pet pet, Runnable onChanged) {
        setLayout(new GridLayout(1, 3, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton feedBtn = new JButton("Кормить");
        JButton playBtn = new JButton("Играть");
        JButton sleepBtn = new JButton("Спать");

        feedBtn.addActionListener(e -> { pet.feed(); onChanged.run(); });
        playBtn.addActionListener(e -> { pet.play(); onChanged.run(); });
        sleepBtn.addActionListener(e -> { pet.sleep(); onChanged.run(); });

        add(feedBtn);
        add(playBtn);
        add(sleepBtn);
    }
}