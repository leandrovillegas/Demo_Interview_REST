package its.interview.leandrov.service;

import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.dto.DataListResponseDTO;
import its.interview.leandrov.dto.DataResponseDTO;
import its.interview.leandrov.dto.Fruit.NewFruitBody;
import its.interview.leandrov.dto.Fruit.UpdateFruitBody;
import its.interview.leandrov.exceptions.DatabaseConnectionException;
import its.interview.leandrov.exceptions.EntityNotFoundException;
import its.interview.leandrov.mapper.FruitMapperImpl;
import its.interview.leandrov.model.Fruit;
import its.interview.leandrov.projections.ProjectionLastIdImpl;
import its.interview.leandrov.repository.FruitRepository;
import its.interview.leandrov.service.impl.FruitServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.exception.JDBCConnectionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for the {@link FruitService} class.
 */
@Slf4j
@ExtendWith(MockitoExtension.class)
public class FruitServiceTest {
  private final static Integer SAMPLE_ID = 1;
  private final static String SAMPLE_NAME = "TEST_NAME";
  private final static Double SAMPLE_PRICE = 10D;
  private final static Integer SAMPLE_QUANTITY = 1;
  private final static Boolean SAMPLE_AVAILABLE = Boolean.TRUE;
  @Mock
  private FruitRepository repository;
  @Spy
  private FruitMapperImpl mapper;
  @InjectMocks
  private FruitServiceImpl service;

  // Sample DTOs for testing
  private DataResponseDTO dataResponseDTO;
  private DataListResponseDTO dataListResponseDTO;

  /**
   * Sets up the test environment before each test case.
   */
  @BeforeEach
  void setUp() {

    dataResponseDTO = DataResponseDTO.builder()
            .id(1)
            .name("TEST_NAME")
            .price(10D)
            .available(Boolean.TRUE)
            .brand(BrandEnum.UNICA.name())
            .quantity(1)
            .build();
    dataListResponseDTO = DataListResponseDTO.builder().data(List.of(dataResponseDTO)).build();
  }

  /**
   * Test for the {@link FruitService#findFruitById(Integer)} method.
   */
  @Test
  void testFindFruitById() {
    Fruit fruit = new Fruit(SAMPLE_ID, SAMPLE_NAME, SAMPLE_PRICE, SAMPLE_QUANTITY, Boolean.TRUE, BrandEnum.UNICA);
    when(repository.findById(any(Integer.class))).thenReturn(Optional.of(fruit));
    when(mapper.mapToDTO(any(Fruit.class))).thenCallRealMethod();
    DataResponseDTO result = service.findFruitById(SAMPLE_ID);
    verify(repository,times(1)).findById(SAMPLE_ID);
    assertEquals(dataResponseDTO.getId(), result.getId());
    assertEquals(dataResponseDTO.getAvailable(), result.getAvailable());
    assertEquals(dataResponseDTO.getBrand(), result.getBrand());
    assertEquals(dataResponseDTO.getQuantity(), result.getQuantity());
  }

  /**
   * Test for the {@link FruitService#findFruitById(Integer)} method when the fruit is not found.
   */
  @Test
  void testFindFruitById_NotFound() {
    when(repository.findById(any(Integer.class))).thenReturn(Optional.empty());
    assertThrows(EntityNotFoundException.class,() -> service.findFruitById(SAMPLE_ID));
    verify(repository,times(1)).findById(SAMPLE_ID);
  }

  /**
   * Test for the {@link FruitService#findFruitById(Integer)} method when the fruit is not available.
   */
  @Test
  void testFindFruitById_NotAvailable() {
    Fruit fruit = new Fruit(SAMPLE_ID, SAMPLE_NAME, SAMPLE_PRICE, SAMPLE_QUANTITY, Boolean.FALSE, BrandEnum.UNICA);
    when(repository.findById(any(Integer.class))).thenReturn(Optional.of(fruit));
    assertThrows(EntityNotFoundException.class,() -> service.findFruitById(SAMPLE_ID));
    verify(repository,times(1)).findById(SAMPLE_ID);
  }
  /**
   * Test for the {@link FruitService#findFruitById(Integer)} method when database error.
   */
  @Test
  void testFindFruitById_DatabaseError() {
    when(repository.findById(any(Integer.class))).thenThrow(JDBCConnectionException.class);
    assertThrows(DatabaseConnectionException.class,() -> service.findFruitById(SAMPLE_ID));
    verify(repository,times(1)).findById(SAMPLE_ID);
  }


