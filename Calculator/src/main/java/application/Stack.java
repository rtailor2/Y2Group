package application;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

/**
 * The main operations for the stack, including the size of the array list, pushing items on to the
 * array list, popping items from the array list, and viewing the top item in the array stack.
 * 
 * @author Reisha Tailor 101008748
 */
public class Stack {

  List<Entry> entries = new ArrayList<>();
  int size = 0;

  // /**
  // * The constructor initialising the initial state of the stack and its size.
  // *
  // * @param size Keeps track of the size of the array.
  // * @param entries The array list that acts as the stack.
  // */
  // public Stack(int size, List<Entry> entries) {
  // super();
  // this.size = size;
  // this.entries = entries;
  // }

  public int size() {
    return this.size;
  }

  // Adding/pushing the token on to the array list of "entries". As the size of the array has
  // increased by 1, this will be represented by size being incremented.
  public void push(Entry entry) {
    entries.add(entry);
    this.size++;
  }

  /**
   * Takes the most recently added item from the array list and removes it from the list.
   * 
   * @return The popped item from the array.
   * @throws EmptyStackException If there are no items left in the array list, no items to remove
   *         from the array.
   */
  public Entry pop() throws EmptyStackException {
    try {
      Entry popped = this.entries.get(this.size - 1);
      this.entries.remove(this.size - 1);
      this.size--;
      return popped;
    } catch (IndexOutOfBoundsException e) {
      throw new EmptyStackException();
    }
    // if (size == 0) {
    // throw new EmptyStackException();
    // // If there are no items left in the array list, there is nothing to remove/pop from the
    // // array. Therefore an exception is thrown.
    // }
    // Entry popped = entries.get(size());
    // // Fetching the last item in the array before it'll be removed from the array.
    // entries.remove(entries.size() - 1); // Removing the last item from the array.
    // size = size--;
    // // The size of the array has decreased by one and size does too to represent that.
    // return popped; // Returning the popped item from the array.
  }

  /**
   * Takes the most recently added item from the array list and returns it.
   * 
   * @return The top most item in the stack.
   * @throws EmptyStackException If there are no items left in the array list, no items to remove
   *         from the array.
   */
  public Entry top() throws EmptyStackException {
    if (this.size == 0) {
      throw new EmptyStackException();
      // If there are no items left in the array list, an exception is thrown.
    } else {
      Entry popped = this.entries.get(this.size - 1);
      // Fetching the last item in the array before it'll be removed from the array.
      return popped; // Returning the popped item from the array.
    }
  }

}
