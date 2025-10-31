package its.interview.leandrov.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Class to hold error-related constants.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ErrorConstants {

  /**
   * Error code indicating that a fruit was not found.
   */
  public static final String FRUIT_NOT_FOUND = "Fruit not found";

  /**
   * Error code indicating a database connection error.
   */
  public static final String DATABASE_ERROR = "Database connection error";

  /**
   * Error code indicating invalid input.
   */
  public static final String INPUT_VALIDATION_ERROR = "Input validation error";

  /**
   * Error code indicating that no fruits are available.
   */
  public static final String NO_URI_FOUND_ERROR = "No URI was found for the given path, try with /welcome";


  //Error messages

  public static final String FRUIT_NOT_FOUND_MESSAGE = "No %s was found with id '%s'";

  public static final String ALL_FRUIT_NOT_FOUND_MESSAGE = "No fruit was found";

  public static final String FRUIT_NOT_AVAILABLE_MESSAGE = "The fruit with id '%s' is not available";

  public static final String INVALID_BRAND_MESSAGE = "Brand must be one of the following values: " +
          "ANECOOP, SANLUCAR, UNICA, GARCIA_ARANDA, FRUITS";

}
