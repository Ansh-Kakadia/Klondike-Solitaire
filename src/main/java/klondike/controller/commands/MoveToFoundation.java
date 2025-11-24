package klondike.controller.commands;

import klondike.model.klondike.KlondikeModel;

/**
 * represents the command of moving a card from a cascade pile to a foundation pile
 * in a game of klondike. executes on a game model implementing the {@code KlondikeModel}
 * interface.
 */
public class MoveToFoundation implements KlondikeCommand {

  private final int from;
  private final int to;

  /**
   * constructs a new {@code MoveToFoundation} command.
   *
   * @param from the cascade pile to move the card from (0-indexed)
   * @param to   the foundation pile to move the card to (0-index)
   */
  public MoveToFoundation(int from, int to) {
    this.from = from;
    this.to = to;
  }

  @Override
  public void execute(KlondikeModel<?> model) throws IllegalArgumentException {
    if (model == null) {
      throw new IllegalArgumentException("null model");
    }

    try {
      model.moveToFoundation(from, to);
    } catch (IllegalArgumentException | IllegalStateException e) {
      throw new IllegalArgumentException("invalid move");
    }
  }

}
