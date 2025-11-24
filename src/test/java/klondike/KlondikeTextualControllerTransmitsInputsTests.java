package klondike;

import static org.junit.Assert.assertEquals;

import java.io.StringReader;
import klondike.controller.KlondikeController;
import klondike.controller.KlondikeTextualController;
import klondike.mocks.ReadInputMock;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import org.junit.Test;

/**
 * a suite of tests checking whether the KlondikeTextualController correctly transmits
 * inputs to the model. Note: these tests take into account how the controller is 1-indexed and
 * the model is 0-indexed.
 */
public class KlondikeTextualControllerTransmitsInputsTests {

  private Appendable out;
  private Readable in;
  private KlondikeModel<StandardPlayingCard> model;
  private KlondikeController controller;
  private Appendable mockOut;

  private void init(String input) {
    out = new  StringBuilder();
    mockOut = new StringBuilder();
    in = new StringReader(input);
    model = new ReadInputMock(mockOut);
    controller = new KlondikeTextualController(in, out);
  }

  @Test
  public void testDiscardDraw() {
    init("dd q");
    controller.playGame(model, model.getDrawCards(), true, 7, 7);
    assertEquals("Discard draw", mockOut.toString());
  }

  @Test
  public void testMovePile() {
    init("mpp 1 12 2 q");
    controller.playGame(model, model.getDrawCards(), true, 7, 7);
    assertEquals("Move pile; from: 0 to: 1 numcards: 12", mockOut.toString());
  }

  @Test
  public void testMoveDraw() {
    init("md 77 q");
    controller.playGame(model, model.getDrawCards(), false, 12345, 1);
    assertEquals("Move Draw; to: 76", mockOut.toString());
  }

  @Test
  public void testMoveToFoundation() {
    init("mpf 77 12 q");
    controller.playGame(model, model.getDrawCards(), false, 145, 1);
    assertEquals("Move to foundation; from: 76 to: 11", mockOut.toString());
  }

  @Test
  public void testMoveDrawToFoundation() {
    init("mdf 1234 q");
    controller.playGame(model, model.getDrawCards(), false, 145, 1);
    assertEquals("Move draw to foundation; to: 1233", mockOut.toString());
  }

}
