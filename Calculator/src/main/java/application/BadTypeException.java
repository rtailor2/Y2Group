package application;

/**
 * For situations where Entry has an action being performed to it but the Type of the object is not
 * valid.
 * 
 * @author Reisha Tailor 101008748
 */
public class BadTypeException extends Exception {

  public BadTypeException(String message) {
    super(message);
  }

}
