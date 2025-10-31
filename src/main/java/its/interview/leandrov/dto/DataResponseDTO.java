package its.interview.leandrov.dto;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;

/**
 * DTO for a single data response.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class DataResponseDTO extends RepresentationModel<DataResponseDTO> {
  Integer id;
  String name;
  Double price;
  Integer quantity;
  Boolean available;
  String brand;
}
