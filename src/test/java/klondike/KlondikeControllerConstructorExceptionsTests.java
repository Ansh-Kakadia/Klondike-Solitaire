package klondike;

import java.io.StringReader;
import java.util.Arrays;
import klondike.controller.KlondikeController;
import klondike.controller.KlondikeTextualController;
import klondike.model.klondike.BasicKlondike;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;
import org.junit.Test;

/**
 * a suite of tests for the {@link KlondikeTextualController} class. Specifically tests contructor
 * tests and check for methods passed to the {@code playGame} method.
 */
public class KlondikeControllerConstructorExceptionsTests {

  private KlondikeController controller;
  private Readable in;
  private Appendable out;
  private KlondikeModel<StandardPlayingCard> model;

  private void init() {
    init("q");
  }

  private void init(String input) {
    in = new StringReader(input);
    out = new StringBuilder();
    controller = new KlondikeTextualController(in, out);
    model = new BasicKlondike();
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullModel() {
    init();
    controller.playGame(null, model.createNewDeck(), true, 1, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullReadable() {
    controller = new KlondikeTextualController(null, new StringBuilder());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullAppendable() {
    controller = new KlondikeTextualController(new StringReader(""), null);
  }

  @Test(expected = IllegalStateException.class)
  public void testInvalidDeck() {
    init();
    controller.playGame(model,
        Arrays.asList(new StandardPlayingCard(2, Suit.SPADE),
            new StandardPlayingCard(3, Suit.SPADE)),
        true, 1, 1);
  }

  @Test(expected = IllegalStateException.class)
  public void testInvalidNumPiles() {
    init();
    controller.playGame(model, model.createNewDeck(), true, 12, 1);
  }

  @Test(expected = IllegalStateException.class)
  public void test0NumPiles() {
    init();
    controller.playGame(model, model.createNewDeck(), true, 0, 1);
  }

  @Test(expected = IllegalStateException.class)
  public void testInvalidNumDraw() {
    init();
    controller.playGame(model, model.createNewDeck(), true, 7, 0);
  }

}
