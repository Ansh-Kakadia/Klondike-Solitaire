package klondike.model.klondike;

/**
 * represents a mutable stack of cards (LIFO).
 * items are both added and removed from the top of the stack.
 * methods are meant to emulate going through a deck of card, so orders may be different
 * to similar methods in java.utils.Stack.
 */
public interface CardStack<C extends Card> extends Iterable<C> {

  /**
   * takes the top card off the stack and returns it.
   *
   * @return the top card off the stack
   * @throws IllegalStateException if the stack is empty
   */
  C drawCard();

  /**
   * returns the card at the bottom of the stack.
   *
   * @return the card at the bottom of the stack
   * @throws IllegalStateException if the stack is empty
   */
  C removeFromBottom();

  /**
   * adds the given card to the bottom of the stack.
   *
   * @param card the card to be added to the bottom of the stack
   */
  void pushToBottom(C card);

  /**
   * returns at the top card of the stack without removing it.
   *
   * @return the top card of the stack
   * @throws IllegalStateException if the stack is empty
   */
  C peek();

  /**
   * returns the number of cards in this stack.
   *
   * @return the number of cards in this stack
   */
  int size();

  /**
   * adds another card to the top of the stack.
   *
   * @param card the card to be put on top of the stack
   *
   */
  void push(C card);

  /**
   * returns whether this stack is empty.
   *
   * @return whether this stack is empty
   */
  boolean isEmpty();

  /**
   * returns the top n cards of the stack.
   * in the order of how cards would be dealt with {@code drawCard}.
   * if there are less than n cards, returns the number of cards allowed.
   *
   * @param n the number of cards to return
   * @return the top n cards of the stack
   */
  CardStack<C> firstN(int n);

  /**
   * returns whether the card is in the stack.
   *
   * @return whether the card is in the stack
   */
  boolean contains(C card);

  /**
   * adds the given stack to this stack, while removing all cards from given stack
   * cards at the top of {@code cards} will be at the top of this stack after
   * completion. removes all cards from the given stack.
   *
   * @param cards the cards to be added to this stack
   */
  void add(CardStack<C> cards);

  /**
   * returns the card at the bottom of the stack.
   *
   * @return the card at the bottom of the stack
   * @throws IllegalStateException if the stack is empty
   */
  C peekAtBottom();

  /**
   * returns a card stack with the same cards in reverse order.
   *
   * @return this stack reversed
   */
  CardStack<C> reverse();

  /**
   * returns the card at the given index (0-indexed).
   *
   * @param index the index of the card
   * @return the card at the given index
   * @throws IndexOutOfBoundsException if the index is negative or {@code index >= size()}
   */
  C get(int index) throws IndexOutOfBoundsException;
}