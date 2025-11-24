package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import klondike.model.klondike.BasicKlondike;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;
import org.junit.Test;

/**
 * A class for testing the KlondikeModel. All tests
 * in this class cannot create Card type objects. Instead,
 * the tests use the createNewDeck method to help create
 * example games.
 */
public class BasicKlondikeTests {

  private KlondikeModel<StandardPlayingCard> standardModel;
  private KlondikeModel<StandardPlayingCard> simple4Card;
  private KlondikeModel<StandardPlayingCard> simple2Suit;
  private KlondikeModel<StandardPlayingCard> winnable4Card;
  private KlondikeModel<StandardPlayingCard> unwinnable;
  private KlondikeModel<StandardPlayingCard> notStarted = new BasicKlondike();
  private KlondikeModel<StandardPlayingCard> movePile;
  private List<StandardPlayingCard> allSpades;
  private KlondikeModel<StandardPlayingCard> allSpadesModel;

  private void init() {
    standardModel = new BasicKlondike();
    standardModel.startGame(standardModel.createNewDeck().reversed(), false, 7, 3);

    List<StandardPlayingCard> simple4CardDeck = new ArrayList<StandardPlayingCard>();
    simple4CardDeck.add(new StandardPlayingCard(1, Suit.SPADE));

    simple4CardDeck.add(new StandardPlayingCard(2, Suit.SPADE));
    simple4CardDeck.add(new StandardPlayingCard(3, Suit.SPADE));
    simple4CardDeck.add(new StandardPlayingCard(4, Suit.SPADE));
    simple4CardDeck.add(new StandardPlayingCard(5, Suit.SPADE));

    simple4Card = new BasicKlondike();
    simple4Card.startGame(simple4CardDeck, false, 2, 3);

    simple2Suit = new BasicKlondike();
    List<StandardPlayingCard> simple2SuitDeck = new ArrayList<>();
    simple2SuitDeck.add(new StandardPlayingCard(3, Suit.SPADE));
    simple2SuitDeck.add(new StandardPlayingCard(2, Suit.SPADE));
    simple2SuitDeck.add(new StandardPlayingCard(2, Suit.HEART));
    simple2SuitDeck.add(new StandardPlayingCard(1, Suit.SPADE));
    simple2SuitDeck.add(new StandardPlayingCard(1, Suit.HEART));
    simple2SuitDeck.add(new StandardPlayingCard(3, Suit.HEART));

    simple2Suit.startGame(simple2SuitDeck, false, 2, 1);

    List<StandardPlayingCard> simple3CardDeck = new ArrayList<>();
    simple3CardDeck.add(new StandardPlayingCard(1, Suit.SPADE));
    simple3CardDeck.add(new StandardPlayingCard(2, Suit.SPADE));
    simple3CardDeck.add(new StandardPlayingCard(1, Suit.HEART));
    simple3CardDeck.add(new StandardPlayingCard(2, Suit.HEART));
    winnable4Card = new BasicKlondike();
    winnable4Card.startGame(simple3CardDeck, false, 2, 1);

    List<StandardPlayingCard> unwinnableDeck = new ArrayList<>();
    unwinnableDeck.add(new StandardPlayingCard(3, Suit.CLUB));
    unwinnableDeck.add(new StandardPlayingCard(1, Suit.SPADE));
    unwinnableDeck.add(new StandardPlayingCard(1, Suit.CLUB));
    unwinnableDeck.add(new StandardPlayingCard(3, Suit.SPADE));
    unwinnableDeck.add(new StandardPlayingCard(2, Suit.CLUB));
    unwinnableDeck.add(new StandardPlayingCard(2, Suit.SPADE));

    unwinnable = new BasicKlondike();
    unwinnable.startGame(unwinnableDeck, false, 3, 2);

    movePile = new BasicKlondike();
    List<StandardPlayingCard> movePileDeck = new ArrayList<>();
    movePileDeck.add(new StandardPlayingCard(1, Suit.HEART));
    movePileDeck.add(new StandardPlayingCard(3, Suit.HEART));
    movePileDeck.add(new StandardPlayingCard(2, Suit.SPADE));
    movePileDeck.add(new StandardPlayingCard(1, Suit.SPADE));
    movePileDeck.add(new StandardPlayingCard(3, Suit.SPADE));
    movePileDeck.add(new StandardPlayingCard(2, Suit.HEART));
    movePile.startGame(movePileDeck, false, 2, 2);

    allSpades = new ArrayList<>();
    allSpades.add(new StandardPlayingCard(1, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(2, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(13, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(3, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(4, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(5, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(6, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(7, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(8, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(9, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(10, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(11, Suit.SPADE));
    allSpades.add(new StandardPlayingCard(12, Suit.SPADE));
    allSpadesModel = new BasicKlondike();

  }

  @Test
  public void testDiscardDraw() {
    init();
    allSpadesModel.startGame(allSpades, false, 1, 1);
    allSpadesModel.discardDraw();
    assertEquals(new StandardPlayingCard(13, Suit.SPADE), allSpadesModel.getDrawCards().get(0));
  }

  @Test
  public void testMoveDrawToFoundation() {
    init();
    simple4Card.moveToFoundation(0, 0);
    assertEquals(new StandardPlayingCard(1, Suit.SPADE), simple4Card.getCardAt(0));
  }

  @Test
  public void testDimensionsAfterInitialization() {
    init();
    assertEquals(3, standardModel.getNumDraw());
    assertEquals(7, standardModel.getNumPiles());

  }

  @Test
  public void testPileHeightsAfterInitialization() {
    init();
    for (int i = 1; i < standardModel.getNumPiles(); i++) {
      assertEquals(i + 1, standardModel.getPileHeight(i));
    }
  }

  @Test
  public void testingVisibleCascadeAfterInitialization() {
    init();
    for (int pile = 0; pile < standardModel.getNumPiles(); pile++) {
      for (int card = 0; card < pile; card++) {
        assertEquals(pile == card, standardModel.isCardVisible(pile, card));
      }
    }
  }

  @Test
  public void testCardAtAfterInitialization() {
    init();
    for (int pile = 0; pile < standardModel.getNumPiles(); pile++) {
      standardModel.getCardAt(pile, pile);
    }
  }

  @Test
  public void testVisibleCascadeCardsAfterConstruction() {
    init();
    assertEquals("Checking Pile 0", new StandardPlayingCard(1, Suit.CLUB),
        standardModel.getCardAt(0, 0));
    assertEquals("Checking Pile 1", new StandardPlayingCard(8, Suit.CLUB),
        standardModel.getCardAt(1, 1));
    assertEquals("Checking Pile 2", new StandardPlayingCard(1, Suit.DIAMOND),
        standardModel.getCardAt(2, 2));
    assertEquals("Checking Pile 3", new StandardPlayingCard(6, Suit.DIAMOND),
        standardModel.getCardAt(3, 3));
    assertEquals("Checking Pile 4", new StandardPlayingCard(10, Suit.DIAMOND),
        standardModel.getCardAt(4, 4));
    assertEquals("Checking Pile 5", new StandardPlayingCard(13, Suit.DIAMOND),
        standardModel.getCardAt(5, 5));
    assertEquals("Checking Pile 6", new StandardPlayingCard(2, Suit.HEART),
        standardModel.getCardAt(6, 6));
  }

  @Test
  public void testSimpleMoveToFoundation() {
    init();
    standardModel.moveToFoundation(0, 0);
    assertEquals(0, standardModel.getPileHeight(0));
    assertEquals(new StandardPlayingCard(1, Suit.CLUB),
        standardModel.getCardAt(0));
  }


  @Test
  public void testMovePileOf1() {
    init();
    assertEquals(1, standardModel.getPileHeight(0));
    simple2Suit.movePile(1, 1, 0);
    assertTrue(simple2Suit.isCardVisible(0, 0));
    assertEquals(2, simple2Suit.getPileHeight(0));
    assertTrue(simple2Suit.isCardVisible(0, 1));
  }

  @Test
  public void testMoveAceToFoundation() {

  }

  @Test
  public void testMoveKingToEmptyCascade() {
    init();
    allSpadesModel.startGame(allSpades, false, 2, 1);
    allSpadesModel.moveToFoundation(0, 0);
    allSpadesModel.movePile(1, 1, 0);
    assertEquals(new StandardPlayingCard(13, Suit.SPADE),
        allSpadesModel.getCardAt(0, 0));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveDrawToFoundationOutOfBounds() {
    init();
    simple2Suit.moveDrawToFoundation(2);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveDrawToFoundationOutOfBounds2() {
    init();
    standardModel.moveDrawToFoundation(-1);
  }

  @Test
  public void testScoreIsInitially0() {
    init();
    assertEquals(0, standardModel.getScore());
    assertEquals(0, simple4Card.getScore());
    assertEquals(0, simple2Suit.getScore());
  }

  @Test
  public void testWinGame4Cards() {
    init();
    winnable4Card.moveToFoundation(0, 0);
    winnable4Card.moveToFoundation(1, 1);
    winnable4Card.moveToFoundation(1, 0);
    winnable4Card.moveDrawToFoundation(1);
    assertTrue(winnable4Card.isGameOver());
  }

  @Test
  public void testUnwinnable() {
    init();
    assertTrue(unwinnable.isGameOver());
  }

  @Test(expected = IllegalStateException.class)
  public void testMovePileBeforeStart() {
    notStarted.movePile(3, 2, 0);
  }

  @Test(expected = IllegalStateException.class)
  public void testMoveToFoundationBeforeStart() {
    notStarted.moveToFoundation(2, 0);
  }

  @Test(expected = IllegalStateException.class)
  public void testDiscardBeforeStart() {
    notStarted.discardDraw();
  }

  @Test(expected = IllegalStateException.class)
  public void testDrawToFoundationBeforeStart() {
    notStarted.moveDrawToFoundation(2);
  }

  @Test(expected = IllegalStateException.class)
  public void testGetCardAtBeforeStart() {
    notStarted.getCardAt(2, 0);
  }

  @Test(expected = IllegalStateException.class)
  public void testMoveDrawBeforeStart() {
    notStarted.moveDraw(0);
  }

  @Test(expected = IllegalStateException.class)
  public void testGetDrawCardsBeforeStart() {
    notStarted.getDrawCards();

  }

  @Test(expected = IllegalStateException.class)
  public void testIsCardVisibleBeforeStarted() {
    notStarted.isCardVisible(1, 2);
  }

  @Test
  public void testMoveToFoundationEmptyAndNotEmpty() {
    init();
    winnable4Card.moveToFoundation(0, 0);
    winnable4Card.moveToFoundation(1, 1);
    winnable4Card.moveToFoundation(1, 0);
    assertEquals(new StandardPlayingCard(2, Suit.SPADE), winnable4Card.getCardAt(0));
    assertEquals(new StandardPlayingCard(1, Suit.HEART), winnable4Card.getCardAt(1));
  }

  @Test
  public void testMovePileAndVisibility() {
    init();
    movePile.movePile(0, 1, 1);
    assertEquals(0, movePile.getPileHeight(0));
    assertEquals(3, movePile.getPileHeight(1));
    List<StandardPlayingCard> drawCards = Arrays.asList(new StandardPlayingCard(1, Suit.SPADE),
        new StandardPlayingCard(3, Suit.SPADE));
    assertEquals(drawCards, movePile.getDrawCards());


    assertTrue(movePile.isCardVisible(1, 1));
    assertTrue(movePile.isCardVisible(1, 2));

    movePile.moveToFoundation(1, 0);
    assertTrue(movePile.isCardVisible(1, 1));

  }

  @Test
  public void testScore() {
    init();

    assertEquals(0, standardModel.getScore());
    winnable4Card.moveToFoundation(0, 0);
    assertEquals(1, winnable4Card.getScore());
    winnable4Card.moveToFoundation(1, 1);
    assertEquals(2, winnable4Card.getScore());
    winnable4Card.moveToFoundation(1, 0);
    assertEquals(3, winnable4Card.getScore());
    winnable4Card.moveDrawToFoundation(1);
    assertEquals(4, winnable4Card.getScore());
    assertTrue(winnable4Card.isGameOver());
  }

}
