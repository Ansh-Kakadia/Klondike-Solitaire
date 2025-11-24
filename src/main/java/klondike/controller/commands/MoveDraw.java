package klondike.controller.commands;

import klondike.model.klondike.KlondikeModel;

/**
 * represents the action of moving a card from the draw pile to a foundation pile.
 * can be executed on any class implementing the {@code KlondikeModel} interface.
 */
public class MoveDraw implements KlondikeCommand {

  private final int to;

  /**
   * constructs a new {@code MoveDraw} command.
   *
   * @param to the foundation pile to move the drawcard to (0-indexed)
   */
  public MoveDraw(int to) {
    if (to < 0) {
      throw new IllegalArgumentException("illegal move");
    }
    this.to = to;
  }

  @Override
  public void execute(KlondikeModel<?> model) {
    if (model == null) {
      throw new IllegalArgumentException("illegal move");
    }
    try {
      model.moveDraw(to);
    } catch (IllegalStateException | IllegalArgumentException e) {
      throw new IllegalArgumentException("invalid move");
    }
  }
}
