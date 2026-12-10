package wordpuzzle.model;

public class LetterPool {
    private final char[] letters;
    private final boolean[] used;

    public LetterPool(char[] letters) {
        this.letters = letters;
        this.used = new boolean[letters.length];
    }

    public int size() { return letters.length; }
    public char letterAt(int index) { return letters[index]; }
    public boolean isUsed(int index) { return used[index]; }

    /** Взять букву по индексу. Возвращает true, если удалось. */
    public boolean take(int index) {
        if (index < 0 || index >= used.length || used[index]) {
            return false;
        }
        used[index] = true;
        return true;
    }

    /** Вернуть одну использованную букву с данным значением. */
    public boolean giveBack(char c) {
        for (int i = 0; i < used.length; i++) {
            if (used[i] && letters[i] == c) {
                used[i] = false;
                return true;
            }
        }
        return false;
    }
}
