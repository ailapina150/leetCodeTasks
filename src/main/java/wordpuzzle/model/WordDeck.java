package wordpuzzle.model;

public class WordDeck {
    private final WordPair[] words;
    private int index;

    public WordDeck(WordPair[] words) {
        this.words = words;
        this.index = 0;
    }

    public boolean hasCurrent() { return index < words.length; }
    public WordPair current() { return words[index]; }
    public int currentNumber() { return index + 1; }
    public int total() { return words.length; }
    public void advance() { index++; }
}
