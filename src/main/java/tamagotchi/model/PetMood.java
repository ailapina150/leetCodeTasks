package tamagotchi.model;

public enum PetMood {
    HAPPY("happy", "Все отлично!"),
    HUNGRY("hungry", "Я очень голоден!"),
    SLEEPY("sleepy", "Я хочу спать..."),
    SAD("sad", "Мне скучно..."),
    DEAD("dead", "Питомец погиб...");

    private final String suffix;
    private final String message;

    PetMood(String suffix, String message) {
        this.suffix = suffix;
        this.message = message;
    }

    public String getSuffix() { return suffix; }
    public String getMessage() { return message; }
}