  /**
   * Test for the {@link FruitService#findFruitByBrand(String, Pageable)} method.
   */
  @Test
  void testFindFruitByBrand() {
    Pageable pageable = PageRequest.of(0, 10);
    Fruit fruit= new Fruit(SAMPLE_ID, SAMPLE_NAME, SAMPLE_PRICE, SAMPLE_QUANTITY, Boolean.TRUE, BrandEnum.GARCIA_ARANDA);
    List<Fruit> fruits = Collections.nCopies(20,fruit);


    when(repository.findFruitByBrand(any(String.class), any(Pageable.class)))
            .thenReturn(new PageImpl<>(fruits));
    when(mapper.mapToDTO(any(Fruit.class))).thenCallRealMethod();

    DataListResponseDTO result = service.findFruitByBrand(BrandEnum.GARCIA_ARANDA.name(), pageable);
    assertEquals(fruits.size(), result.getData().size());
    assertEquals(fruit.getId(), result.getData().get(0).getId());
    assertEquals(fruit.getAvailable(), result.getData().get(0).getAvailable());
    assertEquals(fruit.getBrand().name(), result.getData().get(0).getBrand());
    assertEquals(fruit.getQuantity(), result.getData().get(0).getQuantity());
  }

  /**
   * Test for the {@link FruitService#findFruitByBrand(String, Pageable)} method when no fruits are found.
   */
  @Test
  void testFindFruitByBrand_NotFound() {
    Pageable pageable = PageRequest.of(0, 10);

    when(repository.findFruitByBrand(any(String.class), any(Pageable.class)))
            .thenReturn(Page.empty());

    assertThrows(EntityNotFoundException.class,() -> service.findFruitByBrand(BrandEnum.GARCIA_ARANDA.name(), pageable));
    }

  /**
   * Test for the {@link FruitService#findFruitByBrand(String, Pageable)} method when database error.
   */
  @Test
  void testFindFruitByBrand_DatabaseError() {
    Pageable pageable = PageRequest.of(0, 10);
    when(repository.findFruitByBrand(any(String.class), any(Pageable.class)))
            .thenThrow(JDBCConnectionException.class);
    assertThrows(DatabaseConnectionException.class,() -> service.findFruitByBrand(BrandEnum.GARCIA_ARANDA.name(), pageable));
  }


  /**
   * Test for the {@link FruitService#findAllFruits(Pageable)} method.
   */
  @Test
  void testFindAllFruits() {
    Pageable pageable = PageRequest.of(0, 10);
    Fruit fruit= new Fruit(SAMPLE_ID, SAMPLE_NAME, SAMPLE_PRICE, SAMPLE_QUANTITY, Boolean.TRUE, BrandEnum.FRUITS);
    List<Fruit> fruits = Collections.nCopies(20,fruit);

    when(repository.findAll(any(Pageable.class)))
            .thenReturn(new PageImpl<>(fruits));
    when(mapper.mapToDTO(any(Fruit.class))).thenCallRealMethod();

    DataListResponseDTO result = service.findAllFruits(pageable);
    assertEquals(fruits.size(), result.getData().size());
    assertEquals(fruit.getId(), result.getData().get(0).getId());
    assertEquals(fruit.getAvailable(), result.getData().get(0).getAvailable());
    assertEquals(fruit.getBrand().name(), result.getData().get(0).getBrand());
    assertEquals(fruit.getQuantity(), result.getData().get(0).getQuantity());
  }

  /**
   * Test for the {@link FruitService#findAllFruits(Pageable)} method when no fruits are found.
   */
  @Test
  void testFindAllFruits_NotFound() {
    Pageable pageable = PageRequest.of(0, 10);

    when(repository.findAll(any(Pageable.class)))
            .thenReturn(Page.empty());

    assertThrows(EntityNotFoundException.class,() -> service.findAllFruits(pageable));
  }

  /**
   * Test for the {@link FruitService#findAllFruits(Pageable)} method when database error.
   */
  @Test
  void testFindAllFruits_DatabaseError() {
    Pageable pageable = PageRequest.of(0, 10);
    when(repository.findAll(any(Pageable.class)))
            .thenThrow(JDBCConnectionException.class);
    assertThrows(DatabaseConnectionException.class,() -> service.findAllFruits(pageable));
  }

  /**
   * Test for the {@link FruitService#createFruit(NewFruitBody)} method.
   */
  @Test
  void testCreateFruit() {
    NewFruitBody input = NewFruitBody.builder().id(10)
            .available(Boolean.TRUE)
            .brand(BrandEnum.ANECOOP.name())
            .price(12.2D)
            .quantity(1).build();

    when(mapper.mapToEntity(any(NewFruitBody.class))).thenCallRealMethod();
    when(mapper.mapToDTO(any(Fruit.class))).thenCallRealMethod();
    when(repository.findTopIdByOrderByIdDesc()).thenReturn(Optional.of(new ProjectionLastIdImpl(9)));
    when(repository.save(any(Fruit.class))).then(i -> i.getArgument(0));
    DataResponseDTO result = service.createFruit(input);
    verify(repository,times(1)).save(any(Fruit.class));
    assertEquals(input.getId(), result.getId());
    assertEquals(input.getAvailable(), result.getAvailable());
    assertEquals(input.getBrand(), result.getBrand());
  }

