package klondike.model.klondike;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;


/**
 * represents a stack of BasicPlayingCards.
 * items are pushed onto and removed from the top of the stack.
 * be careful of how methods get cards from the stack, as it may differ from
 * similar methods in java.util.Stack
 */
public class StandardCardStack implements CardStack<StandardPlayingCard> {

  private final Stack<StandardPlayingCard> stack;

  /**
   * constructs and empty stack of cards.
   */
  public StandardCardStack() {
    stack = new Stack<>();
  }

  /**
   * constructs this stack of cards.
   * initially contains runs of A, 2, 3, ..., K in the suit order
   * Spade Club Diamond Heart, with the King of Hearts is on the top.
   *
   * @param shuffle whether this stack should be shuffled upon construction
   */
  public StandardCardStack(boolean shuffle) {
    stack = new Stack<StandardPlayingCard>();
    for (Suit suit : Suit.values()) {
      for (int number = 1; number <= 13; number++) {
        stack.push(new StandardPlayingCard(number, suit));
      }
    }
    if (shuffle) {
      Collections.shuffle(stack);
    }
  }

  /**
   * constructs a new PlayingCardStack using the given cards. elements
   * towards the beginning of the list are on the top of the stack.
   * after completion the given list will be unconnected to this object.
   *
   * @param cards the cards initially in this deck
   * @throws IllegalArgumentException if any of the cards are null
   */
  public StandardCardStack(List<StandardPlayingCard> cards) {
    if (cards == null || cards.contains(null)) {
      throw new IllegalArgumentException("list cannot be or contain null");
    }
    stack = new Stack<StandardPlayingCard>();
    load(cards); //exception is thrown in this method
  }

  /**
   * returns this object as a string.
   *
   * @return this object as a string
   */
  @Override
  public String toString() {
    return stack.toString();
  }

  @Override
  public boolean equals(Object o) {
    if (o == null) {
      return false;
    }
    if (this == o) {
      return true;
    }
    if (!(o instanceof CardStack<?>)) {
      return false;
    }

    CardStack<?> cardStack = (CardStack<?>) o;
    if (cardStack.size() != stack.size()) {
      return false;
    }

    Iterator<?> cardIterator = cardStack.iterator();
    Iterator<StandardPlayingCard> cardIterator2 = stack.iterator();
    while (cardIterator.hasNext() && cardIterator2.hasNext()) {
      if (!cardIterator.next().toString().equals(cardIterator2.next().toString())) {
        return false;
      }
    }
    return true;
  }

  /**
   * returns a hashcode for this object.
   *
   * @return a hashcode for this object
   */
  @Override
  public int hashCode() {
    return stack.hashCode();
  }


  private void load(List<StandardPlayingCard> cards) {
    for (int i = cards.size() - 1; i >= 0; i--) {
      StandardPlayingCard card = cards.get(i);
      stack.push(card);
    }
  }

  @Override
  public CardStack<StandardPlayingCard> firstN(int n) {
    CardStack<StandardPlayingCard> cardStack = new StandardCardStack();
    for (int i = 0; i < n; i++) {
      if (i >= stack.size()) {
        break;
      }
      cardStack.push(get(i));
    }

    return cardStack.reverse();

  }

  @Override
  public boolean contains(StandardPlayingCard card) {
    return stack.contains(card);
  }

  @Override
  public void add(CardStack<StandardPlayingCard> cards) {
    if (cards == null || cards.contains(null)) {
      throw new IllegalArgumentException("cards cannot be or contain null");
    }

    CardStack<StandardPlayingCard> temp = new StandardCardStack();
    while (!cards.isEmpty()) {
      temp.push(cards.drawCard());
    }
    while (!temp.isEmpty()) {
      stack.push(temp.drawCard());
    }
  }

  @Override
  public StandardPlayingCard peekAtBottom() {
    if (stack.isEmpty()) {
      throw new IllegalStateException("Stack is empty");
    }

    return stack.getFirst();
  }

  @Override
  public CardStack<StandardPlayingCard> reverse() {
    StandardCardStack reversed = new  StandardCardStack();
    for (StandardPlayingCard card : this) {
      reversed.push(card);
    }
    return reversed;
  }

  /**
   * returns the card {@code index} away from the top of the stack (0-indexed).
   *
   * @param index the index of the card
   * @return the card at the given index
   * @throws IllegalArgumentException if the index is negative or is greater than or equal to the
   *                                  size of this stack
   */
  @Override
  public StandardPlayingCard get(int index) throws IllegalArgumentException {
    if (index < 0 || index >= stack.size()) {
      throw new IllegalArgumentException("index out of bounds");
    }
    return stack.get(size() - 1 - index);
  }

  @Override
  public void pushToBottom(StandardPlayingCard card) {
    Stack<StandardPlayingCard> temp = new Stack<>();
    while (!stack.isEmpty()) {
      temp.push(stack.pop());
    }
    stack.push(card);
    while (!temp.isEmpty()) {
      stack.push(temp.pop());
    }
  }

  @Override
  public StandardPlayingCard removeFromBottom() {
    if (stack.isEmpty()) {
      throw new IllegalStateException("Stack is empty");
    }
    Stack<StandardPlayingCard> temp = new Stack<>();
    while (!stack.isEmpty()) {
      temp.push(stack.pop());
    }
    StandardPlayingCard card = temp.pop();
    while (!temp.isEmpty()) {
      stack.push(temp.pop());
    }
    return card;
  }

  /**
   * places the given card on top of the stack.
   *
   * @param card the card to be placed on top of the stack
   */
  @Override
  public void push(StandardPlayingCard card) {
    stack.push(card);
  }

  /**
   * checks if this stack is empty.
   *
   * @return if this stack is empty
   */
  @Override
  public boolean isEmpty() {
    return stack.isEmpty();
  }

  /**
   * returns the top card without removing it.
   *
   * @return the top card
   * @throws IllegalStateException if the stack is empty
   */
  @Override
  public StandardPlayingCard peek() throws IllegalStateException {
    if (stack.isEmpty()) {
      throw new IllegalStateException("Stack is empty");
    }
    return stack.peek();
  }

  /**
   * removes and returns the top card of the stack.
   *
   * @return the top card in the stack
   * @throws IllegalStateException if the stack is empty
   */
  @Override
  public StandardPlayingCard drawCard() throws IllegalStateException {
    if (stack.isEmpty()) {
      throw new IllegalStateException("Stack is empty");
    }
    return stack.pop();
  }

  /**
   * returns the number of cards in this stack.
   *
   * @return the number of cards in this stack
   */
  @Override
  public int size() {
    return stack.size();
  }

  /**
   * returns an iterator for this stack of cards. the cards at the top of the pile should come
   * first in the iterator.
   *
   * @return an iterator for this stack of cards
   */
  public Iterator<StandardPlayingCard> iterator() {
    ArrayList<StandardPlayingCard> cardList = new ArrayList<StandardPlayingCard>();
    for (int i = 0; i < stack.size(); i++) {
      cardList.add(get(i));
    }

    return cardList.iterator();
  }
}


