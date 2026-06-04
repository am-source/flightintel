package io.github.amsource.travelintel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.amsource.travelintel.client.OpenMeteoClient;
import io.github.amsource.travelintel.client.OpenMeteoResponse;
import io.github.amsource.travelintel.model.WeatherSnapshot;
import io.github.amsource.travelintel.model.WeatherSnapshot.Coordinates;
import io.github.amsource.travelintel.repository.WeatherSnapShotRepository;

@Service
public class WeatherSnapshotService {

    private final OpenMeteoClient openMeteoClient;
    private final WeatherSnapShotRepository weatherSnapShotRepository;

    @Autowired
    public WeatherSnapshotService(OpenMeteoClient openMeteoClient, WeatherSnapShotRepository weatherSnapShotRepository) {
        this.openMeteoClient = openMeteoClient;
        this.weatherSnapShotRepository = weatherSnapShotRepository;
    }


    public WeatherSnapshot fetchAndStoreWeatherSnapshot(double latitude, double longitude) {
        var weatherSnapshot = openMeteoClient.fetchWeatherSnapshot(latitude, longitude);
        // Convert OpenMeteoResponse to WeatherSnapshot entity and save to repository
        // Example conversion (you would need to implement the actual conversion logic)
        var snapshotEntity = WeatherSnapshotMapper.to(weatherSnapshot);

        return weatherSnapShotRepository.save(snapshotEntity);
    }


    private static class WeatherSnapshotMapper {

        static WeatherSnapshot to(OpenMeteoResponse response) {
            var snapshot = new WeatherSnapshot();
            snapshot.setCoordinates(new Coordinates(response.getLatitude(), response.getLongitude()));
            snapshot.setTemperatureInCelsius(response.getCurrent_weather().getTemperature());
            // snapshot.setRelativeHumidity(response.getCurrent_weather().getRelative_humidity());
            // snapshot.setRainfallInMm(response.getCurrent_weather().getRainfall());

            return snapshot;
        }
    
    }

}
