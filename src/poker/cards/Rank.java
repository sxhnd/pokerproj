package poker.cards;

/**
 * Stores card rank ranging from 2-14.
 * Ace-low is handled by the hand evaluator later.
 * Higher value means stronger card.
 */
public enum Rank {
    TWO(2, '2'),
    THREE(3, '3'),
    FOUR(4, '4'),
    FIVE(5, '5'),
    SIX(6, '6'),
    SEVEN(7, '7'),
    EIGHT(8, '8'),
    NINE(9, '9'),
    TEN(10, 'T'),
    JACK(11, 'J'),
    QUEEN(12, 'Q'),
    KING(13, 'K'),
    ACE(14, 'A');

    private final int value;
    private final char symbol;

    Rank(int value, char symbol) {
        this.value = value;
        this.symbol = symbol;
    }

    /**
     * Returns numeric value from 2(TWO) to 14(ACE)
     * 
     * @return value
     */
    public int getValue() {
        return value;
    }

    /**
     * @return one character symbol used in card notation
     */
    public char getSymbol() {
        return symbol;
    }
}
