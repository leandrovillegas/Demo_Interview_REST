package its.interview.leandrov.constants;

/**
 * Enum representing various brands with their associated country and city.
 */

public enum BrandEnum {
  ANECOOP("Anecoop", "Spain", "Valencia"),
  SANLUCAR("SanLucar", "Spain", "Valencia"),
  UNICA("Unica", "Spain", "Almeria"),
  GARCIA_ARANDA("Garcia Aranda", "Spain", "Murcia"),
  FRUITS("Fruits", "Spain", "Barcelona");

  private final String brandName;
  private final String country;
  private final String city;

  BrandEnum(String brandName, String country, String city) {
    this.brandName = brandName;
    this.country = country;
    this.city = city;
  }
}
