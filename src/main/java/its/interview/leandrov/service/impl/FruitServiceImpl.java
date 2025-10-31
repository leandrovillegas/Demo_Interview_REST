package its.interview.leandrov.service.impl;

import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.dto.DataListResponseDTO;
import its.interview.leandrov.dto.DataResponseDTO;
import its.interview.leandrov.dto.Fruit.NewFruitBody;
import its.interview.leandrov.dto.Fruit.UpdateFruitBody;
import its.interview.leandrov.exceptions.DatabaseConnectionException;
import its.interview.leandrov.exceptions.EntityNotFoundException;
import its.interview.leandrov.mapper.FruitMapper;
import its.interview.leandrov.model.Fruit;
import its.interview.leandrov.repository.FruitRepository;
import its.interview.leandrov.repository.projection.ProjectionLastId;
import its.interview.leandrov.service.FruitService;
import its.interview.leandrov.util.HateoasUtils;
import its.interview.leandrov.web.rest.FruitController;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.QueryTimeoutException;
import org.hibernate.exception.DataException;
import org.hibernate.exception.JDBCConnectionException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.orm.jpa.JpaSystemException;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static its.interview.leandrov.constants.ErrorConstants.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * Service implementation for managing fruits.
 */
@Service
@AllArgsConstructor
@Slf4j
public class FruitServiceImpl implements FruitService {
  private final FruitRepository repository;
  private final FruitMapper mapper;

  /**
   * Finds a fruit by its ID.
   * @param id the ID of the fruit to find
   * @return the found fruit
   */
  @Override
  public DataResponseDTO findFruitById(Integer id) {
    Optional<Fruit> dataFound;
    try {
      dataFound = repository.findById(id);
    } catch (JpaSystemException | QueryTimeoutException | JDBCConnectionException | DataException ex) {
      throw new DatabaseConnectionException(ex);
    }

    if (dataFound.isEmpty()) {
      throw new EntityNotFoundException(String.format(FRUIT_NOT_FOUND_MESSAGE, "fruit", id));
    } else if (!dataFound.get().getAvailable()) {
      throw new EntityNotFoundException(String.format(FRUIT_NOT_AVAILABLE_MESSAGE, "fruit", id));

    }
    var response = mapper.mapToDTO(dataFound.get());
    response.add(linkTo(methodOn(FruitController.class).getFruit(id)).withSelfRel());
    return response;
  }

  /**
   * Finds a fruit by its name with pagination support.
   *
   * @param brand     the brand of the fruit to find
   * @param pageable the pagination information
   * @return a list of fruits matching the name
   */
  @Override
  public DataListResponseDTO findFruitByBrand(String brand, Pageable pageable) {
    Page<Fruit> dataFound;
    try{
        dataFound = repository.findFruitByBrand(BrandEnum.valueOf(brand.toUpperCase()).name(), pageable);
        } catch (JpaSystemException | QueryTimeoutException | JDBCConnectionException | DataException ex) {
        throw new DatabaseConnectionException(ex);
        }
    if (dataFound.isEmpty()) {
        throw new EntityNotFoundException(String.format(FRUIT_NOT_FOUND_MESSAGE, "brand", brand));
        } else {
        PagedModel.PageMetadata metadata = new PagedModel.PageMetadata(
                dataFound.getSize(),
                dataFound.getNumber(),
                dataFound.getTotalElements(),
                dataFound.getTotalPages()
        );

        DataListResponseDTO response = DataListResponseDTO.builder()
                .data(dataFound.getContent()
                        .stream()
                        .map(mapper::mapToDTO)
                        .peek(dto -> dto.add(
                                linkTo(methodOn(FruitController.class).getFruit(dto.getId())).withSelfRel()))
                        .toList())
                .page(metadata)
                .build();

        response.add(HateoasUtils.buildPaginationLinks(
                linkTo(methodOn(FruitController.class).getFruitsByBrand(brand, null)).toString(), dataFound));

        return response;
    }
  }

