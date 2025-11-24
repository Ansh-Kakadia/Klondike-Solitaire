package klondike.model.klondike;

/**
 * represents a playing card with a color in the CardColor enum.
 * cards cannot be mutated with public methods.
 */
public interface ColoredCard extends Card {

  /**
   * returns the color or the card.
   *
   * @return the color of the card
   */
  CardColor color();

}
