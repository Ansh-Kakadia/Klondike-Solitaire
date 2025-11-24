package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import klondike.model.klondike.CardColor;
import klondike.model.klondike.ColoredCard;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;
import org.junit.Test;



/**
 * a suite of tests for the BasicPlayingCard class.
 */
public class StandardPlayingCardTest {

  private ColoredCard aceOfHearts = new StandardPlayingCard(1, Suit.HEART);
  private ColoredCard kingOfClubs = new StandardPlayingCard(13, Suit.CLUB);
  private ColoredCard queenOfSpades = new StandardPlayingCard(12, Suit.SPADE);
  private ColoredCard jackOfDiamonds = new StandardPlayingCard(11, Suit.DIAMOND);
  private ColoredCard sevenOfSpades = new StandardPlayingCard(7, Suit.SPADE);

  @Test
  public void testToString() {
    assertEquals("A♡", aceOfHearts.toString());
    assertEquals("K♣", kingOfClubs.toString());
    assertEquals("Q♠", queenOfSpades.toString());
    assertEquals("J♢", jackOfDiamonds.toString());
    assertEquals("7♠", sevenOfSpades.toString());

  }

  @Test
  public void testColor() {
    assertEquals(CardColor.RED, aceOfHearts.color());
    assertEquals(CardColor.BLACK, kingOfClubs.color());
    assertEquals(CardColor.BLACK, queenOfSpades.color());
    assertEquals(CardColor.RED, jackOfDiamonds.color());
    assertEquals(CardColor.BLACK, sevenOfSpades.color());
  }

  @Test
  public void testEquals() {
    assertFalse(aceOfHearts.equals(new  StandardPlayingCard(2, Suit.HEART)));
    assertFalse(queenOfSpades.equals(new  StandardPlayingCard(12, Suit.DIAMOND)));
    assertTrue(kingOfClubs.equals(new  StandardPlayingCard(13, Suit.CLUB)));
  }


}
