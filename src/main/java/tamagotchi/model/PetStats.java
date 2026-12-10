package tamagotchi.model;

public class PetStats {
    private int hunger;
    private int energy;
    private int happiness;

    public PetStats(int hunger, int energy, int happiness) {
        this.hunger = hunger;
        this.energy = energy;
        this.happiness = happiness;
    }

    public void increaseHunger(int amount) {
        hunger = Math.min(100, hunger + amount);
    }

    public void decreaseHunger(int amount) {
        hunger = Math.max(0, hunger - amount);
    }

    public void increaseEnergy(int amount) {
        energy = Math.min(100, energy + amount);
    }

    public void decreaseEnergy(int amount) {
        energy = Math.max(0, energy - amount);
    }

    public void increaseHappiness(int amount) {
        happiness = Math.min(100, happiness + amount);
    }

    public void decreaseHappiness(int amount) {
        happiness = Math.max(0, happiness - amount);
    }

    public int getHunger() { return hunger; }
    public int getEnergy() { return energy; }
    public int getHappiness() { return happiness; }
}