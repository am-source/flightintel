package io.github.amsource.travelintel.client;

import java.util.List;

public class OpenMeteoResponse {

    private double latitude;
    private double longitude;
    private double generationtime_ms;
    private double utc_offset_seconds;
    private String timezone;
    private String timezone_abbreviation;
    private double elevation;
    private CurrentWeather current_weather;
    private Hourly hourly;
    private HourlyUnits hourly_units;

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getGenerationtime_ms() {
        return generationtime_ms;
    }

    public void setGenerationtime_ms(double generationtime_ms) {
        this.generationtime_ms = generationtime_ms;
    }

    public double getUtc_offset_seconds() {
        return utc_offset_seconds;
    }

    public void setUtc_offset_seconds(double utc_offset_seconds) {
        this.utc_offset_seconds = utc_offset_seconds;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getTimezone_abbreviation() {
        return timezone_abbreviation;
    }

    public void setTimezone_abbreviation(String timezone_abbreviation) {
        this.timezone_abbreviation = timezone_abbreviation;
    }

    public double getElevation() {
        return elevation;
    }

    public void setElevation(double elevation) {
        this.elevation = elevation;
    }

    public CurrentWeather getCurrent_weather() {
        return current_weather;
    }

    public void setCurrent_weather(CurrentWeather current_weather) {
        this.current_weather = current_weather;
    }

    public Hourly getHourly() {
        return hourly;
    }

    public void setHourly(Hourly hourly) {
        this.hourly = hourly;
    }

    public HourlyUnits getHourly_units() {
        return hourly_units;
    }

    public void setHourly_units(HourlyUnits hourly_units) {
        this.hourly_units = hourly_units;
    }

    public static class CurrentWeather {

        private double temperature;
        private double windspeed;
        private double winddirection;
        private int weathercode;
        private String time;

        public double getTemperature() {
            return temperature;
        }

        public void setTemperature(double temperature) {
            this.temperature = temperature;
        }

        public double getWindspeed() {
            return windspeed;
        }

        public void setWindspeed(double windspeed) {
            this.windspeed = windspeed;
        }

        public double getWinddirection() {
            return winddirection;
        }

        public void setWinddirection(double winddirection) {
            this.winddirection = winddirection;
        }

        public int getWeathercode() {
            return weathercode;
        }

        public void setWeathercode(int weathercode) {
            this.weathercode = weathercode;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }
    }

    public static class Hourly {

        private List<String> time;
        private List<Double> temperature_2m;
        private List<Double> relativehumidity_2m;
        private List<Double> rain;
        private List<Double> windspeed_10m;

        public List<String> getTime() {
            return time;
        }

        public void setTime(List<String> time) {
            this.time = time;
        }

        public List<Double> getTemperature_2m() {
            return temperature_2m;
        }

        public void setTemperature_2m(List<Double> temperature_2m) {
            this.temperature_2m = temperature_2m;
        }

        public List<Double> getRelativehumidity_2m() {
            return relativehumidity_2m;
        }

        public void setRelativehumidity_2m(List<Double> relativehumidity_2m) {
            this.relativehumidity_2m = relativehumidity_2m;
        }

        public List<Double> getRain() {
            return rain;
        }

        public void setRain(List<Double> rain) {
            this.rain = rain;
        }

        public List<Double> getWindspeed_10m() {
            return windspeed_10m;
        }

        public void setWindspeed_10m(List<Double> windspeed_10m) {
            this.windspeed_10m = windspeed_10m;
        }
    }

    public static class HourlyUnits {

        private String time;
        private String temperature_2m;
        private String relativehumidity_2m;
        private String rain;
        private String windspeed_10m;

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public String getTemperature_2m() {
            return temperature_2m;
        }

        public void setTemperature_2m(String temperature_2m) {
            this.temperature_2m = temperature_2m;
        }

        public String getRelativehumidity_2m() {
            return relativehumidity_2m;
        }

        public void setRelativehumidity_2m(String relativehumidity_2m) {
            this.relativehumidity_2m = relativehumidity_2m;
        }

        public String getRain() {
            return rain;
        }

        public void setRain(String rain) {
            this.rain = rain;
        }

        public String getWindspeed_10m() {
            return windspeed_10m;
        }

        public void setWindspeed_10m(String windspeed_10m) {
            this.windspeed_10m = windspeed_10m;
        }
    }
}