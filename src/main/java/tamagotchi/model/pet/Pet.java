package tamagotchi.model.pet;

import tamagotchi.model.PetMood;
import tamagotchi.model.PetStats;
import tamagotchi.model.PetType;

public abstract class Pet {
    protected final String name;
    protected final PetStats stats;
    protected boolean isAlive;

    public Pet(String name, PetStats stats) {
        this.name = name;
        this.stats = stats;
        this.isAlive = true;
    }

    public void tick() {
        if (!isAlive) return;
        stats.increaseHunger(2);
        stats.decreaseEnergy(1);
        stats.decreaseHappiness(1);

        if (stats.getHunger() >= 100 || stats.getEnergy() <= 0) {
            isAlive = false;
        }
    }

    public void feed() {
        if (!isAlive) return;
        stats.decreaseHunger(20);
        stats.increaseEnergy(5);
    }

    public void play() {
        if (!isAlive) return;
        stats.increaseHappiness(20);
        stats.decreaseEnergy(10);
        stats.increaseHunger(10);
    }

    public void sleep() {
        if (!isAlive) return;
        stats.increaseEnergy(30);
        stats.increaseHunger(5);
    }

    public abstract PetType getType();

    public PetMood getMood() {
        if (!isAlive) return PetMood.DEAD;
        if (stats.getHunger() > 80) return PetMood.HUNGRY;
        if (stats.getEnergy() < 20) return PetMood.SLEEPY;
        if (stats.getHappiness() < 20) return PetMood.SAD;
        return PetMood.HAPPY;
    }

    public String getName() { return name; }
    public PetStats getStats() { return stats; }
    public boolean isAlive() { return isAlive; }
}