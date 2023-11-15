package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.Symbol;

/**
 * Tests the Symbol enum.
 * 
 * @author Reisha Tailor 101008748
 */
class TestSymbol {

  // Test 1
  // Whether each Symbol's representation is equal to its toString() value.
  @Test
  void testToString() {
    assertEquals("(", Symbol.LEFT_BRACKET.toString());
    assertEquals(")", Symbol.RIGHT_BRACKET.toString());
    assertEquals("*", Symbol.TIME.toString());
    assertEquals("/", Symbol.DIVIDE.toString());
    assertEquals("+", Symbol.PLUS.toString());
    assertEquals("-", Symbol.MINUS.toString());
    assertEquals("Invalid", Symbol.INVALID.toString());
  }

  // Test 2
  // Whether a Symbol that is not part of the Symbol enum can have a toString() representation.
  @Test
  void unapplicableSymbolToStringToken() {
    assertNotEquals(".", Symbol.MINUS.toString());
  }

  // Test 3
  // Whether a LEFT_BRACKET gives the expected value of a LEFT_BRACKET.
  @Test
  void getLeftBracket() {
    Symbol symbol = Symbol.LEFT_BRACKET;
    String expectedSymbol = "(";
    assertEquals(symbol.toString(), expectedSymbol);
  }

  // Test 4
  // Whether a RIGHT_BRACKET gives the expected value of a RIGHT_BRACKET.
  @Test
  void getRightBracket() {
    Symbol symbol = Symbol.RIGHT_BRACKET;
    String expectedSymbol = ")";
    assertEquals(symbol.toString(), expectedSymbol);
  }

  // Test 5
  // Whether a TIME gives the expected value of a TIME.
  @Test
  void getTime() {
    Symbol symbol = Symbol.TIME;
    String expectedSymbol = "*";
    assertEquals(symbol.toString(), expectedSymbol);
  }

  // Test 6
  // Whether a DIVIDE gives the expected value of a DIVIDE.
  @Test
  void getDivide() {
    Symbol symbol = Symbol.DIVIDE;
    String expectedSymbol = "/";
    assertEquals(symbol.toString(), expectedSymbol);
  }

  // Test 7
  // Whether a PLUS gives the expected value of a PLUS.
  @Test
  void getPlus() {
    Symbol symbol = Symbol.PLUS;
    String expectedSymbol = "+";
    assertEquals(symbol.toString(), expectedSymbol);
  }

  // Test 8
  // Whether a MINUS gives the expected value of a MINUS.
  @Test
  void getMinus() {
    Symbol symbol = Symbol.MINUS;
    String expectedSymbol = "-";
    assertEquals(symbol.toString(), expectedSymbol);
  }

  // Test 9
  // Whether a MINUS returns a MINUS and checking it against itself.
  @Test
  void fetchingSymbol() {
    Symbol symbol = Symbol.MINUS;
    String gotSymbol = symbol.getSymbol();
    assertEquals(symbol.toString(), gotSymbol);

  }
}
