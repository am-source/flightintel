package io.github.amsource.travelintel.model;

import java.util.Arrays;
import java.util.Optional;

/**
 * Enum representing supported cities.
 */
public enum City {
  BANGKOK(Country.THAILAND, 13.7563, 100.5018),
  HANOI(Country.VIETNAM, 21.0285, 105.8342),
  HO_CHI_MINH_CITY(Country.VIETNAM, 10.45, 106.40),
  DA_NANG(Country.VIETNAM, 16.0742, 108.2359);

  public final Country country;
  public final double latitude;
  public final double longitude;

  private City(Country country, double latitude, double longitude) {
    this.country = country;
    this.latitude = latitude;
    this.longitude = longitude;
  }


  public static Optional<City> getCity(String cityString) {
    if (cityString == null || cityString.isBlank()) {
      return Optional.empty();
    }
    return Arrays.stream(City.values())
            .filter(city -> city.name().equalsIgnoreCase(cityString))
            .findFirst();
  }
}
