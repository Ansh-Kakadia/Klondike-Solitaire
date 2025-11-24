package klondike.controller.commands;

import klondike.model.klondike.KlondikeModel;

/**
 * represents the command of moving a card from the draw pile to the foundation pile
 * in a game of klondike. can work with any representation of card implementing the
 * {@code Card} interface, or any of its sub-interfaces.
 */
public class MoveDrawToFoundation implements KlondikeCommand {

  private final int foundationPile;

  /**
   * constructs a new command.
   *
   * @param foundationPile the pile (0-indexed) the draw card should be moved to
   */
  public MoveDrawToFoundation(int foundationPile) {
    this.foundationPile = foundationPile;
  }


  @Override
  public void execute(KlondikeModel<?> model) {
    if (model == null) {
      throw new IllegalArgumentException("model is null");
    }
    try {
      model.moveDrawToFoundation(foundationPile);
    } catch (IllegalArgumentException | IllegalStateException e) {
      throw new IllegalArgumentException("illegal move");
    }
  }
}
