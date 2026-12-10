package tamagotchi.ui;

import tamagotchi.model.pet.Pet;

import javax.swing.*;
import java.awt.*;


public class TamagotchiFrame {

    private final JFrame frame;      // ← содержит, не наследует
    private final Pet pet;
    private final AvatarPanel avatarPanel;
    private final StatsPanel statsPanel;

    public TamagotchiFrame(Pet pet) {
        this.pet = pet;
        this.frame = new JFrame("Тамагочи: " + pet.getType().getLabel() + " " + pet.getName());
        this.avatarPanel = new AvatarPanel(pet);
        this.statsPanel = new StatsPanel();
        buildUi();
    }

    private void buildUi() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //   frame.setLayout(new BorderLayout(10, 10));
        frame.setSize(350, 450);
        frame.add(avatarPanel, BorderLayout.NORTH);
        frame.add(statsPanel, BorderLayout.CENTER);
        frame.add(new ControlPanel(pet, this::refresh), BorderLayout.SOUTH);
        Timer timer = new Timer(1000, e -> {
            pet.tick();
            refresh();
        });
        timer.start();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void refresh() {
          avatarPanel.refresh(pet);
          statsPanel.refresh(pet);
    }
}
