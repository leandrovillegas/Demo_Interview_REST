package its.interview.leandrov.web.rest;


import its.interview.leandrov.service.HomeService;
import its.interview.leandrov.web.api.HomeApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

/**
 * Controller for handling home-related requests.
 */
@Controller
@RequiredArgsConstructor
public class HomeController implements HomeApi {
  private final HomeService homeService;

  /**
   * Get a welcome message and the details of endpoints to use for the user .
   *
   * @param model the model to add attributes to
   * @return the name of the view to render
   */
  @Override
  public String getWelcomeMessageForUser(Model model) {
    model.addAttribute("welcomeMessage", homeService.generateWelcomeMessage());
    model.addAttribute("endpoints", homeService.getAllEndpoints());
    return "home";
  }
}