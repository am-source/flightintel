package io.github.amsource.travelintel.client;

import org.slf4j.LoggerFactory;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import reactor.core.publisher.Mono;

/**
 * Client for fetching weather data from the Open Meteo API.
 * This client is responsible for making HTTP requests to the Open Meteo API
 */
@Component
public class OpenMeteoClient {

    private static final org.slf4j.Logger LOG = LoggerFactory.getLogger(OpenMeteoClient.class);
    private static final String BASE_URL = "https://api.open-meteo.com";
    private static final String FORECAST_PATH = "/v1/forecast";

    // TODO: when fetching a snapshot from open meteo, try to use multiple coordinates (e.g. N,E,S,W, central - points
    //  and take the median

    /**
     * Fetches the current weather snapshot for the given latitude and longitude coordinates.
     *
     * @param latitude  Latitude of the location for which to fetch the weather snapshot
     * @param longitude Longitude of the location for which to fetch the weather snapshot
     * @return OpenMeteoResponse containing the weather data for the specified coordinates
     */
    public OpenMeteoResponse fetchWeatherSnapshot(double latitude, double longitude) {
        try {
            return WebClient.create(BASE_URL)
                    .method(HttpMethod.GET)
                    .uri(uriBuilder -> uriBuilder
                            .path(FORECAST_PATH)
                            .queryParam("latitude", latitude)
                            .queryParam("longitude", longitude)
                            .queryParam("current", "temperature_2m,relative_humidity_2m,rain")
                            .build())
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, response ->
                            response.bodyToMono(String.class)
                                    .flatMap(body -> {
                                        LOG.error("OpenMeteo 4xx for {}x{}: {}", latitude, longitude, body);
                                        return Mono.error(new RuntimeException("Client error from OpenMeteo"));
                                    }))
                    .onStatus(HttpStatusCode::is5xxServerError, response ->
                            response.bodyToMono(String.class)
                                    .flatMap(body -> {
                                        LOG.error("OpenMeteo 5xx for {}x{}: {}", latitude, longitude, body);
                                        return Mono.error(new RuntimeException("Server error from OpenMeteo"));
                                    }))
                    .bodyToMono(OpenMeteoResponse.class)
                    .block();
        } catch (WebClientResponseException ex) {
            LOG.error("OpenMeteo response error for {}x{}: status={}, body={}", latitude, longitude,
                    ex.getStatusCode(), ex.getResponseBodyAsString(), ex);
            throw new RuntimeException("Failed to fetch weather snapshot from OpenMeteo", ex);
        } catch (Exception ex) {
            LOG.error("Unexpected error while calling OpenMeteo for {}x{}: {}", latitude, longitude, ex.getMessage(), ex);
            throw new RuntimeException("Failed to fetch weather snapshot", ex);
        }
    }
}
