package sortingrace;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void cardKeepsRankAndSuit() {
        Card c = new Card(Rank.ACE, Suit.SPADES);
        assertEquals(Rank.ACE, c.rank());
        assertEquals(Suit.SPADES, c.suit());
    }
    @Test
    void toStringShowsSymbols() {
        assertEquals("A♠", new Card(Rank.ACE, Suit.SPADES).toString());
    }

    @Test
    void sameSuit_comparesByRank() {
        Card two = new Card(Rank.SIX, Suit.HEARTS);
        Card ten = new Card(Rank.TEN, Suit.HEARTS);
        assertTrue(two.compareTo(ten) < 0);      // 2 < 10
    }

    @Test
    void tenIsGreaterThanTwo_sameSuit() {
        Card ten = new Card(Rank.TEN, Suit.CLUBS);
        Card two = new Card(Rank.SIX, Suit.CLUBS);
        assertTrue(ten.compareTo(two) > 0);
    }

    @Test
    void differentSuits_compareBySuitFirst() {
        Card sevenHearts = new Card(Rank.SEVEN, Suit.HEARTS);
        Card queenSpades = new Card(Rank.QUEEN, Suit.SPADES);
        assertTrue(sevenHearts.compareTo(queenSpades) > 0);   // ♥ > ♠
    }

}