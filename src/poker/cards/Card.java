package poker.cards;

import java.util.Objects;

/**
 * An immutable playing card with a rank and a suit.
 *
 * <p>Exactly one instance exists for each of the 52 cards. Get one with
 * {@link #of(Rank, Suit)}; there is no public constructor. Because each card
 * is unique, two cards are the same card only if they are the same object, so
 * {@code ==} works and the {@code equals} and {@code hashCode} inherited from
 * {@code Object} are already correct.
 */
public final class Card {
    /** All 52 cards, indexed by {@code [suit.ordinal()][rank.ordinal()]}. */
    private static final Card[][] CARDS =
            new Card[Suit.values().length][Rank.values().length];

    static {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                CARDS[suit.ordinal()][rank.ordinal()] = new Card(rank, suit);
            }
        }
    }

    private final Rank rank;
    private final Suit suit;

    /** Private: only the table above creates cards. */
    private Card(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    /**
     * Returns the one card with the given rank and suit.
     *
     * @param rank the card's rank
     * @param suit the card's suit
     * @return the shared instance for that card
     * @throws NullPointerException if {@code rank} or {@code suit} is null
     */
    public static Card of(Rank rank, Suit suit) {
        Objects.requireNonNull(rank, "rank");
        Objects.requireNonNull(suit, "suit");
        return CARDS[suit.ordinal()][rank.ordinal()];
    }

    /**
     * @return the card's rank
     */
    public Rank getRank() {
        return rank;
    }

    /**
     * @return the card's suit
     */
    public Suit getSuit() {
        return suit;
    }

    /**
     * Returns the card's notation: the rank symbol followed by the suit symbol,
     * for example {@code "Ks"} for the king of spades.
     *
     * @return the card's notation
     */
    @Override
    public String toString() {
        String notation = "" + rank.getSymbol() + suit.getSymbol();
        return notation;
    }
}
