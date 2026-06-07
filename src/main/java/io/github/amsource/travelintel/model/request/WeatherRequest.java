package io.github.amsource.travelintel.model.request;

import io.github.amsource.travelintel.controller.validator.LocationValidator;

/**
 * Data model representing a request for weather information.
 * This class is used to deserialize the JSON request body into a Java object.
 */
@LocationValidator
public class WeatherRequest {

  private String city;

  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }
}
