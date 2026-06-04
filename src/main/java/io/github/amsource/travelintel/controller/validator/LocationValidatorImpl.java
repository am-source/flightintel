package io.github.amsource.travelintel.controller.validator;

import java.util.Arrays;

import io.github.amsource.travelintel.model.City;
import io.github.amsource.travelintel.model.request.WeatherRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LocationValidatorImpl implements ConstraintValidator<LocationValidator, WeatherRequest> {

  @Override
  public boolean isValid(WeatherRequest value, ConstraintValidatorContext context) {
    var validCity = value.getLatitude() == null && value.getLongitude() == null && validateCity(value.getCity());
    if (validCity) {
      return true;
    }

    return value.getCity() == null && validateLatitudeLongitude(value.getLatitude(), value.getLongitude());
  }

  private boolean validateCity(String city) {
    return city != null && !city.isBlank() && Arrays.stream(City.values()).anyMatch(c -> c.name().equals(city));
  }

  private boolean validateLatitudeLongitude(Double latitude, Double longitude) {
    return (latitude != null && latitude >= -90 && latitude <= 90) && (longitude != null && longitude >= -180 && longitude <= 180);
  }
}
