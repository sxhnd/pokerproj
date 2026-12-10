package poker.cards;

public enum Suit {
    HEARTS('h'),
    SPADES('s'),
    CLUBS('c'),
    DIAMONDS('d');

    private final char symbol;

    Suit(char symbol) {
        this.symbol = symbol;
    }

    /**
     * @return one character symbol for printing and parsing
     */
    public char getSymbol() {
        return this.symbol;
    }
}
