package wordpuzzle.presenter;


public record RoundViewModel(int currentNumber, int total, String translation, char[] positionLetters,
                             boolean[] positionFilled, char[] poolLetters, boolean[] poolUsed) {

    public int wordLength() {
        return positionLetters.length;
    }
}