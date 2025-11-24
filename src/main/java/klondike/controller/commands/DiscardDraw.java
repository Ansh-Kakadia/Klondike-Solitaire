package klondike.controller.commands;

import klondike.model.klondike.KlondikeModel;

/**
 * represents the command of discarding a card from the draw pile. can work with any
 * representation of card implementing the {@code Card} interface, or any of its sub-interfaces.
 */
public class DiscardDraw implements KlondikeCommand {

  @Override
  public void execute(KlondikeModel<?> model) throws IllegalArgumentException {
    if (model == null) {
      throw new IllegalArgumentException("model is null");
    }
    try {
      model.discardDraw();
    } catch (IllegalStateException | IllegalArgumentException e) {
      throw new IllegalArgumentException("illegal move");
    }
  }
}
