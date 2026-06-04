package io.github.amsource.travelintel.model.request;

import io.github.amsource.travelintel.controller.validator.LocationValidator;

@LocationValidator
public class WeatherRequest {

  private Double latitude;
  private Double longitude;
  private String city;

  public Double getLatitude() {
    return latitude;
  }

  public void setLatitude(Double latitude) {
    this.latitude = latitude;
  }

  public Double getLongitude() {
    return longitude;
  }

  public void setLongitude(Double longitude) {
    this.longitude = longitude;
  }

  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }
}
