package tamagotchi.model;

public enum PetType {
    CAT("cat", "Кот"),
    DOG("dog", "Пес "),
    HAMSTER("hamster", "Хомяк");

    private final String prefix;  // для имени файла: "cat_happy.png"
    private final String label;   // для заголовка окна

    PetType(String prefix, String label) {
        this.prefix = prefix;
        this.label = label;
    }

    public String getPrefix() { return prefix; }
    public String getLabel() { return label; }
}
