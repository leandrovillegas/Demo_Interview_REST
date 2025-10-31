package its.interview.leandrov.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;


@Getter
public class GenericException extends RuntimeException {
  private final String error;
  private final String message;
  private final HttpStatus httpStatus;


  /**
   * Constructor of generic exception with all the details of the error.
   *
   * @param error      The error code or identifier.
   * @param message    The error message.
   * @param httpStatus The {@link HttpStatus} associated with the error.
   */
  public GenericException(String error, String message, HttpStatus httpStatus) {
    super(message);
    this.error = error;
    this.message = message;
    this.httpStatus = httpStatus;
  }

  /**
   * Constructor of generic exception with Throwable
   *
   * @param error      The error code or identifier.
   * @param ex         The throwable message.
   * @param httpStatus The {@link HttpStatus} associated with the error.
   */
  public GenericException(String error, Throwable ex, HttpStatus httpStatus) {
    super(ex.getLocalizedMessage());
    this.error = error;
    this.message = ex.getLocalizedMessage();
    this.httpStatus = httpStatus;
  }


  @Override
  public String toString() {
    return this.getClass().getCanonicalName() + ": {" +
            "error='" + error + '\'' +
            ", message='" + message + '\'' +
            ", httpStatus=" + httpStatus +
            '}';
  }
}
