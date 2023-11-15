package application;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.Type;

/**
 * Tests the Type enum.
 * 
 * @author Reisha Tailor 101008748
 */
class TestType {

  // Test 1
  // Whether each Type's representation is equal to its toString() value.
  @Test
  void testToString() {
    assertEquals("String", Type.STRING.toString());
    assertEquals("Number", Type.NUMBER.toString());
    assertEquals("Symbol", Type.SYMBOL.toString());
    assertEquals("Invalid", Type.INVALID.toString());
  }

  // Test 2
  // Whether a SYMBOL returns a SYMBOL and checking it against itself.
  @Test
  void fetchingType() {
    Type type = Type.SYMBOL;
    String gotType = type.getType();
    assertEquals(type.toString(), gotType);
  }
  
  // Test 3
  // Whether a Type that is not part of the Type enum can have a toString() representation.
  @Test
  void unapplicableTypeToStringToken() {
    assertEquals("Invalid", Type.INVALID.toString());
  }
}
