package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestNumStack {
  private NumStack numStack;

  @BeforeEach
  public void setup() {
    numStack = new NumStack();
  }

 //Test 1
 // Testing a newly created stack to see that it has size zero.
 // Title: TestStack Test 1 Author: Dave Cohen Date: 09/10/2023 Availability: TDD Panpoto video
 @Test
 void testNumStackSizeZero() {
   assertEquals(numStack.size(), 0, "Test a newly created stack to see that it has size zero.");
 }

 // Test 2 and Test 13 (modifications)
 // Testing that pushing on to the stack increases the size of an empty stack to equate to 1.
 // Title: TestStack Test 2 Author: Dave Cohen Date: 09/10/2023 Availability: TDD Panpoto video
 @Test
 void testPushIncreasesSize() {
   assertEquals(numStack.size(), 0, "Test that the size of the stack initally is 0.");
//   Entry entry = new Entry(5);
   numStack.push(5);
   assertEquals(numStack.size(), 1, "Test that the push increases the size of an empty stack.");
 }

 // Test 3
 // Testing that popping from an empty stack throws an exception.
 // Title: TestStack Test 3 Author: Dave Cohen Date: 09/10/2023 Availability: TDD Panpoto video
 @Test
 void testEmptyPopThrowsException() {
   assertThrows(EmptyStackException.class, () -> numStack.pop(),
       "You cannot pop from an empty stack.");
 }

 // Test 4 and Test 14 (modifications)
 // Testing that pushing something on to the stack and then popping it twice should throw an
 // exception as the stack would be empty.
 // Title: TestStack Test 4 Author: Dave Cohen Date: 09/10/2023 Availability: TDD Panpoto video
 @Test
 void pushThenPopThrowsException() throws BadTypeException {
//   Entry entry = new Entry(5.0f);
   numStack.push(5.0f);
   float poppedEntry = numStack.pop();
   assertEquals(poppedEntry, 5, "Pushing a five then popping it should return 5.");
   assertEquals(numStack.size(), 0, "Pushing a five then popping it should give an empty stack.");
   assertThrows(EmptyStackException.class, () -> numStack.pop(),
       "Push, pop; pop should throw an exception.");
 }

 // Test 5 and Test 15 (modifications)
 // Testing that pushing two items on to the stack and then popping twice would give an empty
 // stack. Then popping again should throw an exception as the stack is empty.
 // Title: TestStack Test 5 Author: Dave Cohen Date: 09/10/2023 Availability: TDD Panpoto video
 @Test
 void pushTwiceThenPop() throws EmptyStackException, BadTypeException {
   float entry1 = 5.9f;
   numStack.push(entry1);
   
   entry1 = 17.3f;
   numStack.push(entry1);
   
   assertEquals(numStack.size(), 2, "Pushing twice should give size 2.");
   assertEquals(numStack.pop(), 17.3f,
       "Pushing twice then popping should return the second thing pushed.");
   assertEquals(numStack.pop(), 5.9f,
       "Pushing twice and then popping once should return the first thing pushed.");
   assertEquals(numStack.size(), 0, "Pushing a five then popping it should give an empty stack.");
   assertThrows(EmptyStackException.class, () -> numStack.pop(),
       "Push, pop; pop should throw an exception.");
 }

 // Test 6
 // Testing that pushing 1000 items on to the stack should actively increase the size of the stack.
 // Title: TestStack Test 6 Author: Dave Cohen Date: 09/10/2023 Availability: TDD Panpoto video
 @Test
 void pushLots() {
   
   for (int index = 0; index < 1000; index++) {
     float entry = index + 5;
     numStack.push(entry);
     assertEquals(numStack.size, index + 1, "Pushing should increase the size.");
   }
 }

// // Test 7
// // Testing that items can be added to the stack that are non-number tokens.
// @Test
// void pushNonNumberToken() {
//   Entry entry1 = new Entry("+");
//   numStack.push(entry1);
//   assertEquals(numStack.size(), 1, "Pushing one non-number token should return 1.");
//   Entry entry2 = new Entry(")");
//   numStack.push(entry2);
//   assertEquals(numStack.size(), 2, "Pushing one non-number token after another should return 2.");
// }

 // Test 8
 // Testing that the item at the top of the stack can be viewed without removing it.
 @Test
 void topNumStackNoItems() {
   assertThrows(EmptyStackException.class, () -> numStack.top(),
       "No items in the list, top should throw an exception.");
 }

 // Test 9
 // Testing that the item at the top of the list can be viewed without removing it if there is only
 // one item in the list.
 @Test
 void topNumStackOneItem() throws EmptyStackException, BadTypeException {
   float entry = 4.6f;
   numStack.push(entry);
   float topEntry = numStack.top();
   assertEquals(entry, topEntry,
       "Checking whether the top-most item in the array equates "
       + "to the actual top value within the array.");
 }

 // Test 10
 // Testing that the item at the top of the list can be viewed without removing it if there are
 // more than one items in the list.
 @Test
 void topNumStackMultipleItems() throws EmptyStackException, BadTypeException {
   float entry = 1.38f;
   numStack.push(entry);
   entry = 2.98f;
   numStack.push(entry);
   // Adding two new items on to the list.
   float topEntry = numStack.top();
   assertEquals(entry, topEntry,
       "Checking whether the top-most item in the array equates "
       + "to the actual top value within the array.");
 }

 // Test 11
 // Testing that the item at the top of the list cannot be viewed without removing it after it has
 // already been popped.
 @Test
 void topAfterOnePop() throws EmptyStackException, BadTypeException {
   float entry = 3.54f;
   numStack.push(entry);
   numStack.pop();
   assertThrows(EmptyStackException.class, () -> numStack.top(),
       "No items in the list, top should throw an exception.");
 }

 // Test 12
 // Testing that the item at the top of the list can be viewed and not removed if there are
 // multiple items in the list.
 @Test
 void topAfterMutiplePops() throws EmptyStackException, BadTypeException {
   float entry = 2.89f;
   numStack.push(entry);
   numStack.push(2.98f);
   // Adding two new items on to the list.
   numStack.pop();
   float topEntry = numStack.top();
   assertEquals(entry, topEntry,
       "Checking whether the top-most item in the array equates "
       + "to the actual top value within the array.");
 }
 
}
