package its.interview.leandrov.model;

import its.interview.leandrov.constants.BrandEnum;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * Entity class representing a Fruit.
 */
@Entity
@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "fruit")
public class Fruit implements Serializable {
  @Serial
  private static final long serialUID = 21312312312L;

  @Id
  Integer id;

  @Column(name = "name", nullable = false)
  String name;

  @Column(name = "price", nullable = false)
  Double price;

  @Column(name = "quantity", nullable = false)
  Integer quantity;

  @Column(name = "available", nullable = false)
  Boolean available;

  @Enumerated(EnumType.STRING)
  @Column(name = "brand", nullable = false)
  BrandEnum brand;
}
