package application;

import java.util.Objects;

/**
 * The container class for either a Float, a String or a Symbol.
 * 
 * @author Reisha Tailor 101008748
 */
public class Entry {

  float number = 0.0f;
  Symbol other = Symbol.INVALID;
  String str = "";
  Type type = Type.INVALID;

  // /**
  // * The constructor for the possible values stored in an Entry.
  // *
  // * @param number The float that represents the numbers on the stack.
  // * @param other Represents the non-number tokens possible in an expression.
  // * @param str Represents possible variables to be used on the calculator.
  // * @param type Represents the possible "types" of an entry object.
  // */
  //// public Entry(float number, Symbol other, String str, Type type) {
  // super();
  // this.number = number;
  // this.other = other;
  // this.str = str;
  // this.type = type;
  // }

  // Constructor for calling Entry with a float value.
  public Entry(float value) {
    this.number = value;
    this.type = Type.NUMBER;
  }

  // Constructor for calling Entry with a symbol value.
  public Entry(Symbol which) {
    this.other = which;
    this.type = Type.SYMBOL;
  }

  // Constructor for calling Entry with a string value.
  public Entry(String string) {
    this.str = string;
    this.type = Type.STRING;
  }
  
  public Entry(int integer) {
    this.type = Type.INVALID;
    
  }



  /**
   * Gets the type of the Entry object.
   * 
   * @return The type of the Entry object.
   */
  public Type getType() {

    // if ((this.str.equals("(") || (this.str.equals(")")) || (this.str.equals("*"))
    // || (this.str.equals("/")) || this.str.equals("+")) || this.str.equals("-")) {
    // return Type.SYMBOL;
    // }
    // if (this.str.equals("Invalid")) {
    // return Type.INVALID;
    // }
    return this.type;

  }

  /**
   * Retrieves the string stored in the Entry object.
   * 
   * @return The string stored in the Entry object.
   * @throws BadTypeException Called when the type of the object is not a string.
   */
  public String getString() throws BadTypeException {
    Type stringType = getType();

    switch (stringType) {
      case STRING:
        return this.str;
      case NUMBER:
        throw new BadTypeException("A number, not a string!");
      case SYMBOL:
        throw new BadTypeException("A symbol, not a string!");
      default:
        throw new BadTypeException("Invalid type in Entry.");
    }
  }

  /**
   * Retrieves the symbol stored in the Entry object.
   * 
   * @return The symbol stored in the Entry object.
   * @throws BadTypeException Called when the type of the object is not a symbol.
   */
  public Symbol getSymbol() throws BadTypeException {
    Type symbolType = getType();

    switch (symbolType) {
      case SYMBOL:
        return this.other;
      case NUMBER:
        throw new BadTypeException("A number, not a symbol!");
      case STRING:
        throw new BadTypeException("A string, not a symbol!");
      default:
        throw new BadTypeException("Invalid type in Entry.");

    }
  }

  /**
   * Retrieves the number stored in the Entry object.
   * 
   * @return The number stored in the Entry object.
   * @throws BadTypeException Called when the type of object is not a number.
   */
  public float getValue() throws BadTypeException {
    Type valueType = getType();

    switch (valueType) {
      case NUMBER:
        return this.number;
      case SYMBOL:
        throw new BadTypeException("A symbol, not a number!");
      case STRING:
        throw new BadTypeException("A string, not a number!");
      default:
        throw new BadTypeException("Invalid type in Entry.");
    }

  }

  @Override
  public int hashCode() {
    return Objects.hash(number, other, str, type);
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null) {
      return false;
    }
    if (getClass() != obj.getClass()) {
      return false;
    }
    Entry other = (Entry) obj;
    return Float.floatToIntBits(number) == Float.floatToIntBits(other.number)
        && this.other == other.other
        && Objects.equals(str, other.str)
        && type == other.type;
  }

}
