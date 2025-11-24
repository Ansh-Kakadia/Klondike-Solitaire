package klondike;

import java.io.InputStreamReader;
import klondike.controller.KlondikeController;
import klondike.controller.KlondikeTextualController;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.whitehead.KlondikeCreator;

/**
 * a class containing method {@code main} to play a game of klondike.
 */
public final class Klondike {

  /**
   * runs a game of klondike. command line arguments should be in the following order:
   * <strong> gameType, numCascadePiles, numDraw.</strong>, where numCascadePiles and numDraw are
   * optional. Game type should either be "basic" or "whitehead", and the optional arguments should
   * be positive integers, but the program will default them to 7 and/or 3 if they are invalid.
   *
   * @param args the command line arguments
   * @throws IllegalArgumentException if the first command line argument is invalid
   *                                  or if there aren't any command line arguments.
   */
  public static void main(String[] args) {
    if (args.length == 0) {
      throw new IllegalArgumentException("unspecified game from commandline");
    }

    KlondikeCreator.GameType game;
    int cascadePile;
    int drawPile;
    if (args.length == 1) {
      game = getGameType(args[0]);
      cascadePile = 7;
      drawPile = 3;
    } else if (args.length == 2) {
      game = getGameType(args[0]);
      cascadePile = getInt(args[1], 7);
      drawPile = 3;
    } else {
      game = getGameType(args[0]);
      cascadePile = getInt(args[1], 7);
      drawPile = getInt(args[2], 3);
    }

    KlondikeController controller =
        new KlondikeTextualController(new InputStreamReader(System.in), System.out);
    KlondikeModel<StandardPlayingCard> model = KlondikeCreator.create(game);

    try {
      controller.playGame(model, model.createNewDeck(), false, cascadePile, drawPile);
    } catch (IllegalStateException e) {
      System.out.println("Invalid Inputs: " + e.getMessage());
    }

  }

  // returns BASIC given "basic" and WHITEHEAD given "whitehead",
  // otherwise throws IllegalArgumentException.
  private static KlondikeCreator.GameType getGameType(String string) {
    return switch (string) {
      case "basic" -> KlondikeCreator.GameType.BASIC;
      case "whitehead" -> KlondikeCreator.GameType.WHITEHEAD;
      default -> throw new IllegalArgumentException(string + " is not a valid game type");
    };
  }

  // gets an integer from the given string, throws NotANumber exception if this fails
  private static int getInt(String string, int defaultValue) {
    try {
      return Integer.parseInt(string);
    } catch (NumberFormatException e) {
      return defaultValue;
    }
  }


}