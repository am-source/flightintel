package io.github.amsource.travelintel.model;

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
}
