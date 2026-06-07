package io.github.amsource.travelintel.client;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Client for fetching weather data from the Open Meteo API. 
 * This client is responsible for making HTTP requests to the Open Meteo API
 */
@Component
public class OpenMeteoClient {

    private static final String BASE_URL = "https://api.open-meteo.com";
    private static final String FORECAST_PATH = "/v1/forecast";

    // TODO: when fetching a snapshot from open meteo, try to use multiple coordinates (e.g. N,E,S,W, central - points
    //  and take the median
    /**
     * Fetches the current weather snapshot for the given latitude and longitude coordinates.
     * @param latitude Latitude of the location for which to fetch the weather snapshot
     * @param longitude Longitude of the location for which to fetch the weather snapshot
     * @return OpenMeteoResponse containing the weather data for the specified coordinates
     */
    public OpenMeteoResponse fetchWeatherSnapshot(double latitude, double longitude) {
        return WebClient.create(BASE_URL)
                .method(HttpMethod.GET)
                .uri(uriBuilder -> uriBuilder
                        .path(FORECAST_PATH)
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current", "temperature_2m,relative_humidity_2m,rain")
                        .build())
                .retrieve()
                .bodyToMono(OpenMeteoResponse.class)
                .block();
    }
}
