package klondike;

import static org.junit.Assert.assertEquals;

import java.util.Iterator;
import java.util.Stack;
import org.junit.Test;

/**
 * represents tests on the ordering of stacks from the {@code java.util} package.
 * used to clarify order for CardStacks implementations using java.util.Stack.
 */
public class StackOrderTests {
  private Stack<Integer> stack;

  private void init() {
    stack = new Stack<>();
    stack.push(1);
    stack.push(2);
    stack.push(3);
  }

  @Test
  public void testStackOrder() {
    init();
    assertEquals(1, stack.get(0), 0.01);
    assertEquals(2, stack.get(1), 0.01);
    assertEquals(3, stack.get(2), 0.01);
  }

  @Test
  public void testGetLast() {
    init();
    assertEquals(3, stack.getLast(), 0.01);
  }

  @Test
  public void testStackIterationOrder() {
    init();
    int i = 1;
    Iterator<Integer> iterator = stack.iterator();
    while (!iterator.hasNext()) {
      assertEquals(i, iterator.next(), 0.01);
      i += 1;
    }
  }

  @Test
  public void testReversedDoesntMutate() {
    init();
    Stack<Integer> stackCopy = new Stack<>();
    stackCopy.push(1);
    stackCopy.push(2);
    stackCopy.push(3);
    stack.reversed();
    assertEquals(stackCopy, stack);
  }
}
