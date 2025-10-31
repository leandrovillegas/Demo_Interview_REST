package its.interview.leandrov.mapper;

import its.interview.leandrov.dto.DataResponseDTO;
import its.interview.leandrov.dto.Fruit.NewFruitBody;
import its.interview.leandrov.dto.Fruit.UpdateFruitBody;
import its.interview.leandrov.model.Fruit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Mapper for Fruit entities and DTOs.
 */
@Mapper(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface FruitMapper {

  /**
   * Maps a Fruit entity to a DataResponseDTO.
   *
   * @param fruit the Fruit entity to map
   * @return
   */
  @Mapping(target = "id", source = "fruit.id")
  @Mapping(target = "name", source = "fruit.name")
  @Mapping(target = "price", source = "fruit.price")
  @Mapping(target = "quantity", source = "fruit.quantity")
  @Mapping(target = "brand", source = "fruit.brand")
  @Mapping(target = "available", source = "fruit.available")
  DataResponseDTO mapToDTO(Fruit fruit);


  /**
   * Maps a NewFruitBody to a Fruit entity.
   *
   * @param input the NewFruitBody to map
   * @return the mapped Fruit entity
   */
  @Mapping(target = "id", source = "input.id")
  @Mapping(target = "name", source = "input.name")
  @Mapping(target = "price", source = "input.price")
  @Mapping(target = "quantity", source = "input.quantity")
  @Mapping(target = "available", source = "input.available")
  @Mapping(target = "brand", source = "input.brand")
  Fruit mapToEntity(NewFruitBody input);


  /**
   * Maps a NewFruitBody to a Fruit entity.
   *
   * @param input  the NewFruitBody to map
   * @param entity the existing Fruit entity to update
   */
  @Mapping(target = "id", source = "input.id")
  @Mapping(target = "name", source = "input.name")
  @Mapping(target = "price", source = "input.price")
  @Mapping(target = "quantity", source = "input.quantity")
  @Mapping(target = "available", source = "input.available")
  @Mapping(target = "brand", source = "input.brand")
  void mapToEntity(UpdateFruitBody input, @MappingTarget Fruit entity);

}
