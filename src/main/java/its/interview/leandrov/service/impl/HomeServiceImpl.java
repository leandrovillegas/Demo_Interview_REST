package its.interview.leandrov.service.impl;

import its.interview.leandrov.service.HomeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * HomeServiceImpl is the implementation of HomeService interface.
 */
@Service
public class HomeServiceImpl implements HomeService {
  /**
   * Generate a welcome message for the given username.
   *
   * @return the welcome message
   */
  @Override
  public String generateWelcomeMessage() {
    return "Here are the available endpoints:";
  }

  /**
   * Get a list of available API endpoints with their descriptions.
   *
   * @return a list of maps containing endpoint information
   */
  @Override
  public List<Map<String, Object>> getAllEndpoints() {
    return List.of(
            Map.of(
                    "title", "Get a Single Fruit (if available)",
                    "method", "GET",
                    "url", "http://localhost:8080/getFruit/{id}"
            ),
            Map.of(
                    "title", "Get All Available Fruits",
                    "method", "GET",
                    "url", "http://localhost:8080/getAllFruits"
            ),
            Map.of(
                    "title", "Get Available Fruits by Brand",
                    "method", "GET",
                    "url", "http://localhost:8080/getFruitsByBrand/{brand}"
            ),
            Map.of(
                    "title", "Create a Fruit",
                    "method", "POST",
                    "url", "http://localhost:8080/addFruit",
                    "body", "{\n    \"name\": \"Test\",\n    \"price\": 12,\n    \"quantity\": 1,\n    \"available\": 1,\n    \"brand\": \"SANLUCAR\"\n}"
            ),
            Map.of(
                    "title", "Update a Fruit",
                    "method", "PUT",
                    "url", "http://localhost:8080/updateFruit/{id}",
                    "body", "{\n    \"name\": \"Test12\",\n    \"price\": 133,\n    \"quantity\": 21\n}"
            ),
            Map.of(
                    "title", "Delete a Fruit",
                    "method", "DELETE",
                    "url", "http://localhost:8080/deleteFruit/{id}"
            )
    );
  }
}
