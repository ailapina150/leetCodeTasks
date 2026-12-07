package sortingrace;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SuitTest {

    @Test
    void testSymbol() {
        assertEquals('♠', Suit.SPADES.getSymbol());
        assertEquals('♥', Suit.HEARTS.getSymbol());
        assertEquals('♦', Suit.DIAMONDS.getSymbol());
        assertEquals('♣', Suit.CLUBS.getSymbol());

    }

    @Test
    void testColor() {
        assertTrue(Suit.HEARTS.isRed());
        assertTrue(Suit.DIAMONDS.isRed());
        assertFalse(Suit.SPADES.isRed());
        assertFalse(Suit.CLUBS.isRed());

    }

}