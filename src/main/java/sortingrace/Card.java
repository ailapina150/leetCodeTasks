package sortingrace;

public record Card(Rank rank, Suit suit) implements Comparable<Card> {
    @Override
    public int compareTo(Card other) {
        int bySuit = suit.compareTo(other.suit);
        if (bySuit != 0) return bySuit;
        return rank.getValue() - other.rank.getValue();
    }

    @Override
    public String toString() {
        return rank.getSymbol() + suit.getSymbol();   // "A♠", "10♥"
    }
}
