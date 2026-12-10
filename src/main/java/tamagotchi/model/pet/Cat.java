package tamagotchi.model.pet;

import tamagotchi.model.PetStats;
import tamagotchi.model.PetType;

public class Cat extends Pet {
    public Cat(String name, PetStats stats) {
        super(name,stats);
    }

    @Override
    public PetType getType() {
        return PetType.CAT;
    }

    // Коты спят лучше всех
    @Override
    public void sleep() {
        if (!isAlive) return;
        stats.increaseEnergy(40);
        stats.increaseHunger(5);
    }
}