  /**
   * Creates a new fruit in the database.
   *
   * @param newFruitBody the body containing the details of the new fruit to be created.
   */
  @Override
  @Transactional
  public DataResponseDTO createFruit(NewFruitBody newFruitBody) {
    Integer newId = generateId();
    newFruitBody.setId(newId);
    Fruit savedFruit = mapper.mapToEntity(newFruitBody);
    try {
      repository.save(savedFruit);
    } catch (JpaSystemException | QueryTimeoutException | JDBCConnectionException | DataException ex) {
      throw new DatabaseConnectionException(ex);
    }
    var response = mapper.mapToDTO(savedFruit);
    response.add(linkTo(methodOn(FruitController.class).getFruit(savedFruit.getId())).withSelfRel());
    return response;
  }

  /**
   * Finds all fruits in the database.
   *
   * @return a list of all fruits
   */
  @Override
  public DataListResponseDTO findAllFruits(Pageable pageable) {
    Page<Fruit> fruitPage;

    try {
      fruitPage = repository.findAll(pageable);
    } catch (JpaSystemException | QueryTimeoutException | JDBCConnectionException | DataException ex) {
      throw new DatabaseConnectionException(ex);
    }

    if(fruitPage.isEmpty()){
        throw new EntityNotFoundException(ALL_FRUIT_NOT_FOUND_MESSAGE);
    }

    PagedModel.PageMetadata metadata = new PagedModel.PageMetadata(
            fruitPage.getSize(),
            fruitPage.getNumber(),
            fruitPage.getTotalElements(),
            fruitPage.getTotalPages()
    );

    DataListResponseDTO response = DataListResponseDTO.builder()
            .data(fruitPage.getContent()
                    .stream()
                    .map(mapper::mapToDTO)
                    .peek(dto -> dto.add(
                            linkTo(methodOn(FruitController.class).getFruit(dto.getId())).withSelfRel()))
                    .toList())
            .page(metadata)
            .build();

    response.add(HateoasUtils.buildPaginationLinks(
            linkTo(methodOn(FruitController.class).getAllFruits(null)).toString(), fruitPage));

    return response;
  }

  /**
   * Updates a fruit by its ID.
   *
   * @param input the ID of the fruit to update
   * @return the updated fruit
   */
  @Override
  public DataResponseDTO updateFruit(Integer id, UpdateFruitBody input) {
    Optional<Fruit> dataFound;
    try {
      dataFound = repository.findById(id);
      if (dataFound.isPresent()) {
        input.setId(id);
        mapper.mapToEntity(input, dataFound.get());
        repository.save(dataFound.get());
      } else {
        throw new EntityNotFoundException(String.format(FRUIT_NOT_FOUND_MESSAGE, "fruit", id));
      }
    } catch (JpaSystemException | QueryTimeoutException | JDBCConnectionException | DataException ex) {
      throw new DatabaseConnectionException(ex);
    }
    var response = mapper.mapToDTO(dataFound.get());
    response.add(linkTo(methodOn(FruitController.class).getFruit(id)).withSelfRel());
    return response;
  }

  /**
   * Deletes a fruit by its ID.
   *
   * @param id the ID of the fruit to delete
   */
  @Override
  public void deleteFruit(Integer id) {
    try {
      if (repository.existsById(id)) {
        repository.deleteById(id);
      } else {
        throw new EntityNotFoundException(String.format(FRUIT_NOT_FOUND_MESSAGE, "fruit", id));
      }
    } catch (JpaSystemException | QueryTimeoutException | JDBCConnectionException | DataException ex) {
      throw new DatabaseConnectionException(ex);
    }
  }

  /**
   * Generates a new unique ID for a fruit by incrementing the current maximum ID in the database.
   * This is a solution for the fact that H2 does not support auto-increment in this scenario and i wanted to keep the
   * h2 in memory database not in a file.
   *
   * @return the newly generated unique ID
   */
  private Integer generateId() {
    Optional<ProjectionLastId> maxId;
    try {
      maxId = repository.findTopIdByOrderByIdDesc();
    } catch (JpaSystemException | QueryTimeoutException | JDBCConnectionException | DataException ex) {
      throw new DatabaseConnectionException(ex);
    }
    return maxId.map(projectionLastId -> projectionLastId.getId() + 1).orElse(1);
  }
}
