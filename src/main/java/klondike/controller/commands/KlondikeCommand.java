package klondike.controller.commands;

import klondike.model.klondike.KlondikeModel;

/**
 * represents a command that's run on a klondike model.
 * executed through the {@code execute} command.
 */
public interface KlondikeCommand {

  /**
   * executes this command on the given model.
   *
   * @param model the model to execute this command on
   * @throws IllegalArgumentException if the move is illegal or the model is null
   */
  void execute(KlondikeModel<?> model) throws IllegalArgumentException;

}
