package io.github.amsource.travelintel.model;

import java.time.Instant;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class WeatherSnapshot {

    @Id
    @GeneratedValue
    private Long id;
    private Instant timestamp;
    @Embedded
    private Coordinates coordinates;
    private String city;
    private String country;
    private Double relativeHumidity;
    private Double temperatureInCelsius;
    private Double rainfallInMm;


    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Double getRelativeHumidity() {
        return relativeHumidity;
    }

    public void setRelativeHumidity(Double relativeHumidity) {
        this.relativeHumidity = relativeHumidity;
    }

    public Double getTemperatureInCelsius() {
        return temperatureInCelsius;
    }

    public void setTemperatureInCelsius(Double temperatureInCelsius) {
        this.temperatureInCelsius = temperatureInCelsius;
    }

    public Double getRainfallInMm() {
        return rainfallInMm;
    }

    public void setRainfallInMm(Double rainfallInMm) {
        this.rainfallInMm = rainfallInMm;
    }


    public WeatherSnapshot() {}

    public WeatherSnapshot(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    @Embeddable
    public static class Coordinates {
        private double latitude;
        private double longitude;

        public Coordinates() {}

        public Coordinates(Double latitude, Double longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }


        public Double getLatitude() {
            return latitude;
        }

        public void setLatitude(Double latitude) {
            this.latitude = latitude;
        }

        public Double getLongitude() {
            return longitude;
        }

        public void setLongitude(Double longitude) {
            this.longitude = longitude;
        }
    }
}
