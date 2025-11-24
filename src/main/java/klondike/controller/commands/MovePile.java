package klondike.controller.commands;

import klondike.model.klondike.KlondikeModel;

/**
 * represents the action of moving cards from one cascade pile to another.
 * works with any implementation of {@code KlondikeModel}.
 */
public class MovePile implements KlondikeCommand {

  private final int from;
  private final int to;
  private final int numCards;

  /**
   * constructs a new move pile command.
   *
   * @param from     the cascade pile we are taking cards from (0-indexed)
   * @param to       the cascade pile we are moving cards to (0-indexed)
   * @param numCards the number of cards to be moved
   * @throws IllegalArgumentException if any argument is negative, or {@code from} and
   *                                  {@code to} are the same
   */
  public MovePile(int from, int numCards, int to) throws IllegalArgumentException {
    if (from < 0 || to < 0 || numCards < 0) {
      throw new IllegalArgumentException("illegal move");
    }
    if (from == to) {
      throw new IllegalArgumentException("from and to are the same");
    }
    this.from = from;
    this.to = to;
    this.numCards = numCards;
  }

  @Override
  public void execute(KlondikeModel<?> model) {
    if (model == null) {
      throw new IllegalArgumentException("model is null");
    }

    try {
      model.movePile(from, numCards, to);
    } catch (IllegalStateException | IllegalArgumentException e) {
      throw new IllegalArgumentException("illegal move");
    }
  }

}
