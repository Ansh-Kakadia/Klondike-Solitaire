package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.whitehead.WhiteheadKlondike;
import org.junit.Test;

/**
 * a suite of tests for the {@link WhiteheadKlondike} class.
 */
public class WhiteHeadKlondikeTests {

  KlondikeModel<StandardPlayingCard> whitehead;
  List<StandardPlayingCard> manyMovesPossible;

  // initialize fields
  private void init() {
    whitehead = new WhiteheadKlondike();
    manyMovesPossible =
        new ArrayList<>(
            List.of(newCard("A♠"), newCard("2♠"), newCard("3♢"), newCard("2♣"), newCard("2♢"),
                newCard("A♢"), newCard("A♣"), newCard("3♣"), newCard("3♠")));
  }

  //♢
  //♣
  //♡
  //♠

  @Test(expected = IllegalStateException.class)
  public void testInvalidMoveDrawToFoundation() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.discardDraw();
    whitehead.moveDrawToFoundation(0);
  }

  @Test
  public void testGameOverNoMoreMoves() {
    init();
    init();
    KlondikeModel<StandardPlayingCard> model = new WhiteheadKlondike();
    model.startGame(new ArrayList<>(
        List.of(newCard("2♡"), newCard("A♡"), newCard("A♡"), newCard("2♡"), newCard("A♡"),
            newCard("2♡"))), false, 3, 1);
    assertTrue(model.isGameOver());
  }

  @Test
  public void testGameIsntOver() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.discardDraw();
    whitehead.moveToFoundation(0, 0);
    assertFalse(whitehead.isGameOver());
  }

  @Test
  public void testGameIsOverWon() {
    init();
    KlondikeModel<StandardPlayingCard> model = new WhiteheadKlondike();
    model.startGame(new ArrayList<>(List.of(newCard("A♡"))), false, 1, 1);
    model.moveToFoundation(0, 0);
    assertTrue(model.isGameOver());
  }

  @Test(expected = IllegalStateException.class)
  public void testInvalidDiscardDraw() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.moveDrawToFoundation(0);
    whitehead.moveToFoundation(1, 0);
    whitehead.moveDrawToFoundation(0);
    whitehead.moveToFoundation(0, 1);
    whitehead.moveDraw(0);
    whitehead.discardDraw();
  }

  @Test
  public void testValidDiscardDraw() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.discardDraw();
    assertEquals(newCard("3♣"), whitehead.getDrawCards().getFirst());
  }

  @Test
  public void testValidMoveDrawToFoundation() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.moveDrawToFoundation(1);
    assertEquals(newCard("A♣"), whitehead.getCardAt(1));
  }

  @Test(expected = IllegalStateException.class)
  public void testInvalidMoveDraw() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.moveDraw(0);
  }

  @Test
  public void testValidMoveDraw() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.moveDraw(1);
    assertEquals(newCard("A♣"), whitehead.getCardAt(1, 2));
  }

  @Test(expected = IllegalStateException.class)
  public void testMovePileInvalidBuild() {
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.movePile(0, 1, 1);
    whitehead.movePile(1, 2, 0);
  }

  @Test(expected = IllegalStateException.class)
  public void testMovePileOnDifferingColorsIsInvalid() {
    init();

    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.movePile(2, 1, 1);
  }

  @Test
  public void testValidMovePileDifferingSuits() {
    init();

    // Move one card to a card of differing suits
    whitehead.startGame(manyMovesPossible, false, 3, 1);

    whitehead.movePile(0, 1, 1);

    assertEquals(newCard("A♠"), whitehead.getCardAt(1, 2));
  }

  @Test
  public void testValidMovePileMultipleCards() {
    //Move two cards of the same suit
    init();
    whitehead.startGame(manyMovesPossible, false, 3, 1);
    whitehead.moveToFoundation(0, 1);
    whitehead.movePile(2, 3, 0);
    assertEquals(newCard("A♢"), whitehead.getCardAt(0, 2));
    assertEquals(newCard("3♢"), whitehead.getCardAt(0, 0));


  }


  @Test
  public void testCommandLineValidArguments() {
    Klondike.main(new String[] {"basic", "2"});
    Klondike.main(new String[] {"whitehead"});
    Klondike.main(new String[] {"basic"});
    Klondike.main(new String[] {"whitehead", "2"});
    Klondike.main(new String[] {"basic", "2", "12"});
    Klondike.main(new String[] {"whitehead", "1", "13"});
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCommandLineInvalidGame() {
    Klondike.main(new String[] {"basi", "2", "7"});
  }

  @Test
  public void testCommandLineInvalidOptionalArgumentsDoesntThrowException() {
    Klondike.main(new String[] {"basic", "-12", "hermes"});
    Klondike.main(new String[] {"whitehead", "had", "2"});
    Klondike.main(new String[] {"basic", "3", "betho"});
  }

  // returns a new Card with the given string as it's toString
  private StandardPlayingCard newCard(String cardString) {
    return new StandardPlayingCard(cardString);
  }

}
