package its.interview.leandrov.web.api;

import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.dto.DataListResponseDTO;
import its.interview.leandrov.dto.DataResponseDTO;
import its.interview.leandrov.dto.Fruit.NewFruitBody;
import its.interview.leandrov.dto.Fruit.UpdateFruitBody;
import its.interview.leandrov.validation.ValidEnum;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static its.interview.leandrov.constants.ErrorConstants.INVALID_BRAND_MESSAGE;

/**
 * API interface for interview-related operations.
 */
@Validated
@RequestMapping(path = {"/", "/api/fruit"})
public interface FruitApi {
  /**
   * Retrieves an entity by its ID.
   *
   * @param id the ID of the entity to retrieve
   * @return a ResponseEntity containing the DataResponseDTO
   */
  @GetMapping(value = "/getFruit/{id}")
  ResponseEntity<DataResponseDTO> getFruit(@PathVariable("id") Integer id);

  /**
   * Retrieves a fruit by its brand with pagination support.
   * @param brand the name of the brand to retrieve
   * @param pageable the pagination information
   * @return a ResponseEntity containing the DataResponseDTO
   */
  @GetMapping(value = "/getFruitsByBrand/{brand}")
  ResponseEntity<DataListResponseDTO> getFruitsByBrand(
          @PathVariable("brand")
          @ValidEnum(enumClass = BrandEnum.class, message = INVALID_BRAND_MESSAGE)
          String brand,
          Pageable pageable);

  /**
   * Retrieves all entities.
   * @param pageable the pagination information
   * @return a ResponseEntity containing the DataResponseDTO
   */
  @GetMapping(value = "/getAllFruits")
  ResponseEntity<DataListResponseDTO> getAllFruits(@PageableDefault(sort = {"id"}) Pageable pageable);


  /**
   * Creates a Fruit.
   *
   * @param newFruitBody the body containing the details of the fruit to be created
   * @return a ResponseEntity containing the created fruit
   */
  @PostMapping(value = "/addFruit")
  ResponseEntity<DataResponseDTO> createFruit(@RequestBody @Valid NewFruitBody newFruitBody);

  /**
   * Update a Fruit.
   *
   * @param id              the ID of the fruit to update
   * @param updateFruitBody the body containing the details of the fruit to be updated
   * @return a ResponseEntity containing the updated fruit
   */
  @PutMapping(value = "/updateFruit/{id}")
  ResponseEntity<DataResponseDTO> updateFruit(@Valid @PathVariable("id") Integer id,
                                              @Valid @RequestBody UpdateFruitBody updateFruitBody);

  /**
   * Deletes a Fruit by its ID.
   *
   * @param id the ID of the fruit to delete
   * @return a ResponseEntity with no content
   */
  @DeleteMapping(value = "/deleteFruit/{id}")
  ResponseEntity<Void> deleteFruit(@PathVariable("id") Integer id);

}
