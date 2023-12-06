package application;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

public class NumStack {
  // private Stack<Entry> numStack;

  List<Entry> entries = new ArrayList<>();
  int size = 0;

  public int size() {
    return this.size;
  }

  public void push(Entry entry) {
    if (entry.getType() == Type.NUMBER) {
      entries.add(entry);
      this.size++;
    }
  }

  public Entry pop() throws EmptyStackException, BadTypeException {
    try {

      Entry popped = this.entries.get(this.size - 1);

      if (popped.getType() == Type.NUMBER) {
        this.entries.remove(this.size - 1);
        this.size--;
        return popped;
      } else {
        throw new BadTypeException("Expected a number on the stack.");
      }
    } catch (IndexOutOfBoundsException e) {
      throw new EmptyStackException();
    }
    
  }

  public Entry top() throws EmptyStackException, BadTypeException {
    if (this.size == 0) {
      throw new EmptyStackException();
      // If there are no items left in the array list, an exception is thrown.
    } else {
      Entry popped = this.entries.get(this.size - 1);
      // Fetching the last item in the array before it'll be removed from the array.
      if (popped.getType() == Type.NUMBER) {
        return popped; // Returning the popped item from the array.
      } else {
        throw new BadTypeException("Expected a number on the stack.");
      }
    }
  }
}
