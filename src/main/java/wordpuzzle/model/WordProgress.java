package wordpuzzle.model;

public class WordProgress {
    private final WordPair word;
    private final char[] current;
    private int filled;

    public WordProgress(WordPair word) {
        this.word = word;
        this.current = new char[word.original().length()];
        this.filled = 0;
    }

    public int length() { return word.original().length(); }
    public int getFilled() { return filled; }
    public boolean isFull() { return filled == length(); }
    public char charAt(int index) { return current[index]; }
    public boolean isFilledAt(int index) { return index < filled; }

    public void push(char letter) {
        current[filled] = letter;
        filled++;
    }

    public char[] removeFrom(int index) {
        int count = filled - index;
        char[] removed = new char[count];
        for (int i = 0; i < count; i++) {
            removed[i] = current[index + i];
            current[index + i] = '\0';
        }
        filled = index;
        return removed;
    }

    public boolean isCorrect() {
        if (!isFull()) return false;
        for (int i = 0; i < length(); i++) {
            if (current[i] != word.original().charAt(i)) return false;
        }
        return true;
    }

    public int firstMismatchIndex() {
        for (int i = 0; i < filled; i++) {
            if (current[i] != word.original().charAt(i)) return i;
        }
        return -1;
    }
}
