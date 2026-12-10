package tamagotchi;
import tamagotchi.model.PetStats;
import tamagotchi.model.pet.Cat;
import tamagotchi.model.pet.Pet;
import tamagotchi.ui.TamagotchiFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Pet myPet = new Cat("Барсик", new PetStats(50,50,50));
        SwingUtilities.invokeLater(() -> {
            new TamagotchiFrame(myPet);
        });
    }
}
