package wordpuzzle;

import wordpuzzle.model.WordPair;

public class DefaultWords {
    public static WordPair[] create() {
        return new WordPair[] {
                new WordPair("apple",  "яблоко"),
                new WordPair("mirror", "зеркало"),
                new WordPair("house",  "дом"),
                new WordPair("letter", "письмо"),
        };
    }
}
