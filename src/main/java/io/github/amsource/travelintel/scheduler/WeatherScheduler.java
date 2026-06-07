package io.github.amsource.travelintel.scheduler;

import io.github.amsource.travelintel.model.City;
import io.github.amsource.travelintel.service.WeatherSnapshotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Scheduler for fetching weather snapshots at regular intervals.
 */
@Component
public class WeatherScheduler {

    private final WeatherSnapshotService weatherSnapshotService;

    @Autowired
    public WeatherScheduler(WeatherSnapshotService weatherSnapshotService) {
        this.weatherSnapshotService = weatherSnapshotService;
    }


    /**
     * Scheduled method to fetch weather snapshots for all cities at regular intervals and populate the database 
     * with the latest weather data.
     */
// Leave the cron expression as is to disable constant polling in case of side effects
//    @Scheduled(cron = "0 0 10 * * *")
    @Scheduled(fixedRate = 30000)
    public void scheduledFetchWeatherSnapshot() {
        Arrays.stream(City.values()).forEach(weatherSnapshotService::getCurrentWeatherSnapShot);
    }
}
