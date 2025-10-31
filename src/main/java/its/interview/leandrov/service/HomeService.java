package its.interview.leandrov.service;

import java.util.List;
import java.util.Map;

/**
 * Service interface for home-related operations.
 */
public interface HomeService {
  /**
   * Generates a welcome message for the given username.
   *
   * @return the welcome message
   */
  String generateWelcomeMessage();

  /**
   * Retrieves a list of all available API endpoints with their descriptions.
   *
   * @return a list of maps containing endpoint information
   */
  List<Map<String, Object>> getAllEndpoints();
}
