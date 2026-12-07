package use_case.session;

/** extra exception for the type Session storage exception. */
public class SessionStorageException extends RuntimeException {
  /**
   * Instantiates a new Session storage exception.
   *
   * @param message the message
   * @param cause the cause
   */
  public SessionStorageException(String message, Throwable cause) {
    super(message, cause);
  }
}
