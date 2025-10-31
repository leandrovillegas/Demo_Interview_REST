package its.interview.leandrov.rest;

import its.interview.leandrov.constants.BrandEnum;
import its.interview.leandrov.dto.DataListResponseDTO;
import its.interview.leandrov.dto.DataResponseDTO;
import its.interview.leandrov.dto.Fruit.NewFruitBody;
import its.interview.leandrov.dto.Fruit.UpdateFruitBody;
import its.interview.leandrov.exceptions.EntityNotFoundException;
import its.interview.leandrov.service.FruitService;
import its.interview.leandrov.web.rest.FruitController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static its.interview.leandrov.utils.TestUtils.stringifyObject;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Unit tests for the FruitController class.
 */
@ExtendWith(MockitoExtension.class)
@ContextConfiguration(classes = {FruitController.class})
@WebMvcTest
@AutoConfigureMockMvc(addFilters = false)
public class FruitControllerTest {

  @Autowired
  protected MockMvc mockMvc;

  @MockitoBean
  protected FruitService service;


  /**
   * Test for getFruit method in FruitController.
   * @throws Exception if an error occurs during the test execution.
   */
  @Test
  void testGetFruit() throws Exception {

    when(service.findFruitById(any(Integer.class))).thenReturn(new DataResponseDTO());
      RequestBuilder requestBuilder = MockMvcRequestBuilders.get(
                      "/getFruit/{id}", 1);
      mockMvc.perform(requestBuilder)
              .andExpect(status().isOk())
              .andReturn();
      verify(service,times(1)).findFruitById(any(Integer.class));
  }

  /**
   * Test for getFruit method in FruitController when the fruit is not found.
   * @throws Exception if an error occurs during the test execution.
   */
  @Test
  void testGetFruitByBrand() throws Exception {
    when(service.findFruitByBrand(any(String.class),any())).thenReturn(new DataListResponseDTO());
    RequestBuilder requestBuilder = MockMvcRequestBuilders.get(
            "/getFruitsByBrand/{brand}", BrandEnum.UNICA.name());
    mockMvc.perform(requestBuilder)
            .andExpect(status().isOk())
            .andReturn();
    verify(service,times(1)).findFruitByBrand(any(String.class),any());
  }
  /**
   * Test for getAllFruits method in FruitController.
   * @throws Exception if an error occurs during the test execution.
   */
  @Test
  void testGetAllFruits() throws Exception {

    RequestBuilder requestBuilder = MockMvcRequestBuilders.get(
            "/getAllFruits");
    mockMvc.perform(requestBuilder)
            .andExpect(status().isOk())
            .andReturn();
    verify(service, times(1)).findAllFruits(any());
  }

  /**
   * Test for createFruit method in FruitController.
   * @throws Exception if an error occurs during the test execution.
   */
  @Test
  void testCreateFruit() throws Exception {
    NewFruitBody input = NewFruitBody.builder().id(1)
            .available(Boolean.TRUE)
            .brand(BrandEnum.UNICA.name())
            .price(12.2D)
            .name("Test")
            .quantity(1).build();
    when(service.createFruit(any(NewFruitBody.class))).thenReturn(new DataResponseDTO());

    RequestBuilder requestBuilder = MockMvcRequestBuilders.post(
            "/addFruit")
            .contentType("application/json")
            .content(stringifyObject(input));

    mockMvc.perform(requestBuilder)
            .andExpect(status().isOk())
            .andReturn();

    verify(service,times(1)).createFruit(input);
  }

  /**
   * Test for updateFruit method in FruitController.
   * @throws Exception if an error occurs during the test execution.
   */
  @Test
  void testUpdateFruit() throws Exception{
    UpdateFruitBody input = UpdateFruitBody.builder()
            .available(Boolean.TRUE)
            .brand(BrandEnum.UNICA.name())
            .price(12.2D)
            .name("Test")
            .quantity(1).build();
    when(service.updateFruit(any(Integer.class),any(UpdateFruitBody.class))).thenReturn(new DataResponseDTO());
  }

  /**
   * Test for deleteFruit method in FruitController.
   * @throws Exception if an error occurs during the test execution.
   */
  @Test
  void testDeleteFruit() throws Exception {
    RequestBuilder requestBuilder = MockMvcRequestBuilders.delete(
            "/deleteFruit/{id}", 1);
    mockMvc.perform(requestBuilder)
            .andExpect(status().isNoContent())
            .andReturn();
    verify(service,times(1)).deleteFruit(any(Integer.class));
  }
}

