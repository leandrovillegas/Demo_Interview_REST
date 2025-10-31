package its.interview.leandrov.dto.Fruit;

import com.fasterxml.jackson.annotation.JsonProperty;
import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.validation.ValidEnum;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static its.interview.leandrov.constants.ErrorConstants.INVALID_BRAND_MESSAGE;

/**
 * DTO class representing the body of a new fruit request.
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewFruitBody {

  Integer id;

  @NotBlank
  @JsonProperty("name")
  String name;

  @NotNull(message = "Price is required")
  @DecimalMin(value = "1.0", message = "Price must be greater than 0")
  @JsonProperty("price")
  Double price;

  @NotNull(message = "Quantity is required")
  @Min(value = 1, message = "Quantity must be one or more")
  @JsonProperty("quantity")
  Integer quantity;

  @JsonProperty("available")
  Boolean available;

  @ValidEnum(enumClass = BrandEnum.class, message = INVALID_BRAND_MESSAGE)
  @JsonProperty("brand")
  String brand;
}
