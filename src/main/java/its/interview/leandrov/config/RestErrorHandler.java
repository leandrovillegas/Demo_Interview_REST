package its.interview.leandrov.config;

import its.interview.leandrov.exceptions.DatabaseConnectionException;
import its.interview.leandrov.exceptions.GenericException;
import its.interview.leandrov.exceptions.error.ApiError;
import its.interview.leandrov.exceptions.error.ErrorsWrapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.List;

import static its.interview.leandrov.constants.ErrorConstants.INPUT_VALIDATION_ERROR;
import static its.interview.leandrov.constants.ErrorConstants.NO_URI_FOUND_ERROR;


/**
 * Class to handle REST errors globally.
 */
@RestControllerAdvice
@Slf4j
public class RestErrorHandler {

  /**
   * Handles DatabaseConnectionException and returns a structured error response.
   *
   * @param ex the exception to handle.
   * @return ResponseEntity containing the error details.
   */
  @ExceptionHandler({GenericException.class, EntityNotFoundException.class, DatabaseConnectionException.class})
  public ResponseEntity<ErrorsWrapper> handleDatabaseConnectionException(GenericException ex) {
    return buildSingleErrorResponseEntity(ex.getHttpStatus(), ex.getError(), ex.getMessage());
  }


  /**
   * Generic darwin error handling.
   *
   * @param ex The {@link ConstraintViolationException} thrown.
   * @return Returns a standard {@link ErrorsWrapper}.
   */
  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ErrorsWrapper> handleConstraintException(ConstraintViolationException ex) {
    List<ApiError> errors = ex.getConstraintViolations().stream()
            .map(violation -> new ApiError(
                    String.valueOf(HttpStatus.BAD_REQUEST.value()),
                    INPUT_VALIDATION_ERROR,
                    violation.getPropertyPath() + ": " + violation.getMessage()
            ))
            .toList();

    return buildFullErrorResponseEntity(HttpStatus.BAD_REQUEST, errors);
  }

  /**
   * NoHandlerFoundException error handling.
   *
   * @param ex The {@link NoHandlerFoundException} thrown.
   * @return Returns a standard {@link ErrorsWrapper}.
   */
  @ExceptionHandler(NoHandlerFoundException.class)
  public ResponseEntity<ErrorsWrapper> handleNotFound(NoHandlerFoundException ex) {
    return buildSingleErrorResponseEntity(HttpStatus.NOT_FOUND, NO_URI_FOUND_ERROR,
            ex.getMessage());
  }

  /**
   * MethodArgumentNotValidException error handling.
   *
   * @param ex The {@link MethodArgumentTypeMismatchException} thrown.
   * @return Returns a standard {@link ErrorsWrapper}.
   */
  @ExceptionHandler({MethodArgumentNotValidException.class})
  public ResponseEntity<ErrorsWrapper> handleMethodArgumentException(MethodArgumentNotValidException ex) {
    List<ApiError> errors = ex.getBindingResult().getFieldErrors().stream()
            .map(fieldError -> new ApiError(
                    String.valueOf(HttpStatus.BAD_REQUEST.value()),
                    INPUT_VALIDATION_ERROR,
                    fieldError.getField() + ": " + fieldError.getDefaultMessage()
            ))
            .toList();

    return buildFullErrorResponseEntity(HttpStatus.BAD_REQUEST, errors);
  }

  /**
   * Method argument type mismatch error handling.
   *
   * @param ex The {@link MethodArgumentTypeMismatchException} thrown.
   * @return Returns a standard {@link ErrorsWrapper}.
   */
  @ExceptionHandler({MethodArgumentTypeMismatchException.class})
  public ResponseEntity<ErrorsWrapper> handleMethodArgumentException(MethodArgumentTypeMismatchException ex) {
    return buildSingleErrorResponseEntity(HttpStatus.BAD_REQUEST, INPUT_VALIDATION_ERROR,
            ex.getParameter().getParameterName() + ": " + ex.getMessage());
  }

  /**
   * Generic darwin error handling.
   *
   * @param ex The {@link IllegalArgumentException} thrown.
   * @return Returns a standard {@link ErrorsWrapper}.
   */
  @ExceptionHandler({IllegalArgumentException.class})
  public ResponseEntity<ErrorsWrapper> handleMethodArgumentException(IllegalArgumentException ex) {
    return buildSingleErrorResponseEntity(HttpStatus.BAD_REQUEST, INPUT_VALIDATION_ERROR, ex.getMessage());
  }


  /**
   * Common method to create exceptions from ApiError.
   *
   * @param statusCode The http status to return in the error.
   * @param detail     The error detail to show.
   */
  private static ApiError buildApiError(int statusCode, String description, String detail) {
    return new ApiError(String.valueOf(statusCode), description,
            detail != null ? detail.trim() : null);
  }

  /**
   * Common method to create single error exceptions from ApiError.
   *
   * @param status      The http status to return in the error.
   * @param description A short error description.
   * @param detail      The error detail to show.
   */
  private ResponseEntity<ErrorsWrapper> buildSingleErrorResponseEntity(HttpStatus status, String description,
                                                                       String detail) {
    return buildFullErrorResponseEntity(status, List.of(buildApiError(status.value(), description, detail)));
  }

  /**
   * Common method to create exceptions from ApiError with a given id.
   *
   * @param status The http status to return in the error.
   * @param errors The list of errors to show.
   */
  private ResponseEntity<ErrorsWrapper> buildFullErrorResponseEntity(HttpStatus status, List<ApiError> errors) {
    log.error("[ERROR RESPONSE] - The following errors happened with a '{} {}' status: {}", status.value(),
            status.getReasonPhrase(), errors);
    return ResponseEntity.status(status).body(new ErrorsWrapper(errors));
  }
}
