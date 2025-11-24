package klondike.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import klondike.controller.commands.DiscardDraw;
import klondike.controller.commands.KlondikeCommand;
import klondike.controller.commands.MoveDraw;
import klondike.controller.commands.MoveDrawToFoundation;
import klondike.controller.commands.MovePile;
import klondike.controller.commands.MoveToFoundation;
import klondike.model.klondike.Card;
import klondike.model.klondike.KlondikeModel;
import klondike.view.KlondikeTextualView;


/**
 * a textual controller for a game of klondike. can be played with the {@code playGame} method.
 * can be run through the terminal by passing in {@code System.in} and {@code System.out} into the
 * constructor.
 *
 * <p>
 *   The valid commands are as follows (Note all piles are indexes, 1-indexed from the right)
 *   <ul>
 *     <li>"q" or "Q" quits the game</li>
 *     <li>"mpp [fromPile] [toPile] [numCards]" moves the specified number of card from the given
 *     cascade pile to the given cascadePile to move the cards to</li>
 *     <li>"md [to]" moves the card at the top of the draw pile to the given cascadePile</li>
 *     <li>"mpf [fromPile] [toPile]" moves the card at the top of the given cascade pile to the
 *     given foundation pile</li>
 *     <li>"mdf [toPile]" moves the card at the top of the draw pile to the given foundation
 *     pile</li>
 *     <li>"dd" discards the card at the top of the draw pile and places it at the
 *     bottom of the draw pile</li>
 *   </ul>
 *
 * </p>
 */
public class KlondikeTextualController implements KlondikeController {

  private final Readable in;
  private final Appendable out;
  private final Scanner scan;
  private final Map<String, Function<Scanner, KlondikeCommand>> commands;
  private KlondikeModel<?> model;
  private KlondikeTextualView view;
  private int totalCards;


  /**
   * initializes a new textual controller for a game of Klondike.
   *
   * @param rd the inputs for the game
   * @param ap the outputs for the game
   * @throws IllegalArgumentException if any arguments are null
   */
  public KlondikeTextualController(Readable rd, Appendable ap) throws IllegalArgumentException {
    if (rd == null || ap == null) {
      throw new IllegalArgumentException("Null argument(s)");
    }
    in = rd;
    out = ap;
    scan = new Scanner(in);
    commands = new HashMap<>();
    try {
      initializeCommands();
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  @Override
  public <C extends Card> void playGame(KlondikeModel<C> model, List<C> deck, boolean shuffle,
                                        int numPiles, int numDraw) {
    if (model == null) {
      throw new IllegalArgumentException("Null model");
    }
    this.model = model;
    totalCards = deck.size();

    try {
      model.startGame(deck, shuffle, numPiles, numDraw);
    } catch (IllegalArgumentException | IllegalStateException e) {
      throw new IllegalStateException(e);
    }
    view = new KlondikeTextualView(model, out);

    try {
      startGame();

    } catch (GameOver e) {
      safeRender();
      if (this.gameWon()) {
        safeAppend("You win!" + "\n");
      } else {
        safeAppend("Game over. Score: " + model.getScore() + "\n");
      }

    } catch (QuitGame e) {
      safeAppend("Game quit!\n");
      safeAppend("State of game when quit:\n");

      safeRender();
      safeAppend("Score: " + model.getScore() + "\n");
    }
  }

  // where the loop of the game lives, handles ending the game, quit/ending message
  // and prints initial game board/score
  private void startGame() {
    safeRender();

    safeAppend("Score: " + model.getScore() + "\n");

    // first check to make sure model doesn't ask for another input if game is over
    if (model.isGameOver()) {
      throw new GameOver();
    }
    boolean printView = false;

    while (scan.hasNext()) {

      if (model.isGameOver()) {
        throw new GameOver();
      }

      try {
        executeLoopBody(printView);
        printView = true;
      } catch (IllegalArgumentException e) {
        safeAppend("Invalid move. Play again. " + e.getMessage() + "\n");
        printView = false;
      }
      // second check to make sure game ends before exception is thrown
      if (model.isGameOver()) {
        throw new GameOver();
      }
    }
    throw new IllegalStateException("ran out of inputs");
  }

  // executes the body of the loop, takes in user input, checks for validity, runs output,
  // and prints board/error messages/score
  private void executeLoopBody(boolean printView) {
    if (printView) {
      safeRender();
      safeAppend("Score: " + model.getScore() + "\n");
      printView = false;
    }
    String input = scan.next();
    if (input.equals("q") || input.equals("Q")) {
      throw new QuitGame();
    }
    if (!commands.containsKey(input)) {
      throw new IllegalArgumentException(input + " is not a valid input");
    } else {
      commands.get(input).apply(scan).execute(model);
    }

  }

  // gets the next int in the terminal, throws QuitGame if game is quit, runs again if
  // input is invalid
  private int nextInt(Scanner scanner) throws QuitGame {
    try {
      return scanner.nextInt();
    } catch (InputMismatchException e) {
      String input = scanner.next();
      if (input.equals("q") || input.equals("Q")) {
        throw new QuitGame();
      }
      return nextInt(scanner);
    }
  }

  // initializes the commands with their valid strings
  private void initializeCommands() throws IOException {
    commands.put("mpp", s -> new MovePile(nextInt(s) - 1, nextInt(s), nextInt(s) - 1));
    commands.put("md", s -> new MoveDraw(nextInt(s) - 1));
    commands.put("mpf", s -> new MoveToFoundation(nextInt(s) - 1, nextInt(s) - 1));
    commands.put("mdf", s -> new MoveDrawToFoundation(nextInt(s) - 1));
    commands.put("dd", s -> new DiscardDraw());
  }

  // appends the given string to the terminal, throws IllegalArgumentException if
  // method cannot append
  private void safeAppend(String str) {
    try {
      out.append(str);
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  // checks if the game is won
  private boolean gameWon() {
    return model.getScore() == totalCards;
  }

  // renders the board, throws IllegalArgumentException if the board cannot be appended
  // to the Appendable
  private void safeRender() {
    try {
      view.render();
    } catch (IOException e) {
      throw new IllegalStateException("could not render view");
    }
  }

  // Represents quitting the game
  private class QuitGame extends RuntimeException {
  }

  // represents the game being over, whether the game is won or there are no more valid moves
  private class GameOver extends RuntimeException {
  }
}
