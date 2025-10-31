package its.interview.leandrov.exceptions.error;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

/**
 * ErrorsWrapper class to encapsulate a list of ApiError objects.
 */
@Getter
@ToString
@AllArgsConstructor
public class ErrorsWrapper {
  private List<ApiError> errors;
}
