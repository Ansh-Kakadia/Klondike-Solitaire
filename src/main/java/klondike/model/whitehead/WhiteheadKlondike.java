package klondike.model.whitehead;

import klondike.model.klondike.BasicKlondike;
import klondike.model.klondike.CardStack;
import klondike.model.klondike.ColoredCard;
import klondike.model.klondike.KlondikeModel;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;

/**
 * behaviors necessary to play a game of Whitehead Klondike Solitaire.
 *
 * <p>The interface assumes the constructor of the implementation
 * cannot start the game. Instead, the user of this type must
 * start the game itself. As a result, most methods report
 * an IllegalStateException if the game has not been started.</p>
 */
public class WhiteheadKlondike extends BasicKlondike implements KlondikeModel<StandardPlayingCard> {

  @Override
  public boolean isCardVisible(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    throwExceptionIfGameHasntStarted();
    return (isCardAt(pileNum, card));
  }

  @Override
  protected boolean canPutSuitOnTopCascade(Suit bottom, Suit top) {
    if (bottom == null || top == null) {
      throw new IllegalArgumentException("bottom or top is null");
    }
    return switch (bottom) {
      case CLUB, SPADE -> top == Suit.SPADE || top == Suit.CLUB;
      case DIAMOND, HEART -> top == Suit.DIAMOND || top == Suit.HEART;
    };
  }

  @Override
  protected boolean canPutOnEmptyCascade(StandardPlayingCard card) {
    return true;
  }

  @Override
  protected boolean validBuild(CardStack<StandardPlayingCard> cards) {
    if (cards == null || cards.contains(null)) {
      throw new IllegalArgumentException("cards cannot be null");
    }
    if (cards.isEmpty()) {
      return true;
    }
    ColoredCard prevCard = cards.peek();
    for (int i = 1; i < cards.size(); i++) {
      ColoredCard card = cards.get(i);
      if (getNumber(card) != getNumber(prevCard) + 1
          || getSuit(prevCard) != getSuit(card)) {
        return false;
      }
      prevCard = card;
    }
    return true;
  }


}
