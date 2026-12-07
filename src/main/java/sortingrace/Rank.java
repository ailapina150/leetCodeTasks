package sortingrace;

public enum Rank {
    SIX(6, "6"), SEVEN(7,"7"), EIGHT(8, "8"),
    NINE(9, "9"), TEN(10,"10"), JACK(11, "J"),
    QUEEN(12, "Q"), KING(13, "K"), ACE(14,"A");

    private final int value;
    private final String symbol;

    Rank(int value, String simbol) {
        this.value = value;
        this.symbol = simbol;
    }

    public int getValue() {
        return value;
    }

    public String getSymbol() {
        return symbol;
    }
}
