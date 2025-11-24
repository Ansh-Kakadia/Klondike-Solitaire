package klondike.model.klondike;

/**
 * represents a playing card in a normal deck.
 * has number between 1 and 13, and suit of either
 * Spade, Heart, Diamond, Club.
 */
public class StandardPlayingCard implements ColoredCard {

  private int number;
  private Suit suit;

  /**
   * creates a new playing card given a suit and number.
   *
   * @param number the number of the playing card [1-13] inclusive
   * @param suit   the suit of the playing card
   *
   */
  public StandardPlayingCard(int number, Suit suit) throws IllegalArgumentException {
    if (number < 1 || number > 13) {
      throw new IllegalArgumentException("invalid card number: " + number);
    }
    this.number = number;
    this.suit = suit;
  }

  /**
   * creates a new playing card using the string returned from the {@code toString}
   * method of a card.
   *
   * @param cardString the string representing a playing card.
   * @throws IllegalArgumentException if the given string is not in
   *                                  the form specified by {@code toString}
   */
  public StandardPlayingCard(String cardString) throws IllegalArgumentException {
    if (cardString.length() != 2) {
      throw new IllegalArgumentException("invalid string length");
    }

    String suitString = cardString.substring(1);
    suit = switch (suitString) {
      case "♣" -> Suit.CLUB;
      case "♠" -> Suit.SPADE;
      case "♡" -> Suit.HEART;
      case "♢" -> Suit.DIAMOND;
      default -> throw new IllegalArgumentException("invalid card suit " + suitString);
    };
    number = getNumber(cardString);
  }

  /**
   * Renders a card with its value followed by its suit as one of
   * the following symbols (♣, ♠, ♡, ♢).
   * For example, the 3 of Hearts is rendered as {@code "3♡"}.
   *
   * @return the formatted card
   */
  @Override
  public String toString() {
    String suitString = switch (suit) {
      case DIAMOND -> "♢";
      case CLUB -> "♣";
      case HEART -> "♡";
      case SPADE -> "♠";
    };

    String numberString = switch (number) {
      case 11 -> "J";
      case 12 -> "Q";
      case 13 -> "K";
      case 1 -> "A";
      default -> Integer.toString(number);
    };
    return numberString + suitString;
  }

  /**
   * check whether this object is equal to the given object by their string representations.
   * returns false for all objects that aren't a subclass of Card.
   *
   * @param o the reference object with which to compare.
   * @return whether this object is equal to o
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o instanceof Card) {
      Card card = (Card) o;
      return toString().equals(card.toString());
    }
    return false;
  }

  /**
   * returns a hash code for this object.
   *
   * @return a hash code for this object
   */
  @Override
  public int hashCode() {
    return toString().hashCode();
  }

  /**
   * returns the color of the card (Black for clubs and spades, red for diamonds and hearts).
   *
   * @return the color of the card
   */
  @Override
  public CardColor color() {
    return switch (suit) {
      case Suit.CLUB, Suit.SPADE -> CardColor.BLACK;
      case Suit.DIAMOND, Suit.HEART -> CardColor.RED;
    };
  }

  private int getNumber(String cardString) {
    if (cardString.charAt(0) == 'A') {
      return 1;
    }
    if (cardString.charAt(0) == 'K') {
      return 13;
    }
    if (cardString.charAt(0) == 'Q') {
      return 12;
    }
    if (cardString.charAt(0) == 'J') {
      return 11;
    }
    if (cardString.charAt(0) == '1') {
      return 10;
    }
    try {
      return Integer.parseInt(cardString.substring(0, 1));
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Invalid card toString() format: " + cardString);
    }
  }
}
