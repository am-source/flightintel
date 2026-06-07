package io.github.amsource.travelintel.controller;

import io.github.amsource.travelintel.model.City;
import io.github.amsource.travelintel.model.WeatherSnapshot;
import io.github.amsource.travelintel.model.request.WeatherRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import io.github.amsource.travelintel.service.WeatherSnapshotService;

/**
 * Controller for handling weather snapshot requests.
 */
@RestController
@RequestMapping("/weather")
public class WeatherSnapshotController {

    private final WeatherSnapshotService weatherSnapshotService;

    @Autowired
    public WeatherSnapshotController(WeatherSnapshotService weatherSnapshotService) {
        this.weatherSnapshotService = weatherSnapshotService;
    }


    /**
     * Fetches the current weather snapshot for a given city.
     * The city is provided in the request body as part of the WeatherRequest object.
     * @param weatherRequest 
     * @return ResponseEntity containing the WeatherSnapshot for the requested city, or an error if the city is unknown.
     */
    @PostMapping()
    public ResponseEntity<WeatherSnapshot> getWeatherSnapshot(@Valid @RequestBody WeatherRequest weatherRequest) {
        var city = City.getCity(weatherRequest.getCity())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown city: " + weatherRequest.getCity()));

        var res = weatherSnapshotService.getCurrentWeatherSnapShot(city);
        return ResponseEntity.ok(res);
    }

}
