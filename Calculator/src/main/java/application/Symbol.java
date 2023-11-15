package application;

/**
 * The non-number tokens possible in an expression.
 * 
 * @author Reisha Tailor 101008748
 */
public enum Symbol {
  LEFT_BRACKET("("), RIGHT_BRACKET(")"), TIME("*"), DIVIDE("/"), PLUS("+"), MINUS("-"), INVALID(
      "Invalid");

  private String symbol;

  Symbol(String symbol) {
    this.symbol = symbol;
  }

  public String getSymbol() {
    return symbol;
  }
  
  /**
   * Returns the string that presents the non-number tokens.
   */
  public String toString() {
    switch (this) {
      case LEFT_BRACKET:
        return ("(");
      case RIGHT_BRACKET:
        return (")");
      case TIME:
        return ("*");
      case DIVIDE:
        return ("/");
      case PLUS:
        return ("+");
      case MINUS:
        return ("-");
      default:
        return ("Invalid");
    }
  }
  

}
