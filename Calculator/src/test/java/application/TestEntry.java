/**
 * Tests the Entry class.
 * 
 * @author Reisha Tailor 101008748
 */

package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.BadTypeException;
import uk.ac.rhul.cs2800.Entry;
import uk.ac.rhul.cs2800.Symbol;
import uk.ac.rhul.cs2800.Type;

class TestEntry {

  // Test 1
  // Whether the entry object can be created as a float and recognised as such.
  @Test
  void creatingEntryNumber() {
    Entry entry = new Entry(4.12f);
    // Creating an entry object with a float variable.
    assertEquals(entry.getType(), Type.NUMBER);
    // Whether the entry object has the same type as a number (is a float).
  }

  // Test 2
  // Whether the entry object can be created as a non-number token and recognised as such.
  @Test
  void creatingEntrySymbol() {
    Entry entry = new Entry(Symbol.LEFT_BRACKET);
    // Creating an entry object that is a non-number token.
    assertEquals(entry.getType(), Type.SYMBOL);
  }

  // Test 3
  // Whether the entry object can be created as a string and recognised as such.
  @Test
  void creatingEntryString() {
    Entry entry = new Entry("Hello");
    // Creating an entry object that is a string.
    assertEquals(entry.getType(), Type.STRING);
  }

  // Test 4
  // Whether getType() returns the correct "type" of the Entry object.
  @Test
  void correctGetType() {
    Entry entry = new Entry(52.4f);
    assertEquals(entry.getType(), Type.NUMBER);

    entry = new Entry("Hi");
    assertEquals(entry.getType(), Type.STRING);

    entry = new Entry("+");
    assertEquals(entry.getType(), Type.STRING);

    // entry = new Entry("Invalid");
    // assertThrows(entry.getType()); // Should throw a BadType exception.

  }

  // Test 5
  // Whether getString() returns the correct string for Entry objects.
  @Test
  void correctGetString() throws BadTypeException {
    Entry entry = new Entry("Hello");
    assertEquals(entry.getString(), "Hello");
  }

  // Test 6
  // Whether getString() throws BadType if the Entry object is not a string but rather a number.
  @Test
  void throwsGetStringForNumber() {
    Entry entry = new Entry(2.34f);
    assertThrows(BadTypeException.class, () -> entry.getString(),
        "entry is a number rather than a string, should throw exception.");
  }

  // Test 7
  // Whether getString() throws BadType if the Entry object is not a string but rather a symbol.
  @Test
  void throwsGetStringForSymbol() {
    Entry entry = new Entry(Symbol.TIME);
    assertThrows(BadTypeException.class, () -> entry.getString(),
        "entry is a symbol rather than a string, should throw exception.");
  }

  // Test 8 and Test 25 (modification)
  // Whether getString() throws BadType if the Entry object is not a string but rather invalid.
  @Test
  void throwsGetStringForInvalid() {
    Entry entry = new Entry(43);
    assertThrows(BadTypeException.class, () -> entry.getString(),
        "entry is invalid rather than a string, should throw exception.");
  }

  // Test 9
  // Whether getSymbol() returns the correct string for Entry objects.
  @Test
  void correctGetSymbol() throws BadTypeException {
    Entry entry = new Entry(Symbol.DIVIDE);
    assertEquals(entry.getSymbol(), Symbol.DIVIDE);
  }

  // Test 10
  // Whether getSymbol() throws BadType if the Entry object is not a symbol but rather a string.
  @Test
  void throwsGetSymbolForString() {
    Entry entry = new Entry("Morning");
    assertThrows(BadTypeException.class, () -> entry.getSymbol(),
        "entry is a string rather than a symbol, should throw exception.");
  }

  // Test 11
  // Whether getSymbol() throws BadType if the Entry object is not a symbol but rather a number.
  @Test
  void throwsGetSymbolForNumber() {
    Entry entry = new Entry(8.56f);
    assertThrows(BadTypeException.class, () -> entry.getSymbol(),
        "entry is a number rather than a symbol, should throw exception.");
  }

  // Test 12
  // Whether getSymbol() throws BadType if the Entry object is not a symbol but rather invalid.
  @Test
  void throwsGetSymbolForInvalid() {
    Entry entry = new Entry("Invalid");
    assertThrows(BadTypeException.class, () -> entry.getSymbol(),
        "entry is invalid rather than a symbol, should throw exception.");
  }

  // Test 13
  // Whether getValue() returns the correct value for Entry objects.
  @Test
  void correctGetValue() throws BadTypeException {
    Entry entry = new Entry(6.85f);
    assertEquals(entry.getValue(), 6.85f);
  }

  // Test 14
  // Whether getValue() throws BadType if the Entry object is not a float but rather a string.
  @Test
  void throwsGetValueForString() {
    Entry entry = new Entry("Evening");
    assertThrows(BadTypeException.class, () -> entry.getValue(),
        "entry is a string rather than a float, should throw exception.");
  }

  // Test 15
  // Whether getSymbol() throws BadType if the Entry object is not a float but rather a symbol.
  @Test
  void throwsGetValueForSymbol() {
    Entry entry = new Entry(Symbol.MINUS);
    assertThrows(BadTypeException.class, () -> entry.getValue(),
        "entry is a symbol rather than a float, should throw exception.");
  }

  // Test 16
  // Whether getSymbol() throws BadType if the Entry object is not a float but rather invalid.
  @Test
  void throwsGetValueForInvalid() {
    Entry entry = new Entry("Invalid");
    assertThrows(BadTypeException.class, () -> entry.getValue(),
        "entry is invalid rather than a float, should throw exception.");
  }

