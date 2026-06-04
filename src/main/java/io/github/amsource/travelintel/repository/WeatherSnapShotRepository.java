package io.github.amsource.travelintel.repository;

import io.github.amsource.travelintel.model.WeatherSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherSnapShotRepository extends JpaRepository<WeatherSnapshot, Long> {
}
