package its.interview.leandrov.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import static its.interview.leandrov.constants.ErrorConstants.DATABASE_ERROR;

/**
 * Custom exception to indicate database connection issues.
 */
@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class DatabaseConnectionException extends GenericException {
  /**
   * Constructor for DatabaseConnectionException.
   *
   * @param ex The error to pass.
   */
  public DatabaseConnectionException(Throwable ex) {
    super(DATABASE_ERROR, ex.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
  }

  /**
   * Constructor for DatabaseConnectionException with custom message.
   *
   * @param errorCode The error code to pass.
   * @param ex        The error to pass.
   */
  public DatabaseConnectionException(String errorCode, Throwable ex) {
    super(errorCode, ex.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
