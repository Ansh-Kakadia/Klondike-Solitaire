package klondike.model.klondike;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


/**
 * Behaviors necessary to play a game of Klondike Solitaire.
 *
 * <p>The interface assumes the constructor of the implementation
 * cannot start the game. Instead, the user of this type must
 * start the game itself. As a result, most methods report
 * an IllegalStateException if the game has not been started.
 */
public class BasicKlondike implements KlondikeModel<StandardPlayingCard> {

  private final CardStack<StandardPlayingCard> drawPile;
  private CardStack<StandardPlayingCard>[] cascadePiles;
  private CardStack<StandardPlayingCard> deck;
  private CardStack<StandardPlayingCard>[] foundation;
  private boolean gameStarted;
  private int numPiles;
  private int numDraw;
  private int[] visibleCascade;

  /**
   * constructs a standard game of Klondike ready to be played with {@code startGame()}.
   */
  public BasicKlondike() {

    drawPile = new StandardCardStack();


    gameStarted = false;

  }

  /**
   * deals cards from the full deck to the cascadePile left to right top to bottom.
   */
  private void deal() {
    for (int row = 0; row < numPiles; row++) {
      for (int col = row; col < numPiles; col++) {
        cascadePiles[col].push(deck.drawCard());
      }
    }

    StandardPlayingCard[] toMove = new StandardPlayingCard[Math.min(numDraw, deck.size())];
    for (int i = toMove.length - 1; i >= 0; i--) {

      toMove[i] = deck.drawCard();
    }
    for (StandardPlayingCard standardPlayingCard : toMove) {
      drawPile.push(standardPlayingCard);
    }
  }

  @Override
  public List<StandardPlayingCard> createNewDeck() {
    CardStack<StandardPlayingCard> cards = new StandardCardStack(false);
    List<StandardPlayingCard> list = new ArrayList<StandardPlayingCard>();
    for (StandardPlayingCard card : cards) {
      list.add(card);
    }
    return list;
  }

  @Override
  public void startGame(List<StandardPlayingCard> deck, boolean shuffle, int numPiles,
                        int numDraw) {
    if (numPiles <= 0 || numDraw <= 0) {
      throw new IllegalArgumentException("Invalid negative input: " + numPiles + "/" + numDraw);
    }

    if (deck == null) {
      throw new IllegalArgumentException("Deck is null");
    }

    if (deck.contains(null)) {
      throw new IllegalArgumentException("Deck contains null elements");
    }

    // check if we can have enough cascade piles
    // using gaussian summation to find number of needed cards
    int neededCards = numPiles * (numPiles + 1) / 2;
    if (deck.size() < neededCards) {
      throw new IllegalArgumentException("not enough cards in deck for cascade pile");
    }

    if (invalid(deck)) {
      throw new IllegalArgumentException("given invalid deck: " + deck.toString());
    }


    if (shuffle) {
      Collections.shuffle(deck);
    }

    this.deck = new StandardCardStack(deck);
    this.gameStarted = true;
    this.numPiles = numPiles;
    initializeCascadePiles();
    initializeFoundationPiles();
    this.numDraw = numDraw;

    deal();
  }

