package klondike;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import klondike.model.klondike.BasicKlondike;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;
import org.junit.Test;

/**
 * tests for checking if the construct of the {@link BasicKlondike} class tests for valid decks.
 */
public class ValidBasicStartGamesTests {

  protected KlondikeModel<StandardPlayingCard> model;

  private List<StandardPlayingCard> deck1;

  private List<StandardPlayingCard> deck2;

  private List<StandardPlayingCard> deck3;

  private List<StandardPlayingCard> deck4;

  /**
   * initializes the fields of this test class.
   */
  protected void setUp() {
    setUpDeck1();
    deck2 = new BasicKlondike().createNewDeck();
    deck3 = Arrays.asList(
        new StandardPlayingCard(1, Suit.SPADE),
        new StandardPlayingCard(2, Suit.SPADE),
        new StandardPlayingCard(3, Suit.SPADE),
        new StandardPlayingCard(4, Suit.SPADE),
        new StandardPlayingCard(5, Suit.SPADE),
        new StandardPlayingCard(6, Suit.SPADE),
        new StandardPlayingCard(7, Suit.SPADE),
        new StandardPlayingCard(8, Suit.SPADE),
        new StandardPlayingCard(9, Suit.SPADE),
        new StandardPlayingCard(10, Suit.SPADE),
        new StandardPlayingCard(11, Suit.SPADE),
        new StandardPlayingCard(12, Suit.SPADE),
        new StandardPlayingCard(13, Suit.SPADE),
        new StandardPlayingCard(1, Suit.SPADE),
        new StandardPlayingCard(2, Suit.SPADE)
    );
    deck4 = Arrays.asList(new StandardPlayingCard(1, Suit.SPADE),
        new StandardPlayingCard(7, Suit.SPADE));

    model = new BasicKlondike();
  }

  private void setUpDeck1() {
    deck1 = new Stack<>();
    for (int i = 1; i <= 8; i++) {
      deck1.add(new StandardPlayingCard(1, Suit.HEART));
    }
    for (int i = 1; i <= 9; i++) {
      deck1.add(new StandardPlayingCard(1, Suit.SPADE));
    }
    for (int i = 1; i <= 13; i++) {
      deck1.add(new StandardPlayingCard(1, Suit.CLUB));
    }
    for (int i = 1; i <= 12; i++) {
      deck1.add(new StandardPlayingCard(1, Suit.HEART));
    }
    for (int i = 1; i <= 2; i++) {
      deck1.add(new StandardPlayingCard(1, Suit.DIAMOND));
    }
  }

  @Test
  public void testStandardDeck() {
    setUp();
    new BasicKlondike().startGame(deck2, true, 7, 3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testStandardDeckTooManyPiles() {
    setUp();
    new BasicKlondike().startGame(deck2, true, 10, 3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNegativePiles() {
    setUp();
    new BasicKlondike().startGame(deck1, true, -1, 3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNegativeDraw() {
    setUp();
    new BasicKlondike().startGame(deck3, true, 6, -3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testValidUnequalRuns() {
    setUp();
    new BasicKlondike().startGame(deck3, true, 1, 3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testWonkyDeck() {
    setUp();
    new BasicKlondike().startGame(deck4, true, 1, 3);
  }
}
