package application;

/**
 * The possible "types" of an Entry object.
 * 
 * @author Reisha Tailor 101008748
 */
public enum Type {
  STRING("String"),
  NUMBER("Number"),
  SYMBOL("Symbol"),
  INVALID("Invalid");

  private String type;

  private Type(String type) {
    this.type = type;
  }

  public String getType() {
    return this.type;
  }
  
  /**
   * Returns the possible "types" of an Entry object in the form of a string.
   */
  public String toString() {
    switch (this) {
      case STRING:
        return ("String");
      case NUMBER:
        return ("Number");
      case SYMBOL:
        return ("Symbol");
      default:
        return ("Invalid");
    }
  }

}
