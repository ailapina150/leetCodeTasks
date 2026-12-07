package sortingrace;

public class SortingRace {
    private final Card[] cards;
    private int swaps = 0;
    private final int minSwap ;

    public SortingRace(Card[] initial) {
        this.cards = initial.clone();
        this.minSwap = countMinSwap(this.cards);
    }

    public int getSwaps() {
        return swaps;
    }

    public int getMinSwaps() {
        return minSwap;
    }

    public Card[] getCards() {
        return cards.clone();
    }

    public boolean isSorted() {
        for (int i = 1; i < cards.length; i++)
            if (cards[i - 1].compareTo(cards[i]) > 0) return false;
        return true;
    }

    public void swapAdjacent(int i) {
        if (i < 0 || i >= cards.length - 1) return;
        Card t = cards[i];
        cards[i] = cards[i + 1];
        cards[i + 1] = t;
        swaps++;
    }

    public static int countMinSwap(Card[] a) {
        int min = 0;
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[i].compareTo(a[j]) > 0) min++;
        return min;
    }
}