package its.interview.leandrov.service;

import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.dto.DataListResponseDTO;
import its.interview.leandrov.dto.DataResponseDTO;
import its.interview.leandrov.dto.Fruit.NewFruitBody;
import its.interview.leandrov.dto.Fruit.UpdateFruitBody;
import org.springframework.data.domain.Pageable;

/**
 * Service interface for managing fruits.
 */
public interface FruitService {
  /**
   * Finds a fruit by its ID.
   *
   * @param id the ID of the fruit to find
   * @return the found fruit
   */
  DataResponseDTO findFruitById(Integer id);

  /**
   * Finds a fruit by its name with pagination support.
   * @param brand the brand of the fruit to find
   * @param pageable the pagination information
   * @return a list of fruits matching the name
   */
  DataListResponseDTO findFruitByBrand(String brand, Pageable pageable);

  /**
   * Creates a new fruit.
   *
   * @param newFruitBody
   */
  DataResponseDTO createFruit(NewFruitBody newFruitBody);

  /**
   * Finds all fruits.
   *
   * @return a list of all fruits
   */
  DataListResponseDTO findAllFruits(Pageable pageable);

  /**
   * Updates a fruit by its ID.
   *
   * @param id the ID of the fruit to update
   * @return the updated fruit
   */
  DataResponseDTO updateFruit(Integer id, UpdateFruitBody input);

  /**
   * Deletes a fruit by its ID.
   *
   * @param id the ID of the fruit to delete
   */
  void deleteFruit(Integer id);
}