  /**
   * check whether the cards are a valid build. for a valid build, the following property holds:
   * if a card A is on top of card B, the number of A must be 1 less than the number of card B,
   * and A & B must be different colors.
   *
   * @param cards the cards we are inspecting
   * @return whether the cards are a valid build
   * @throws IllegalArgumentException if the cards are or contains null.
   */
  protected boolean validBuild(CardStack<StandardPlayingCard> cards)
      throws IllegalArgumentException {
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
          || !canPutSuitOnTopCascade(getSuit(prevCard), getSuit(card))) {
        return false;
      }
      prevCard = card;
    }
    return true;
  }

  @Override
  public void movePile(int srcPile, int numCards, int destPile)
      throws IllegalArgumentException, IllegalStateException {
    throwExceptionIfGameHasntStarted();
    if (srcPile >= numPiles || srcPile < 0 || destPile >= numPiles || destPile < 0) {
      throw new IllegalArgumentException("invalid pile numbers: " + srcPile + "/" + destPile);
    }
    if (srcPile == destPile) {
      throw new IllegalArgumentException("cannot move the piles to its current location");
    }

    if (cascadePiles[srcPile].size() < numCards || numCards <= 0) {
      throw new IllegalArgumentException("Trying to move too many cards");
    }


    if (!isPileVisible(srcPile, numCards)) {
      throw new IllegalArgumentException("can only move visible cards");
    }

    CardStack<StandardPlayingCard> toMove = cascadePiles[srcPile].firstN(numCards);

    if (!validBuild(toMove)) {
      throw new IllegalStateException("invalid build to move");
    }

    if (!canPutOnTopCascade(toMove, cascadePiles[destPile])) {
      throw new IllegalStateException("Illegal Move");
    }
    for (int i = 0; i < numCards; i += 1) {
      cascadePiles[srcPile].drawCard();
    }

    cascadePiles[destPile].add(toMove);
    visibleCascade[srcPile] -= numCards;
    visibleCascade[destPile] += numCards;
    revealNextIfNeeded(srcPile);
  }

  @Override
  public void moveDraw(int destPile) {
    throwExceptionIfGameHasntStarted();
    if (destPile >= cascadePiles.length || destPile < 0) {
      throw new IllegalArgumentException("invalid pile number: " + destPile);
    }
    if (drawPile.isEmpty()) {
      throw new IllegalStateException("no cards in the draw pile");
    }
    CardStack<StandardPlayingCard> toMove = drawPile.firstN(1);
    if (!canPutOnTopCascade(toMove, cascadePiles[destPile])) {
      throw new IllegalStateException("Illegal Move");
    }
    cascadePiles[destPile].push(drawPile.drawCard());

    if (!deck.isEmpty()) {
      drawPile.pushToBottom(deck.drawCard());
    }
    visibleCascade[destPile] += 1;
  }

  @Override
  public void moveToFoundation(int srcPile, int foundationPile) {
    throwExceptionIfGameHasntStarted();
    if (srcPile >= cascadePiles.length || foundationPile >= foundation.length || srcPile < 0
        || foundationPile < 0) {
      throw new IllegalArgumentException("invalid pile number: " + srcPile + "/" + foundationPile);
    }
    if (cascadePiles[srcPile].isEmpty()) {
      throw new IllegalStateException("no cards in the src pile");
    }

    Card toMove = cascadePiles[srcPile].peek();

    if (!canPutOnTopFoundation(toMove, foundationPile)) {
      throw new IllegalStateException("Illegal Move");
    }

    foundation[foundationPile].push(cascadePiles[srcPile].drawCard());
    visibleCascade[srcPile] -= 1;
    revealNextIfNeeded(srcPile);
  }

  @Override
  public void moveDrawToFoundation(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    throwExceptionIfGameHasntStarted();
    if (foundationPile >= foundation.length || foundationPile < 0) {
      throw new IllegalArgumentException("invalid pile number: " + foundationPile);
    }
    if (drawPile.isEmpty()) {
      throw new IllegalStateException("no cards in the draw pile");
    }
    Card toMove = drawPile.peek();


    if (!canPutOnTopFoundation(toMove, foundationPile)) {
      throw new IllegalStateException("Illegal Move");
    }
    foundation[foundationPile].push(drawPile.drawCard());
    if (!deck.isEmpty()) {
      drawPile.pushToBottom(deck.drawCard());
    }
  }

  @Override
  public void discardDraw() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();

    if (deck.isEmpty()) {
      throw new IllegalStateException("no cards in deck to draw from");
    }

    deck.pushToBottom(drawPile.drawCard());
    drawPile.pushToBottom(deck.drawCard());

  }

  @Override
  public int getNumRows() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();
    int max = 0;
    for (CardStack<StandardPlayingCard> pile : cascadePiles) {
      max = Integer.max(max, pile.size());
    }
    return max;
  }

  @Override
  public int getNumPiles() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();
    return numPiles;
  }

  @Override
  public int getNumDraw() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();
    return numDraw;
  }

  @Override
  public boolean isGameOver() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();
    if (noMoreMoves()) {
      return true;
    }
    for (CardStack<StandardPlayingCard> pile : cascadePiles) {
      if (!pile.isEmpty()) {
        return false;
      }
    }
    return deck.isEmpty() && drawPile.isEmpty();
  }

  @Override
  public int getScore() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();
    int score = 0;
    for (CardStack<StandardPlayingCard> pile : foundation) {
      if (!pile.isEmpty()) {
        score += getNumber(pile.peek());
      }
    }
    return score;
  }

  @Override
  public int getPileHeight(int pileNum) throws IllegalArgumentException, IllegalStateException {
    throwExceptionIfGameHasntStarted();
    if (pileNum >= numPiles || pileNum < 0) {
      throw new IllegalArgumentException("invalid pile number: " + pileNum);
    }
    return cascadePiles[pileNum].size();
  }

  /**
   * returns whether there is a card in the cascade pile at the specified coordinate.
   *
   * @param pileNum the (0-indexed from the left) pile number of the cascade pile
   * @param card    the (0-indexed from the bottom) card number of the card in the pile
   * @return whether there is a card at the given coordinate
   */
  protected boolean isCardAt(int pileNum, int card) {
    if (pileNum >= numPiles || pileNum < 0) {
      return false;
    }
    return (card < cascadePiles[pileNum].size() && card >= 0);
  }

  @Override
  public StandardPlayingCard getCardAt(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    throwExceptionIfGameHasntStarted();
    if (!isCardAt(pileNum, card)) {
      throw new IllegalArgumentException("invalid card coordinates: " + pileNum + ", " + card);
    }
    if (!isCardVisible(pileNum, card)) {
      throw new IllegalArgumentException("card is not visible");
    }

    return cascadePiles[pileNum].get(cascadePiles[pileNum].size() - 1 - card);

  }

  @Override
  public StandardPlayingCard getCardAt(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    throwExceptionIfGameHasntStarted();
    if (foundationPile >= foundation.length || foundationPile < 0) {
      throw new IllegalArgumentException("invalid pile number: " + foundationPile);
    }
    if (foundation[foundationPile].isEmpty()) {
      return null;
    }
    return foundation[foundationPile].peek();
  }

  @Override
  public boolean isCardVisible(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    throwExceptionIfGameHasntStarted();
    if (pileNum >= numPiles || pileNum < 0) {
      throw new IllegalArgumentException("invalid pile number: " + pileNum);
    }
    int pileSize = cascadePiles[pileNum].size();
    if (card >= pileSize || card < 0) {
      throw new IllegalArgumentException("invalid card number: " + card);
    }

    return card >= (pileSize - visibleCascade[pileNum]);
  }

  @Override
  public List<StandardPlayingCard> getDrawCards() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();
    ArrayList<StandardPlayingCard> drawCards = new ArrayList<>();
    for (int i = 0; i < Math.min(getNumDraw(), drawPile.size()); i += 1) {
      drawCards.add(drawPile.get(i));
    }
    return drawCards;
  }

  @Override
  public int getNumFoundations() throws IllegalStateException {
    throwExceptionIfGameHasntStarted();
    return foundation.length;
  }


  //HELPERS

  private boolean noMoreMoves() {
    return deck.isEmpty() && drawPile.isEmpty() && !canMoveToFoundation()
        && !canMoveDrawToCascade();
  }

  private boolean canMoveDrawToCascade() {

    if (drawPile.isEmpty()) {
      return false;
    }
    CardStack<StandardPlayingCard> toMove = drawPile.firstN(1);
    for (CardStack<StandardPlayingCard> pile : cascadePiles) {
      if (canPutOnTopCascade(toMove, pile)) {
        return true;
      }
    }
    return false;

  }

  private boolean canMoveToFoundation() {
    for (CardStack<StandardPlayingCard> pile : cascadePiles) {
      if (!pile.isEmpty()) {
        if (canMoveToFoundation(pile.peek())) {
          return true;
        }
      }
    }
    if (!drawPile.isEmpty()) {
      for (CardStack<StandardPlayingCard> pile : cascadePiles) {
        if (canPutOnTopCascade(drawPile.firstN(1), pile)) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean canMoveToFoundation(StandardPlayingCard card) {
    for (int i = 0; i < foundation.length; i++) {

      if (canPutOnTopFoundation(card, i)) {
        return true;
      }

    }
    return false;
  }

  /**
   * throws an exception if the {@code startGame()} has not been called.
   *
   * @throws IllegalStateException if the game hasn't started
   */
  protected void throwExceptionIfGameHasntStarted() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("game has not started");
    }
  }


  private boolean canPutOnTopFoundation(Card card, int foundationNumber) {
    if (foundation[foundationNumber].isEmpty()) {
      return card.toString().charAt(0) == 'A';
    }
    Card foundationCard = foundation[foundationNumber].peek();
    return (getNumber(card) == getNumber(foundationCard) + 1) && hasSameSuit(card, foundationCard);
  }

  /**
   * returns the suit of the card.
   *
   * @param card the card we are getting the suit of
   * @return the suit of the given card
   */
  protected Suit getSuit(Card card) {
    String suitString = card.toString().substring(card.toString().length() - 1);
    return switch (suitString) {
      case "♢" -> Suit.DIAMOND;
      case "♣" -> Suit.CLUB;
      case "♡" -> Suit.HEART;
      case "♠" -> Suit.SPADE;
      default -> throw new IllegalArgumentException("invalid card string: " + card.toString());
    };
  }

  private boolean hasSameSuit(Card card1, Card card2) {
    String string1 = card1.toString();
    String string2 = card2.toString();

    String suit1 = string1.substring(string1.length() - 1);
    String suit2 = string2.substring(string2.length() - 1);
    return suit1.equals(suit2);
  }

  /**
   * returns whether the given card can be put on an empty cascade pile.
   *
   * @param card the card we are checking
   * @return whether the given card can be put on an empty cascade pile
   * @throws IllegalArgumentException if the card is null
   */
  protected boolean canPutOnEmptyCascade(StandardPlayingCard card) throws IllegalArgumentException {
    if (card == null) {
      throw new IllegalArgumentException("null card");
    }
    return getNumber(card) == 13;
  }

  private boolean canPutOnTopCascade(CardStack<StandardPlayingCard> bottom,
                                     CardStack<StandardPlayingCard> top) {
    if (bottom == null || bottom.contains(null)) {
      throw new IllegalArgumentException("bottom contains or is null");
    }
    if (top == null || top.contains(null)) {
      throw new IllegalArgumentException("top contains or is null");
    }

    if (bottom.isEmpty()) {
      return true;
    }
    if (top.isEmpty()) {
      return canPutOnEmptyCascade(bottom.peekAtBottom());
    }

    ColoredCard topCard = top.peek();
    ColoredCard bottomCard = bottom.peekAtBottom();
    if (getNumber(bottomCard) != getNumber(topCard) - 1) {
      return false;
    }
    return canPutSuitOnTopCascade(getSuit(bottomCard), getSuit(topCard));
  }

  private void initializeFoundationPiles() {
    int aces = 0;

    for (Card card : deck) {
      if (card.toString().charAt(0) == 'A') {
        aces++;
      }
    }
    foundation = new StandardCardStack[aces];
    for (int i = 0; i < aces; i++) {
      foundation[i] = new StandardCardStack();
    }
  }

  private void initializeCascadePiles() {
    cascadePiles = new StandardCardStack[numPiles];
    visibleCascade = new int[numPiles];
    for (int i = 0; i < numPiles; i++) {
      cascadePiles[i] = new StandardCardStack();
      visibleCascade[i] = 1;
    }
  }

  /**
   * returns whether (based solely on suit), the bottom suit can be placed on the top suit in
   * a cascade pile.
   *
   * @param bottom the suit of the bottom card
   * @param top    the suit of the top card
   * @return whether the bottom suit can be placed on the top suit
   * @throws IllegalArgumentException if any argument is null
   */
  protected boolean canPutSuitOnTopCascade(Suit bottom, Suit top) throws IllegalArgumentException {
    if (bottom == null || top == null) {
      throw new IllegalArgumentException("bottom or top is null");
    }
    return switch (bottom) {
      case CLUB, SPADE -> (top == Suit.HEART || top == Suit.DIAMOND);
      case DIAMOND, HEART -> (top == Suit.SPADE || top == Suit.CLUB);
    };
  }

  // checks if a deck is invalid
  private boolean invalid(List<StandardPlayingCard> deck) {
    List<StandardPlayingCard> clone = new ArrayList<>();

    for (StandardPlayingCard card : deck) {
      clone.add(card);
    }
    int numAces = 0;
    for (StandardPlayingCard card : clone) {
      if (card.toString().charAt(0) == 'A') {
        numAces++;
      }
    }
    if (numAces == 0) {
      return true;
    }

    if (deck.size() % numAces != 0) {
      return true;
    }
    int lenRuns = deck.size() / numAces;

    for (int i = lenRuns + 1; i <= 13; i++) {
      for (Suit suit : Suit.values()) {
        if (deck.contains(new StandardPlayingCard(i, suit))) {
          return true;
        }
      }
    }

    while (!clone.isEmpty()) {
      for (Suit suit : Suit.values()) {

        if (!validRun(suit, clone, lenRuns) || deck.size() % numAces != 0) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean validRun(Suit suit, List<StandardPlayingCard> deck, int runLen) {
    if (deck.isEmpty() || !deck.contains(new StandardPlayingCard(1, suit))) {
      return true;
    }
    for (int i = 1; i <= runLen; i++) {
      if (!deck.remove(new StandardPlayingCard(i, suit))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof BasicKlondike)) {
      return false;
    }

    BasicKlondike model = (BasicKlondike) o;
    return Arrays.equals(model.foundation, foundation) && model.deck.equals(deck)
        && Arrays.equals(model.cascadePiles, cascadePiles) && model.drawPile.equals(drawPile)
        && model.visibleCascade.equals(visibleCascade);


  }

  @Override
  public String toString() {
    return "KlondikeModel: \n" + "Deck: " + deck.toString() + "\n" + "Foundation Piles: "
        + Arrays.toString(foundation) + "\n" + "Cascade Piles: " + Arrays.toString(cascadePiles)
        + "\n";
  }

  /**
   * returns the number of the given card.
   *
   * @param card the card we are inspecting
   * @return the number of the given card
   */
  protected int getNumber(Card card) {
    if (card.toString().charAt(0) == 'A') {
      return 1;
    }
    if (card.toString().charAt(0) == 'K') {
      return 13;
    }
    if (card.toString().charAt(0) == 'Q') {
      return 12;
    }
    if (card.toString().charAt(0) == 'J') {
      return 11;
    }
    if (card.toString().charAt(0) == '1') {
      return 10;
    }
    try {
      return Integer.parseInt(card.toString().substring(0, 1));
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Invalid card toString() format: " + card.toString());
    }
  }

  private void revealNextIfNeeded(int pile) {
    if (visibleCascade[pile] == 0 && !cascadePiles[pile].isEmpty()) {
      visibleCascade[pile] = 1;
    }
  }

  // returns whether the bottom numCards cards in a cascadePile are visible
  private boolean isPileVisible(int srcPile, int numCards) {
    int pileSize = cascadePiles[srcPile].size();
    // Check the bottom numCards (the last numCards in the pile)
    for (int i = pileSize - numCards; i < pileSize; i++) {
      if (!isCardVisible(srcPile, i)) {
        return false;
      }
    }
    return true;
  }
}
