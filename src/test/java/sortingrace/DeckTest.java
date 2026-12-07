package sortingrace;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;


class DeckTest {
    @Test
    void fullSizeMatchesSuitsTimesRanks() {
        int expected = Suit.values().length * Rank.values().length;
        assertEquals(expected, Deck.FULL_SIZE);
    }

    @Test
    void fullTest() {
        Card[] deck = Deck.full();
        assertFalse(hasDuble(deck));
        assertEquals(Deck.FULL_SIZE, Deck.full().length);
    }

    private boolean hasDuble(Card[] card) {
        for (int i = 0; i < card.length; i++) {
            for (int j = i + 1; j < card.length; j++) {
                if (card[i].equals(card[j])) return true;
            }
        }
        return false;
    }

    @Test
    void shuffleTest() {
        Card[] deck = Deck.full();
        Card[] before = deck.clone();
        Deck.shuffle(deck);
        assertEquals(before.length, deck.length);
        assertFalse(hasDuble(deck));
        assertFalse(Arrays.equals(before, deck));
    }

    // ---------- D-7: randomHand размер ----------

    @Test
    void randomHandTest() {
        //размер соответсвует
        assertEquals(6, Deck.randomHand(6).length);
        assertEquals(1, Deck.randomHand(1).length);
        assertEquals(Deck.FULL_SIZE, Deck.randomHand(Deck.FULL_SIZE).length);
        //границы
        assertEquals(1, Deck.randomHand(0).length);
        assertEquals(1, Deck.randomHand(-5).length);
        assertEquals(Deck.FULL_SIZE, Deck.randomHand(100).length);
        //дубликатов нет
        assertFalse(hasDuble( Deck.randomHand(6)));
        assertFalse(hasDuble( Deck.randomHand(Deck.FULL_SIZE)));
        //каждый раз возвращаются новые наборы
        assertFalse(Arrays.equals(Deck.randomHand(6), Deck.randomHand(6)));
    }

}