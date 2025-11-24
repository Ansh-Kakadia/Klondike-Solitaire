package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import klondike.controller.KlondikeController;
import klondike.controller.KlondikeTextualController;
import klondike.model.klondike.BasicKlondike;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;
import org.junit.Test;

/**
 * a suit of tests for the {@code KlondikeTextualController} class.
 */
public class KlondikeTextualControllerTests {

  private KlondikeController controller;
  private Readable in;
  private Appendable out;
  KlondikeModel<StandardPlayingCard> model;

  private void init(String input) {
    in = new StringReader(input);
    out = new StringBuilder();
    controller = new KlondikeTextualController(in, out);
    model = new BasicKlondike();
  }

  @Test
  public void testGameOverMessage() {
    init("");

    List<StandardPlayingCard> unwinnableDeck = new ArrayList<>();
    unwinnableDeck.add(new StandardPlayingCard(3, Suit.CLUB));
    unwinnableDeck.add(new StandardPlayingCard(1, Suit.SPADE));
    unwinnableDeck.add(new StandardPlayingCard(1, Suit.CLUB));
    unwinnableDeck.add(new StandardPlayingCard(3, Suit.SPADE));
    unwinnableDeck.add(new StandardPlayingCard(2, Suit.CLUB));
    unwinnableDeck.add(new StandardPlayingCard(2, Suit.SPADE));

    controller.playGame(model, unwinnableDeck, false, 3, 2);

    assertEquals(0, countInvalidMessages(out.toString()));
    assertEquals(2, countBoards(out.toString()));
    String[] lines = out.toString().split("\n");
    assertEquals("Game over. Score: 0", lines[lines.length - 1]);
  }

  @Test
  public void testGameQuitMessage() {
    init("q");
    controller.playGame(model, model.createNewDeck(), true, 7, 1);
    String[] lines = out.toString().split("\n");
    assertEquals("Score: 0", lines[10]);
    assertEquals("Game quit!", lines[11]);
    assertEquals("State of game when quit:", lines[12]);
  }


  @Test
  public void testValidLegalMove() {
    init("mpf 6 1  q");
    controller.playGame(model, model.createNewDeck(), false, 7, 3);
    assertFalse(out.toString().contains("invalid"));
    assertEquals(3, countBoards(out.toString()));
  }

  @Test
  public void testInvalidMoves() {
    init("erwgf qefq eee 1 2 q");
    controller.playGame(model, model.createNewDeck(), false, 7, 3);
    assertEquals(5, countInvalidMessages(out.toString()));
    assertEquals(2, countBoards(out.toString()));
  }

  @Test
  public void testBadCharactersMidCommand() {
    init("mpf awerg wef 6 1 sdf q");
    controller.playGame(model, model.createNewDeck(), false, 7, 3);
    assertEquals(1, countInvalidMessages(out.toString()));
    assertEquals(3, countBoards(out.toString()));
  }

  @Test
  public void testValidIllegalMove() {
    init("mpf 6 2 1 dd mdf 2 q");
    controller.playGame(model, model.createNewDeck(), false, 7, 3);
    assertEquals(2, countInvalidMessages(out.toString()));
    assertEquals(4, countBoards(out.toString()));
  }

  @Test
  public void testInstantQuit() {
    init("q");
    controller.playGame(model, model.createNewDeck(), false, 7, 3);
    assertFalse(out.toString().contains("invalid"));
    assertEquals(2, countBoards(out.toString()));
  }

  @Test(expected = IllegalStateException.class)
  public void testExceptionRunOutOfInputs() {
    init("mpf 6 1 1");
    controller.playGame(new BasicKlondike(), model.createNewDeck(), false, 7, 3);
  }

  @Test(expected = IllegalStateException.class)
  public void testEmptyInput() {
    init("");
    controller.playGame(new BasicKlondike(), model.createNewDeck(), false, 7, 3);
  }


  private int countSubstring(String output, String substring) {
    int count = 0;
    int lastIdx = 0;
    while (lastIdx != -1) {
      lastIdx = output.indexOf(substring, lastIdx);
      if (lastIdx != -1) {
        count += 1;
        lastIdx += substring.length();
      }
    }
    return count;
  }

  private int countBoards(String output) {
    return countSubstring(output, "Draw:");
  }

  private int countInvalidMessages(String output) {
    return countSubstring(output, "Invalid");
  }

  //tests the countBoards method that's internal to this class.
  @Test
  public void testCountBoards() {
    String example =
        """
            Draw: J?, 10?, 9?
            Foundation: <none>, <none>, <none>, <none>
             K?  ?  ?  ?  ?  ?  ?
                6?  ?  ?  ?  ?  ?
                   K?  ?  ?  ?  ?
                      8?  ?  ?  ?
                         4?  ?  ?
                            A?  ?
                               Q?
            
            Score: 0
            mpf 6 1 1
            Draw: J?, 10?, 9?
            Foundation: <none>, <none>, <none>, <none>
             K?  ?  ?  ?  ?  ?  ?
                6?  ?  ?  ?  ?  ?
                   K?  ?  ?  ?  ?
                      8?  ?  ?  ?
                         4?  ?  ?
                            A?  ?
                               Q?
            
            Score: 0
            Draw: J?, 10?, 9?
            Foundation: A?, <none>, <none>, <none>
             K?  ?  ?  ?  ?  ?  ?
                6?  ?  ?  ?  ?  ?
                   K?  ?  ?  ?  ?
                      8?  ?  ?  ?
                         4? 3?  ?
                                ?
                               Q?
            
            Score: 1
            Invalid move. Play again. 1 is not a valid input
            """;
    assertEquals(3, countBoards(example));
  }
}
