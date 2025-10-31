package its.interview.leandrov.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import static its.interview.leandrov.constants.ErrorConstants.INPUT_VALIDATION_ERROR;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class InputValidationException extends GenericException {
  private static final String DEFAULT_MESSAGE = "The parameter '%s' had an error: '%s'";

  /**
   * Constructor for EntityNotFoundException with a message.
   *
   * @param parameterName The parameter name that is failing.
   * @param ex            The exception to throw.
   */
  public InputValidationException(String parameterName, Throwable ex) {
    super(INPUT_VALIDATION_ERROR, String.format(DEFAULT_MESSAGE, parameterName, ex.getLocalizedMessage()),
            HttpStatus.BAD_REQUEST);
  }

  /**
   * Constructor for EntityNotFoundException with a message.
   *
   * @param message The parameter name that is failing.
   */
  public InputValidationException(String message) {
    super(INPUT_VALIDATION_ERROR, message, HttpStatus.BAD_REQUEST);
  }
}

