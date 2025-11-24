package klondike.model.whitehead;

import klondike.model.klondike.BasicKlondike;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;

/**
 * a factory class for creating a Klondike model. can create two types of models,
 * {@link BasicKlondike} or {@link WhiteheadKlondike}. choosing the type of model is done with the
 * enum {@code GameType}.
 */
public class KlondikeCreator {


  /**
   * creates a klondike model based on the given GameType. {@code BASIC} returns
   * {@link BasicKlondike}, and {@code WHITEHEAD} returns {@link WhiteheadKlondike}.
   *
   * @param type the type of game
   * @return a model for a game of klondike
   */
  public static KlondikeModel<StandardPlayingCard> create(GameType type) {
    return switch (type) {
      case BASIC -> new BasicKlondike();
      case WHITEHEAD -> new WhiteheadKlondike();
    };
  }

  /**
   * represents a type of klondike model. there are two options {@code BASIC} and {@code WHITEHEAD}.
   */
  public enum GameType {
    BASIC, WHITEHEAD;
  }
}
