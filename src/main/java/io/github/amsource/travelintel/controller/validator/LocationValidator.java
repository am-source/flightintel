package io.github.amsource.travelintel.controller.validator;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = LocationValidatorImpl.class)
public @interface LocationValidator {

  String message() default "Either city or both latitude and longitude must be provided.";
  Class<?>[] groups() default {};
  Class<? extends Payload>[] payload() default {};
}
