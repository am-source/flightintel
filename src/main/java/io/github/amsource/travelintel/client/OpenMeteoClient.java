package io.github.amsource.travelintel.client;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class OpenMeteoClient {

    private static final String BASE_URL = "https://api.open-meteo.com";
    private static final String FORECAST_PATH = "/v1/forecast";

    // TODO: when fetching a snapshot from open meteo, try to use multiple coordinates (e.g. N,E,S,W, central - points
    //  and take the median



    public OpenMeteoResponse fetchWeatherSnapshot(double latitude, double longitude) {

        var response = WebClient.create(BASE_URL)
                .method(HttpMethod.GET)
                .uri(uriBuilder -> uriBuilder
                        .path(FORECAST_PATH)
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current_weather", "true")
                        .build())
                .retrieve()
                .bodyToMono(OpenMeteoResponse.class)
                .block();

        // Implementation for fetching weather snapshot
        return response;
    }

}
