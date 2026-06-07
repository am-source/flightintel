package io.github.amsource.travelintel.controller.validator;

import java.util.Arrays;

import io.github.amsource.travelintel.model.City;
import io.github.amsource.travelintel.model.request.WeatherRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LocationValidatorImpl implements ConstraintValidator<LocationValidator, WeatherRequest> {

  @Override
  public boolean isValid(WeatherRequest value, ConstraintValidatorContext context) {
    return validateCity(value.getCity());
  }

  private boolean validateCity(String city) {
    return city != null && !city.isBlank() && City.getCity(city).isPresent();
  }
}
