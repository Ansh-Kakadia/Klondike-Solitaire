package klondike.mocks;

import java.io.IOException;
import java.util.List;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;

/**
 * a mock for the {@link KlondikeModel} interface.
 * All non-observer methods return type checked outputs that contain no logic and print input
 * information to the appendable.
 */
public class ReadInputMock implements KlondikeModel<StandardPlayingCard> {

  private final Appendable out;

  /**
   * constructs a new ReadInputMock.
   *
   * @param out the {@link Appendable} this mock's method print to.
   */
  public ReadInputMock(Appendable out) {
    if (out == null) {
      throw new IllegalArgumentException("null readable");
    }
    this.out = out;
  }

  @Override
  public List<StandardPlayingCard> createNewDeck() {
    return List.of();
  }

  @Override
  public void startGame(List<StandardPlayingCard> deck, boolean shuffle, int numPiles, int numDraw)
      throws IllegalArgumentException, IllegalStateException {

  }

  @Override
  public void movePile(int srcPile, int numCards, int destPile)
      throws IllegalArgumentException, IllegalStateException {
    safeAppend("Move pile; from: " + srcPile + " to: " + destPile + " numcards: " + numCards);

  }

  @Override
  public void moveDraw(int destPile) throws IllegalArgumentException, IllegalStateException {
    safeAppend("Move Draw; to: " + destPile);
  }

  @Override
  public void moveToFoundation(int srcPile, int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    safeAppend("Move to foundation; from: " + srcPile + " to: " + foundationPile);
  }

  @Override
  public void moveDrawToFoundation(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    safeAppend("Move draw to foundation; to: " + foundationPile);
  }

  @Override
  public void discardDraw() throws IllegalStateException {
    safeAppend("Discard draw");
  }

  @Override
  public int getNumRows() throws IllegalStateException {
    return 0;
  }

  @Override
  public int getNumPiles() throws IllegalStateException {
    return 0;
  }

  @Override
  public int getNumDraw() throws IllegalStateException {
    return 0;
  }

  @Override
  public boolean isGameOver() throws IllegalStateException {
    return false;
  }

  @Override
  public int getScore() throws IllegalStateException {
    return 0;
  }

  @Override
  public int getPileHeight(int pileNum) throws IllegalArgumentException, IllegalStateException {
    return 0;
  }

  @Override
  public StandardPlayingCard getCardAt(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    return new StandardPlayingCard(1, Suit.SPADE);
  }

  @Override
  public StandardPlayingCard getCardAt(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    return new StandardPlayingCard(1, Suit.SPADE);
  }

  @Override
  public boolean isCardVisible(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    return false;
  }

  @Override
  public List<StandardPlayingCard> getDrawCards() throws IllegalStateException {
    return List.of();
  }

  @Override
  public int getNumFoundations() throws IllegalStateException {
    return 0;
  }

  private void safeAppend(String str) {
    try {
      out.append(str);
    } catch (IOException e) {
      throw new IllegalArgumentException(e);
    }
  }
}
