package io.github.amsource.travelintel.repository;

import io.github.amsource.travelintel.model.City;
import io.github.amsource.travelintel.model.WeatherSnapshot;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for managing weather snapshot data.
 */
public interface WeatherSnapShotRepository extends JpaRepository<WeatherSnapshot, Long> {

  Optional<WeatherSnapshot> findTopByCoordinates_LatitudeAndCoordinates_LongitudeOrderByTimestampDesc(double latitude, double longitude);
  Optional<WeatherSnapshot> findTopByCityOrderByTimestampDesc(City city);
  List<WeatherSnapshot> findByCoordinates_LatitudeAndCoordinates_LongitudeOrderByTimestampDesc(double latitude, double longitude);
  List<WeatherSnapshot> findByCityOrderByTimestampDesc(City city);


}
