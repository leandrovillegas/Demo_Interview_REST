package its.interview.leandrov.util;

import lombok.experimental.UtilityClass;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.Link;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to build HATEOAS pagination links for paged responses.
 */
@UtilityClass
public final class HateoasUtils {

  /**
   * Builds HATEOAS pagination links (self, next, prev) for a given Page object.
   *
   * @param baseUrl the base URL to which pagination parameters will be appended
   * @param page    the Page object containing pagination information
   * @return a list of {@link Link} containing pagination relations
   */
  public static List<Link> buildPaginationLinks(String baseUrl, Page<?> page) {
    List<Link> links = new ArrayList<>();

    String selfUrl = UriComponentsBuilder.fromHttpUrl(baseUrl)
            .queryParam("page", page.getNumber())
            .queryParam("size", page.getSize())
            .toUriString();
    links.add(Link.of(selfUrl, "self"));

    if (page.hasNext()) {
      Pageable next = page.nextPageable();
      String nextUrl = UriComponentsBuilder.fromHttpUrl(baseUrl)
              .queryParam("page", next.getPageNumber())
              .queryParam("size", next.getPageSize())
              .toUriString();
      links.add(Link.of(nextUrl, "next"));
    }

    if (page.hasPrevious()) {
      Pageable prev = page.previousPageable();
      String prevUrl = UriComponentsBuilder.fromHttpUrl(baseUrl)
              .queryParam("page", prev.getPageNumber())
              .queryParam("size", prev.getPageSize())
              .toUriString();
      links.add(Link.of(prevUrl, "prev"));
    }

    return links;
  }
}
