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
    entries.add(entry);
    this.size++;
  }
  
  public Entry pop() throws EmptyStackException {
    this.entries.remove(this.size - 1);
    this.size--;
    Entry popped = this.entries.get(this.size - 1);
    this.entries.remove(this.size - 1);
    this.size--;
    return popped;
  }
  
  public Entry top() throws EmptyStackException {
    Entry popped = this.entries.get(this.size - 1);
    // Fetching the last item in the array before it'll be removed from the array.
    return popped;
  }
}
