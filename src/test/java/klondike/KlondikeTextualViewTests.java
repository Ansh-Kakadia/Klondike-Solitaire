package klondike;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;
import klondike.model.klondike.BasicKlondike;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;
import klondike.view.KlondikeTextualView;
import org.junit.Test;

/**
 * represents a suite of tests for the {@code KlondikeView} class.
 */
public class KlondikeTextualViewTests {

  private KlondikeTextualView view;
  private KlondikeTextualView viewFull;

  private void init() {
    KlondikeModel<StandardPlayingCard> model = new BasicKlondike();
    KlondikeModel<StandardPlayingCard> modelFull = new BasicKlondike();

    List<StandardPlayingCard> cardsFull = model.createNewDeck();
    modelFull.startGame(cardsFull, false, 7, 3);
    viewFull = new KlondikeTextualView(modelFull);

    List<StandardPlayingCard> cards = Arrays.asList(new StandardPlayingCard(1, Suit.SPADE),
        new StandardPlayingCard(2, Suit.SPADE), new StandardPlayingCard(3, Suit.SPADE));
    model.startGame(cards, false, 1, 3);
    model.moveToFoundation(0, 0);
    view = new KlondikeTextualView(model);
  }

  @Test
  public void testView() {
    init();
    assertEquals("""
        Draw: 2♠, 3♠
        Foundation: A♠
        """, view.toString());
  }

  @Test
  public void testViewFull() {
    init();
    assertEquals("""
        Draw: J♢, 10♢, 9♢
        Foundation: <none>, <none>, <none>, <none>
         K♠  ?  ?  ?  ?  ?  ?
            6♠  ?  ?  ?  ?  ?
               K♡  ?  ?  ?  ?
                  8♡  ?  ?  ?
                     4♡  ?  ?
                        A♡  ?
                           Q♢
        """, viewFull.toString());
  }

}
