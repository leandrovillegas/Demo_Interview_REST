package its.interview.leandrov.dto;

import lombok.*;
import org.springframework.hateoas.PagedModel;
import org.springframework.hateoas.RepresentationModel;

import java.util.List;

/**
 * DTO for a paginated list of data responses.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class DataListResponseDTO extends RepresentationModel<DataListResponseDTO> {
  List<DataResponseDTO> data;

  private PagedModel.PageMetadata page;
}
