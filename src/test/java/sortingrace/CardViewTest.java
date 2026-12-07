package sortingrace;

import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class CardViewTest {

    @Test
    void setCard_setsTextFromCard() {
        CardView view = new CardView(new Card(Rank.ACE, Suit.SPADES));
        assertEquals("A♠", view.button().getText());
    }

    @Test
    void setCard_redSuit_setsRed() {
        CardView view = new CardView(new Card(Rank.ACE, Suit.HEARTS));
        assertEquals(Color.RED, view.button().getForeground());
    }

    @Test
    void setCard_blackSuit_setsBlack() {
        CardView view = new CardView(new Card(Rank.ACE, Suit.SPADES));
        assertEquals(Color.BLACK, view.button().getForeground());
    }
}
