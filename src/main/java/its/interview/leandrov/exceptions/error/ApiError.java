package its.interview.leandrov.exceptions.error;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

/**
 * ApiError class to represent error details in API responses.
 */
@Getter
@ToString
@AllArgsConstructor
public class ApiError {
  private String code;
  private String description;
  private String message;
}
