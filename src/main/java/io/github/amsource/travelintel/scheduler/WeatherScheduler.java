package io.github.amsource.travelintel.scheduler;

import io.github.amsource.travelintel.model.City;
import io.github.amsource.travelintel.service.WeatherSnapshotService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

/**
 * Scheduler for fetching weather snapshots at regular intervals.
 */
@Component
public class WeatherScheduler {

    private static final Logger LOG = LoggerFactory.getLogger(WeatherScheduler.class);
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
        LOG.info("Scheduled task started: Fetching weather snapshots for all recorded cities");
        Instant start = Instant.now();

        Arrays.stream(City.values()).forEach(city -> {
            try {
                LOG.info("Fetching weather snapshot for {}", city);
                weatherSnapshotService.getCurrentWeatherSnapShot(city);
            } catch (Exception ex) {
                LOG.error("Failed to refresh weather snapshot for {}", city, ex);
            }
        });
        Instant end = Instant.now();
        LOG.info("Scheduler run completed in: {} seconds", Duration.between(start, end).toSeconds());
    }
}
