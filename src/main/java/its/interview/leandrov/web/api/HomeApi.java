package its.interview.leandrov.web.api;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RequestMapping(path = {"/", "/api"})
public interface HomeApi {
  /**
   * Get a welcome message and the details of endpoints to use for the user .
   *
   * @param model the model to add attributes to
   */
  @GetMapping("/welcome")
  String getWelcomeMessageForUser(Model model);
}
