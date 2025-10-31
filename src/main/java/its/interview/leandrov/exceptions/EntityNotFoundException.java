package its.interview.leandrov.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import static its.interview.leandrov.constants.ErrorConstants.FRUIT_NOT_FOUND;

/**
 * Custom exception to be thrown when an entity is not found in the system.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class EntityNotFoundException extends GenericException {
  private static final String DEFAULT_MESSAGE = "No result were found for the given criteria.";

  /**
   * Constructor for EntityNotFoundException with default message.
   */
  public EntityNotFoundException() {
    super(FRUIT_NOT_FOUND, DEFAULT_MESSAGE, HttpStatus.NOT_FOUND);
  }

  public EntityNotFoundException(String message) {
    super(FRUIT_NOT_FOUND, message, HttpStatus.NOT_FOUND);
  }
}
