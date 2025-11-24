package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Iterator;
import klondike.model.klondike.CardStack;
import klondike.model.klondike.StandardCardStack;
import klondike.model.klondike.StandardPlayingCard;
import klondike.model.klondike.Suit;
import org.junit.Test;

/**
 * represents tests for the {@code StandardCardStack} class.
 */
public class StandardCardStackTests {

  private CardStack<StandardPlayingCard> stack1;
  private CardStack<StandardPlayingCard> emptyStack;

  private void init() {
    stack1 = new StandardCardStack();
    stack1.push(new StandardPlayingCard(3, Suit.SPADE));
    stack1.push(new StandardPlayingCard(2, Suit.SPADE));
    stack1.push(new StandardPlayingCard(1, Suit.SPADE));

    emptyStack = new StandardCardStack();
  }


  @Test
  public void testStackIterator() {
    init();
    Iterator<StandardPlayingCard> iterator = stack1.iterator();
    assertEquals(new StandardPlayingCard(1, Suit.SPADE), iterator.next());
    assertEquals(new StandardPlayingCard(2, Suit.SPADE), iterator.next());
    assertEquals(new StandardPlayingCard(3, Suit.SPADE), iterator.next());
    assertFalse(iterator.hasNext());
  }

  @Test
  public void testSingleFirstN() {
    StandardPlayingCard card = new StandardPlayingCard(1, Suit.SPADE);
    CardStack<StandardPlayingCard> stack = new StandardCardStack();
    stack.push(new StandardPlayingCard(9, Suit.SPADE));
    stack.push(card);

    assertEquals(card, stack.firstN(1).peek());
    assertEquals(card, stack.firstN(2).peek());
    assertEquals(card, stack.firstN(3).peek());
  }

  @Test (expected = IllegalStateException.class)
  public void testDrawException() {
    init();
    emptyStack.drawCard();
  }

  @Test (expected = IllegalStateException.class)
  public void testPeekAtBottomException() {
    init();
    emptyStack.peekAtBottom();
  }

  @Test (expected = IllegalStateException.class)
  public void testPeekException() {
    init();
    emptyStack.peek();
  }

  @Test (expected = IllegalStateException.class)
  public void testRemoveFromBottomException() {
    init();
    emptyStack.removeFromBottom();
  }

  @Test
  public void testGetIsFromTop() {
    init();
    assertEquals(new StandardPlayingCard(1, Suit.SPADE), stack1.get(0));
    assertEquals(new StandardPlayingCard(2, Suit.SPADE), stack1.get(1));
    assertEquals(new StandardPlayingCard(3, Suit.SPADE), stack1.get(2));
  }

  @Test
  public void testReverse() {
    init();
    assertEquals(emptyStack, emptyStack.reverse());
    CardStack<StandardPlayingCard> stack1Rev =  stack1.reverse();
    assertEquals(new StandardPlayingCard(3, Suit.SPADE), stack1Rev.get(0));
    assertEquals(new StandardPlayingCard(2, Suit.SPADE), stack1Rev.get(1));
    assertEquals(new StandardPlayingCard(1, Suit.SPADE), stack1Rev.get(2));

  }

  @Test
  public void testAdd() {
    init();

    CardStack<StandardPlayingCard> testStack = new  StandardCardStack();
    testStack.push(new StandardPlayingCard(1, Suit.DIAMOND));
    testStack.push(new StandardPlayingCard(2, Suit.DIAMOND));
    testStack.push(new StandardPlayingCard(3, Suit.DIAMOND));
    stack1.add(testStack);
    assertEquals(new StandardPlayingCard(3, Suit.DIAMOND), stack1.get(0));
    assertEquals(new StandardPlayingCard(2, Suit.DIAMOND), stack1.get(1));
    assertEquals(new StandardPlayingCard(1, Suit.DIAMOND), stack1.get(2));
  }

  @Test
  public void testAddClearsParam() {
    init();
    new StandardCardStack().add(stack1);
    assertTrue(stack1.isEmpty());
  }

  @Test
  public void testAddChangesSize() {
    init();
    CardStack<StandardPlayingCard> testStack = new  StandardCardStack();
    testStack.push(new StandardPlayingCard(1, Suit.SPADE));
    assertEquals(1, testStack.size());
    testStack.add(stack1);
    assertEquals(4, testStack.size());
  }

}
