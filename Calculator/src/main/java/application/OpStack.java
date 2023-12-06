package application;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

public class OpStack {
  // private Stack<Entry> numStack;

  List<Entry> entries = new ArrayList<>();
  int size = 0;

  public int size() {
    return this.size;
  }

  public void push(Symbol symbol) {
    Entry entry = new Entry(symbol);
    entries.add(entry);
    this.size++;
  }

  public Symbol pop() throws EmptyStackException, BadTypeException {
    try {
      Entry popped = this.entries.get(this.size - 1);
      this.entries.remove(this.size - 1);
      this.size--;
      return popped.getSymbol();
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
      Symbol popped = (this.entries.get(this.size - 1)).getSymbol();
      // Fetching the last item in the array before it'll be removed from the array.
      return popped; // Returning the popped item from the array.
    }
  }
}


