package io.github.amsource.travelintel.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.amsource.travelintel.client.OpenMeteoClient;
import io.github.amsource.travelintel.client.OpenMeteoResponse;
import io.github.amsource.travelintel.model.City;
import io.github.amsource.travelintel.model.WeatherSnapshot;
import io.github.amsource.travelintel.model.WeatherSnapshot.Coordinates;
import io.github.amsource.travelintel.repository.WeatherSnapShotRepository;

import java.time.Instant;
import java.util.List;

/**
 * Service for managing weather snapshot data.
 */
@Service
public class WeatherSnapshotService {

    private static final Logger LOG = LoggerFactory.getLogger(WeatherSnapshotService.class);
    private final OpenMeteoClient openMeteoClient;
    private final WeatherSnapShotRepository weatherSnapShotRepository;

    @Autowired
    public WeatherSnapshotService(OpenMeteoClient openMeteoClient, WeatherSnapShotRepository weatherSnapShotRepository) {
        this.openMeteoClient = openMeteoClient;
        this.weatherSnapShotRepository = weatherSnapShotRepository;
    }

    /**
     * Fetches weather snapshots for a given city from the repository, ordered by timestamp in descending order.
     * @param city The city for which to fetch weather snapshots
     * @return List of WeatherSnapshot objects for the specified city, ordered by timestamp in descending order
     */
    public List<WeatherSnapshot> getWeatherSnapshots(City city) {
        return weatherSnapShotRepository.findByCityOrderByTimestampDesc(city);
    }

    /**
     * Fetches weather snapshots for a given set of coordinates from the repository, ordered by timestamp in descending order.
     * @param latitude The latitude of the location for which to fetch weather snapshots
     * @param longitude The longitude of the location for which to fetch weather snapshots
     * @return List of WeatherSnapshot objects for the specified coordinates, ordered by timestamp in descending order
     */
    public List<WeatherSnapshot> getWeatherSnapshots(Double latitude, Double longitude) {
        return weatherSnapShotRepository.findByCoordinates_LatitudeAndCoordinates_LongitudeOrderByTimestampDesc(latitude, longitude);
    }

    /**
     * Fetches the current weather snapshot for a given city.
     * @param city The city for which to fetch the current weather snapshot
     * @return The current WeatherSnapshot for the specified city
     */
    public WeatherSnapshot getCurrentWeatherSnapShot(City city) {
        try {
            return fetchAndStoreWeatherSnapshot(city);
        } catch (Exception ex) {
            LOG.error("Error fetching weather snapshot for {}: {}", city, ex.getMessage(), ex);
            throw new RuntimeException("Failed to fetch weather snapshot for " + city, ex);
        }
    }

    /**
     * Fetches and stores a weather snapshot for the given city.
     * @param city The city for which to fetch and store a weather snapshot
     * @return The fetched and stored WeatherSnapshot
     */
    private WeatherSnapshot fetchAndStoreWeatherSnapshot(City city) {
        var weatherSnapshot = openMeteoClient.fetchWeatherSnapshot(city.latitude, city.longitude);
        
        if (weatherSnapshot == null) {
            LOG.warn("OpenMeteo returned no response for {}", city);
            throw new RuntimeException("No weather data received for " + city);
        }

        LOG.info("Fetched weather snapshot for {} at {}", city, Instant.now());
        // Convert OpenMeteoResponse to WeatherSnapshot entity and save to repository
        var snapshotEntity = WeatherSnapshotMapper.to(weatherSnapshot, city);
        var savedWeatherSnapshot = weatherSnapShotRepository.save(snapshotEntity);
        LOG.info("Saved weather snapshot for {}", city);

        return savedWeatherSnapshot;
    }


    /**
     * Mapper for converting OpenMeteoResponse to WeatherSnapshot entity.
     */
    private static class WeatherSnapshotMapper {

        /**
         * Converts an OpenMeteoResponse and City to a WeatherSnapshot entity.
         * @param response The OpenMeteoResponse containing weather data
         * @param city The City for which the weather data was fetched
         * @return A WeatherSnapshot entity populated with data from the OpenMeteoResponse and City
         */
        static WeatherSnapshot to(OpenMeteoResponse response,  City city) {
            var snapshot = new WeatherSnapshot();
            snapshot.setTimestamp(Instant.now());
            snapshot.setCoordinates(new Coordinates(response.getLatitude(), response.getLongitude()));
            snapshot.setCity(city.name());
            snapshot.setCountry(city.country.name());
            snapshot.setTemperatureInCelsius(response.getCurrent().getTemperature_2m());
            snapshot.setRelativeHumidity(response.getCurrent().getRelative_humidity_2m());
            snapshot.setRainfallInMm(response.getCurrent().getRain());

            return snapshot;
        }
    }
}
