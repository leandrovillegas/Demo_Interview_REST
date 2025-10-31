package its.interview.leandrov.web.rest;

import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.dto.DataListResponseDTO;
import its.interview.leandrov.dto.DataResponseDTO;
import its.interview.leandrov.dto.Fruit.NewFruitBody;
import its.interview.leandrov.dto.Fruit.UpdateFruitBody;
import its.interview.leandrov.service.FruitService;
import its.interview.leandrov.web.api.FruitApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
public class FruitController implements FruitApi {
  private final FruitService fruitService;

  /**
   * Retrieves an entity by its ID.
   * @param id the ID of the entity to retrieve
   * @return a ResponseEntity containing the DataResponseDTO
   */
  @Override
  public ResponseEntity<DataResponseDTO> getFruit(Integer id) {
    log.info("[CONTROLLER] - Retrieving entity with id: {}", id);
    DataResponseDTO responseDTO = fruitService.findFruitById(id);
    log.info("[CONTROLLER RESULT] - The id of that fruit was found: {}", responseDTO);
    return ResponseEntity.ok(responseDTO);
  }

  /**
   * Retrieves a fruit by its brand with pagination support.
   * @param brand the name of the brand to retrieve
   * @param pageable the pagination information
   * @return a ResponseEntity containing the DataResponseDTO
   */
  @Override
  public ResponseEntity<DataListResponseDTO> getFruitsByBrand(String brand, Pageable pageable) {
    log.info("[CONTROLLER] - Retrieving fruits with name: {}", brand);
    DataListResponseDTO responseDTO = fruitService.findFruitByBrand(brand, pageable);
    log.info("[CONTROLLER RESULT] - The fruits with that name were found: {}", responseDTO);
    return ResponseEntity.ok(responseDTO);
  }

  /**
   * Retrieves all fruits.
   * @param pageable the pagination information
   * @return a ResponseEntity containing a list of all fruits.
   */
  @Override
  public ResponseEntity<DataListResponseDTO> getAllFruits(Pageable pageable) {
    log.info("[CONTROLLER] - Retrieving all fruits.");
    return ResponseEntity.ok(fruitService.findAllFruits(pageable));
  }

  /**
   * Creates a new fruit.
   * @param newFruitBody the body containing the details of the new fruit to be created.
   * @return a ResponseEntity containing the created fruit.
   */
  @Override
  public ResponseEntity<DataResponseDTO> createFruit(NewFruitBody newFruitBody) {
    log.info("[CONTROLLER] - Creating a new fruit with details: {}", newFruitBody);
    DataResponseDTO responseDTO = fruitService.createFruit(newFruitBody);
    log.info("[CONTROLLER RESULT] - New fruit created successfully.");
    return ResponseEntity.ok(responseDTO);
  }

  /**
   * Updates an existing fruit.
   * @param id the ID of the fruit to be updated
   * @param updateFruitBody the body containing the details of the fruit to be updated
   * @return a ResponseEntity containing the updated fruit.
   */
  @Override
  public ResponseEntity<DataResponseDTO> updateFruit(Integer id, UpdateFruitBody updateFruitBody) {
    log.info("[CONTROLLER] - Update a fruit with details: {}", updateFruitBody);
    DataResponseDTO responseDTO = fruitService.updateFruit(id, updateFruitBody);
    log.info("[CONTROLLER RESULT] - New fruit created successfully.");
    return ResponseEntity.ok(responseDTO);
  }

  /**
   * Deletes a fruit by its ID.
   *
   * @param id the ID of the fruit to delete
   */
  @Override
  public ResponseEntity<Void> deleteFruit(Integer id) {
    log.info("[CONTROLLER] - Deleting fruit with id: {}", id);
    fruitService.deleteFruit(id);
    log.info("[CONTROLLER RESULT] - Fruit deleted successfully.");
    return ResponseEntity.noContent().build();
  }
}
