package sortingrace;

public enum Suit {
    SPADES  ('♠', false),   // пики
    HEARTS  ('♥', true),    // черви
    DIAMONDS('♦', true),    // бубны
    CLUBS   ('♣', false);   // трефы

    private final Character symbol;
    private final boolean red;

    Suit(Character symbol, boolean red) {
        this.symbol = symbol;
        this.red = red;
    }

    public  Character getSymbol()  { return symbol; }
    public boolean isRed()     { return red; }
}
