package sortingrace;

import java.util.Random;


public final class Deck {

    public static final int FULL_SIZE = Suit.values().length * Rank.values().length;;
    private static final Random RND = new Random();
    private Deck() {
    }

    public static Card[] full() {
        Card[] deck = new Card[FULL_SIZE];
        int k = 0;
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                deck[k++] = new Card(rank, suit);
            }
        }
        return deck;
    }

    public static void shuffle(Card[] deck) {
        for (int i = deck.length - 1; i > 0; i--) {
            int j = RND.nextInt(i + 1);
            Card t = deck[i];
            deck[i] = deck[j];
            deck[j] = t;
        }
    }

    public static Card[] randomHand(int n) {
        if (n < 1) n = 1;
        else if( n > FULL_SIZE) n = FULL_SIZE;
        Card[] deck = full();
        shuffle(deck);
        Card[] hand = new Card[n];
        System.arraycopy(deck, 0, hand, 0, n);
        return hand;
    }
}