  @Test
  void testCreateFruit_GenerateId_DatabaseError() {
    NewFruitBody input = NewFruitBody.builder()
            .available(Boolean.TRUE)
            .brand(BrandEnum.ANECOOP.name())
            .price(12.2D)
            .quantity(1).build();

    when(repository.findTopIdByOrderByIdDesc()).thenThrow(JDBCConnectionException.class);
    assertThrows(DatabaseConnectionException.class,() -> service.createFruit(input));
  }

  /**
   * Test for the {@link FruitService#createFruit(NewFruitBody)} method when save database error.
   */
  @Test
  void testCreateFruit_Save_DatabaseError() {
    NewFruitBody input = NewFruitBody.builder()
            .available(Boolean.TRUE)
            .brand(BrandEnum.ANECOOP.name())
            .price(12.2D)
            .quantity(1).build();
  when(repository.findTopIdByOrderByIdDesc()).thenReturn(Optional.of(new ProjectionLastIdImpl(1)));
  when(mapper.mapToEntity(any(NewFruitBody.class))).thenCallRealMethod();
  when(repository.save(any(Fruit.class))).thenThrow(JDBCConnectionException.class);
  assertThrows(DatabaseConnectionException.class,() -> service.createFruit(input));
  }

  /**
   * Test for the {@link FruitService#updateFruit(Integer, UpdateFruitBody)} method.
   */
  @Test
  void testUpdateFruit() {
    UpdateFruitBody input = UpdateFruitBody.builder()
            .available(Boolean.TRUE)
            .brand(BrandEnum.SANLUCAR.name())
            .price(15.5D)
            .quantity(5).build();

    Fruit existingFruit = new Fruit(SAMPLE_ID, SAMPLE_NAME, SAMPLE_PRICE, SAMPLE_QUANTITY, Boolean.FALSE, BrandEnum.SANLUCAR);
    when(repository.findById(any(Integer.class))).thenReturn(Optional.of(existingFruit));
    when(repository.save(any(Fruit.class))).then(i -> i.getArgument(0));
    when(mapper.mapToDTO(any(Fruit.class))).thenCallRealMethod();

    DataResponseDTO result = service.updateFruit(SAMPLE_ID, input);
    verify(repository,times(1)).findById(SAMPLE_ID);
    verify(repository,times(1)).save(any(Fruit.class));
    assertEquals(SAMPLE_ID, result.getId());
    assertEquals(input.getAvailable(), result.getAvailable());
    assertEquals(input.getBrand(), result.getBrand());
    assertEquals(input.getPrice(), result.getPrice());
    assertEquals(input.getQuantity(), result.getQuantity());
  }

  /**
   * Test for the {@link FruitService#updateFruit(Integer, UpdateFruitBody)} method when the fruit is not found.
   */
  @Test
    void testUpdateFruit_NotFound() {
    UpdateFruitBody input = UpdateFruitBody.builder()
            .available(Boolean.TRUE)
            .brand(BrandEnum.SANLUCAR.name())
            .price(15.5D)
            .quantity(5).build();

    when(repository.findById(any(Integer.class))).thenReturn(Optional.empty());
    assertThrows(EntityNotFoundException.class,() -> service.updateFruit(SAMPLE_ID, input));
    verify(repository,times(1)).findById(SAMPLE_ID);
  }

  /**
   * Test for the {@link FruitService#updateFruit(Integer, UpdateFruitBody)} method when database error.
   */
  @Test
  void testUpdateFruit_DatabaseError() {
    UpdateFruitBody input = UpdateFruitBody.builder()
            .available(Boolean.TRUE)
            .brand(BrandEnum.SANLUCAR.name())
            .price(15.5D)
            .quantity(5).build();

    when(repository.findById(any(Integer.class))).thenThrow(JDBCConnectionException.class);
    assertThrows(DatabaseConnectionException.class,() -> service.updateFruit(SAMPLE_ID, input));
    verify(repository,times(1)).findById(SAMPLE_ID);
  }


  /**
   * Test for the {@link FruitService#deleteFruit(Integer)} method.
   */
  @Test
  void testDeleteFruit() {
    when(repository.existsById(any(Integer.class))).thenReturn(Boolean.TRUE);
    assertDoesNotThrow(() -> service.deleteFruit(SAMPLE_ID));
    verify(repository, times(1)).existsById(SAMPLE_ID);
    verify(repository, times(1)).deleteById(SAMPLE_ID);
  }

  /**
   * Test for the {@link FruitService#deleteFruit(Integer)} method when the fruit is not found.
   */
  @Test
  void testDeleteFruit_NotFound() {
    when(repository.existsById(any(Integer.class))).thenReturn(Boolean.FALSE);
    assertThrows(EntityNotFoundException.class,() -> service.deleteFruit(SAMPLE_ID));
  }

  /**
   * Test for the {@link FruitService#deleteFruit(Integer)} method when database error.
   */
  @Test
  void testDeleteFruit_DatabaseError() {
    when(repository.existsById(any(Integer.class))).thenThrow(JDBCConnectionException.class);
    assertThrows(DatabaseConnectionException.class,() -> service.deleteFruit(SAMPLE_ID));
    verify(repository, times(1)).existsById(SAMPLE_ID);
  }

}
