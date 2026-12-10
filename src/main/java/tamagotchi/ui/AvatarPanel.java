package tamagotchi.ui;

import tamagotchi.model.pet.Pet;
import tamagotchi.util.ImageLoader;

import javax.swing.*;
import java.awt.*;

public class AvatarPanel extends JPanel {
    private final JLabel avatarLabel;
    private final JLabel statusLabel;

    public AvatarPanel(Pet pet) {
        setLayout(new BorderLayout());

        avatarLabel = new JLabel("", SwingConstants.CENTER);
        avatarLabel.setPreferredSize(new Dimension(200, 200));

        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(avatarLabel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        refresh(pet);
    }

    public void refresh(Pet pet) {
        avatarLabel.setIcon(ImageLoader.load(pet.getType(), pet.getMood()));
        statusLabel.setText(pet.getMood().getMessage());

        if (!pet.isAlive()) {
            statusLabel.setForeground(Color.RED);
        } else {
            statusLabel.setForeground(Color.BLACK);
        }
    }
}
