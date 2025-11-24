package klondike.controller;


import java.util.List;
import klondike.model.klondike.Card;
import klondike.model.klondike.KlondikeModel;

/**
 * represents a controller for a game of klondike. to be executed with the {@code playGame} method.
 */
public interface KlondikeController {

  /**
   * starts the game with the given model and game options.
   *
   * @param model    the model that the game runs on
   * @param deck     the cards the game should be started with
   * @param shuffle  whether the deck should be shuffled before the game starts
   * @param numPiles the number of piles in the game
   * @param numDraw  the number of draw piles in the game
   * @param <C>      the type of card the model is working with
   * @throws IllegalArgumentException if the given model is null
   * @throws IllegalStateException    if the controller is unable to successfully receive
   *                                  input or transmit output, or if the game cannot be started
   */
  <C extends Card> void playGame(KlondikeModel<C> model, List<C> deck, boolean shuffle,
                                 int numPiles, int numDraw)
      throws IllegalArgumentException, IllegalStateException;

}
