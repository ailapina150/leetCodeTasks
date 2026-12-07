package sortingrace;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RankTest {

    @Test
    void testSymbol() {
        assertEquals("6", Rank.SIX.getSymbol());
        assertEquals("7", Rank.SEVEN.getSymbol());
        assertEquals("8", Rank.EIGHT.getSymbol());
        assertEquals("9", Rank.NINE.getSymbol());
        assertEquals("10", Rank.TEN.getSymbol());
        assertEquals("J", Rank.JACK.getSymbol());
        assertEquals("Q", Rank.QUEEN.getSymbol());
        assertEquals("K", Rank.KING.getSymbol());
        assertEquals("A", Rank.ACE.getSymbol());
    }

    @Test
    void testValue() {
        assertEquals(6, Rank.SIX.getValue());
        assertEquals( 7,Rank.SEVEN.getValue());
        assertEquals( 8,Rank.EIGHT.getValue());
        assertEquals( 9,Rank.NINE.getValue());
        assertEquals( 10,Rank.TEN.getValue());
        assertEquals( 11,Rank.JACK.getValue());
        assertEquals( 12,Rank.QUEEN.getValue());
        assertEquals( 13,Rank.KING.getValue());
        assertEquals( 14,Rank.ACE.getValue());

    }
}