package its.interview.leandrov.repository;

import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.model.Fruit;
import its.interview.leandrov.repository.projection.ProjectionLastId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Fruit entities.
 */
@Repository
public interface FruitRepository extends JpaRepository<Fruit, Integer> {
  /**
   * Find a fruit by its ID.
   *
   * @param id the ID of the fruit
   * @return an Optional containing the found fruit, or empty if not found
   */
  Optional<Fruit> findById(Integer id);

  /**
   * Find fruits by brand that are available, with pagination support.
   * @param brand  the brand of the fruit
   * @param pageable the pagination information
   * @return a page of fruits matching the brand and availability criteria
   */
  @Query("SELECT f FROM Fruit f WHERE f.brand = UPPER(:brand) AND f.available = true")
  Page<Fruit> findFruitByBrand(String brand, Pageable pageable);

  /**
   * Find the fruit with the highest ID.
   *
   * @return an Optional containing the ProjectionLastId with the highest ID, or empty if no fruits exist
   */
  Optional<ProjectionLastId> findTopIdByOrderByIdDesc();

  @Query("SELECT f FROM Fruit f WHERE f.available = true")
  Page<Fruit> findAll(Pageable pageable);
}
