package wordpuzzle.model;

import java.util.Random;


public class Shuffler {
    private final Random random;

    public Shuffler(Random random) {
        this.random = random;
    }

    public char[] shuffle(String s) {
        char[] arr = new char[s.length()];
        for (int i = 0; i < s.length(); i++) arr[i] = s.charAt(i);
        for (int i = arr.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return arr;
    }
}