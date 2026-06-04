package io.github.amsource.travelintel.controller;

import io.github.amsource.travelintel.model.request.WeatherRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.github.amsource.travelintel.service.WeatherSnapshotService;

@RestController
@RequestMapping("/weather")
public class WeatherSnapshotController {

    private final WeatherSnapshotService weatherSnapshotService;

    // public WeatherSnapshotController() {
    // }

    @Autowired
    public WeatherSnapshotController(WeatherSnapshotService weatherSnapshotService) {
        this.weatherSnapshotService = weatherSnapshotService;
    }


    @PostMapping()
    public ResponseEntity<String> getWeatherSnapshot(@Valid @RequestBody WeatherRequest weatherSnapshot) {
        var latitude = weatherSnapshot.getLatitude();
        var longitude = weatherSnapshot.getLongitude();
        var res = weatherSnapshotService.fetchAndStoreWeatherSnapshot(latitude, longitude);
        return ResponseEntity.ok(res.getTemperatureInCelsius() + "°C");
    }

}