  // Test 17
  // Whether two entries with the same value that are both strings are equal using equals().
  @Test
  void equalsForString() {
    Entry entry1 = new Entry("Afternoon");
    Entry entry2 = new Entry("Afternoon");


    assertTrue(entry1.equals(entry1));
    assertFalse(entry1.equals(null));
    assertTrue(entry1.equals(entry2));

    Entry entry3 = new Entry("What?");
    assertFalse(entry1.equals(entry3));
    assertFalse(entry2.equals(entry3));
  }

  // Test 18
  // Whether two entries with the same value that are both numbers are equal using equals().
  @Test
  void equalsForNumber() {
    Entry entry1 = new Entry(3.52f);
    Entry entry2 = new Entry(3.52f);
    Entry entry3 = new Entry(8.54f);


    assertTrue(entry1.equals(entry2));
    assertFalse(entry1.equals(entry3));
    assertFalse(entry2.equals(entry3));
  }

  // Test 19
  // Whether two entries with the same value that are both symbols are equal using equals().
  @Test
  void equalsForSymbol() {
    Entry entry1 = new Entry(Symbol.PLUS);
    Entry entry2 = new Entry(Symbol.PLUS);
    Entry entry3 = new Entry(Symbol.DIVIDE);

    assertTrue(entry1.equals(entry2));
    assertFalse(entry1.equals(entry3));
    assertFalse(entry2.equals(entry3));
  }

  // Test 20
  // Whether two entries with the same value that are both invalid are equal using equals().
  @Test
  void equalsForInvalid() {
    Entry entry1 = new Entry("Invalid");
    Entry entry2 = new Entry("Invalid");
    Entry entry3 = new Entry("What?!");

    assertTrue(entry1.equals(entry2));
    assertFalse(entry1.equals(entry3));
    assertFalse(entry2.equals(entry3));
  }

  // Test 21
  // Whether two entries with the same value that are both strings are equal using hashCode().
  @Test
  void hashCodeForString() {
    Entry entry1 = new Entry("Afternoon");
    Entry entry2 = new Entry("Afternoon");

    assertEquals(entry1.hashCode(), entry2.hashCode());
  }

  // Test 22
  // Whether two entries with the same value that are both numbers are equal using hashCode().
  @Test
  void hashCodeForNumber() {
    Entry entry1 = new Entry(3.52f);
    Entry entry2 = new Entry(3.52f);

    assertEquals(entry1.hashCode(), entry2.hashCode());
  }

  // Test 23
  // Whether two entries with the same value that are both symbols are equal using hashCode().
  @Test
  void hashCodeForSymbol() {
    Entry entry1 = new Entry(Symbol.PLUS);
    Entry entry2 = new Entry(Symbol.PLUS);

    assertEquals(entry1.hashCode(), entry2.hashCode());
  }

  // Test 24
  // Whether two entries with the same value that are both invalid are equal using hashCode().
  @Test
  void hashCodeForInvalid() {
    Entry entry1 = new Entry("Invalid");
    Entry entry2 = new Entry("Invalid");

    assertEquals(entry1.hashCode(), entry2.hashCode());
  }

  // // Test 26
  // // For when none of the types apply to the Entry object.
  // @Test
  // void throwsGetStringForDefaultType() {
  // Entry entry = new Entry(32);
  // assertThrows(BadTypeException.class, () -> entry.getString(), "The type is invalid, should
  // throw exception.");
  // }


  // Test 27
  // Whether an object compared to another from another class returns false.
  @Test
  void differentClass() {
    Entry entry1 = new Entry(Symbol.DIVIDE);
    // Entry entry2 = new Entry(Symbol.INVALID)
    assertFalse(entry1.equals(Type.STRING));
  }

  // Test 28
  // Whether two different objects compared to each other that belong to the same class of Symbol
  // are able to be differentiated from each other.
  @Test
  void sameSymbol() {
    Entry entry1 = new Entry(Symbol.DIVIDE);
    Entry entry2 = new Entry(Symbol.DIVIDE);
    Entry entry3 = new Entry(Symbol.LEFT_BRACKET);

    assertTrue(entry1.equals(entry2));
    assertFalse(entry1.equals(entry3));
  }

  // Test 29
  // Whether two different objects compared to each other that both strings are able to be
  // differentiated from each other.
  @Test
  void sameString() {
    Entry entry1 = new Entry("hi");
    Entry entry2 = new Entry("hi");
    Entry entry3 = new Entry("bye");

    assertTrue(entry1.equals(entry2));
    assertFalse(entry1.equals(entry3));
  }

  // Test 30
  // Whether two different objects compared to each other that are various types are able to be
  // differentiated from each other.
  @Test
  void sameType() {
    Entry entry1 = new Entry("hi");
    Entry entry2 = new Entry("hi");
    Entry entry3 = new Entry(6.5f);

    assertTrue(entry1.equals(entry2));
    assertFalse(entry1.equals(entry3));
  }

  // Test 31
  // Whether another data type can throw an exception if the getString() function is called upon it.
  @Test
  void getStringDefault() {
    Entry entry1 = new Entry(42);
    assertThrows(BadTypeException.class, () -> entry1.getString(),
        "entry is an integer rather than a string, should throw exception.");
  }

  // Test 32
  // Whether another data type can throw an exception if the getSymbol() function is called upon it.
  @Test
  void getSymbolDefault() {
    Entry entry1 = new Entry(42);
    assertThrows(BadTypeException.class, () -> entry1.getSymbol(),
        "entry is an integer rather than a string, should throw exception.");
  }

  // Test 33
  // Whether another data type can throw an exception if the getValue() function is called upon it.
  @Test
  void getValueDefault() {
    Entry entry1 = new Entry(42);
    assertThrows(BadTypeException.class, () -> entry1.getValue(),
        "entry is an integer rather than a string, should throw exception.");
  }
}


