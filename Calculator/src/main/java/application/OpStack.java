package application;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

/**
 * A representation of a stack for storing numerical values in the form of floats.
 * Provides operations for the stack such as push, pop, and top.
 * The stack can store floating-point numbers.
 * The stack can be manipulated using the methods push, pop, and top.
 * This class supports ONLY numerical tokens.
 * 
 * @author Reisha Tailor
 */
public class OpStack {
  // private Stack<Entry> numStack;

  List<Entry> entries = new ArrayList<>();
  int size = 0;

  public int size() {
    return this.size;
  }

  /**
   * Pushes a floating-point value on to the stack.
   * 
   * @param value The value which would be pushed on to the stack.
   */
  public void push(Symbol value) {
    Entry entry = new Entry(value);
    entries.add(entry);
    this.size++;
  }

  /**
   * Pops the top value from the stack.
   * 
   * @return The popped value.
   * @throws EmptyStackException if the stack is empty.
   * @throws BadTypeException if the top entry is not a number (float).
   */
  public Symbol pop() throws EmptyStackException, BadTypeException {
    try {
      Entry popped = this.entries.get(this.size - 1);
      this.entries.remove(this.size - 1);
      this.size--;
      return popped.getValue();
    } catch (IndexOutOfBoundsException e) {
      throw new EmptyStackException();
    }
  }

  /**
   * Gets the top value from the stack without removing it and returns it.
   * 
   * @return The top value.
   * @throws EmptyStackException if the stack is empty.
   * @throws BadTypeException if the top entry is not a number (float).
   */
  public Symbol top() throws EmptyStackException, BadTypeException {
    if (this.size == 0) {
      throw new EmptyStackException();
      // If there are no items left in the array list, an exception is thrown.
    } else {
      Symbol popped = (this.entries.get(this.size - 1)).getValue();
      // Fetching the last item in the array before it'll be removed from the array.
      return popped; // Returning the popped item from the array.
    }
  }
}


