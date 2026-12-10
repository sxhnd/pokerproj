package poker.cards;

/**
 * Stores card rank ranging from 2-14.
 * Ace-low is handled by the hand evaluator later.
 * Higher value means stronger card.
 */
public enum Rank {
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    JACK(11),
    QUEEN(12),
    KING(13),
    ACE(14);

    private final int value;

    Rank(int value) {
        this.value = value;
    }

    /**
     * Returns numeric value from 2(TWO) to 14(ACE)
     * 
     * @return value
     */
    public int getValue() {
        return value;
    }
}
