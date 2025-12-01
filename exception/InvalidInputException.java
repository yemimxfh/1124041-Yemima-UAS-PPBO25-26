package exception;

public class InvalidInputException extends Exception {
  public InvalidInputException(String inputValue) {
    super("Invalid input: " + inputValue);
  }
}