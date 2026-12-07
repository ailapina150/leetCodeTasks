package sortingrace;

import javax.swing.*;


public class Main {

    static void main() {
        int handSize = 6;
        Card[] cards = Deck.randomHand(handSize);
        SortingRace game = new SortingRace(cards);

        SwingUtilities.invokeLater(() ->
                new SortingRaceView(game, handSize).show());
    }
}