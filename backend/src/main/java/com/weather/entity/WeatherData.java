package com.weather.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_data", indexes = {
    @Index(name = "idx_city_fetched", columnList = "city, fetched_at")
})
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String country;

    @Column(nullable = false)
    private Double temperature;

    @Column(name = "feels_like")
    private Double feelsLike;

    @Column(nullable = false)
    private Integer humidity;

    @Column(nullable = false)
    private Double windSpeed;

    @Column(name = "wind_direction")
    private Integer windDirection;

    @Column(nullable = false, length = 100)
    private String description;

    @Column(length = 50)
    private String icon;

    @Column(nullable = false)
    private Integer pressure;

    @Column(nullable = false)
    private Integer visibility;

    @Column(name = "fetched_at", nullable = false)
    private LocalDateTime fetchedAt;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    public WeatherData() {}

    private WeatherData(Builder b) {
        this.city = b.city; this.country = b.country;
        this.temperature = b.temperature; this.feelsLike = b.feelsLike;
        this.humidity = b.humidity; this.windSpeed = b.windSpeed;
        this.windDirection = b.windDirection; this.description = b.description;
        this.icon = b.icon; this.pressure = b.pressure;
        this.visibility = b.visibility; this.fetchedAt = b.fetchedAt;
        this.latitude = b.latitude; this.longitude = b.longitude;
    }

    public Long getId() { return id; }
    public String getCity() { return city; }
    public String getCountry() { return country; }
    public Double getTemperature() { return temperature; }
    public Double getFeelsLike() { return feelsLike; }
    public Integer getHumidity() { return humidity; }
    public Double getWindSpeed() { return windSpeed; }
    public Integer getWindDirection() { return windDirection; }
    public String getDescription() { return description; }
    public String getIcon() { return icon; }
    public Integer getPressure() { return pressure; }
    public Integer getVisibility() { return visibility; }
    public LocalDateTime getFetchedAt() { return fetchedAt; }
    public Double getLatitude() { return latitude; }
    public Double getLongitude() { return longitude; }

    public void setCity(String v) { this.city = v; }
    public void setFetchedAt(LocalDateTime v) { this.fetchedAt = v; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private String city, country, description, icon;
        private Double temperature, feelsLike, windSpeed, latitude, longitude;
        private Integer humidity, windDirection, pressure, visibility;
        private LocalDateTime fetchedAt;
        public Builder city(String v) { this.city = v; return this; }
        public Builder country(String v) { this.country = v; return this; }
        public Builder temperature(Double v) { this.temperature = v; return this; }
        public Builder feelsLike(Double v) { this.feelsLike = v; return this; }
        public Builder humidity(Integer v) { this.humidity = v; return this; }
        public Builder windSpeed(Double v) { this.windSpeed = v; return this; }
        public Builder windDirection(Integer v) { this.windDirection = v; return this; }
        public Builder description(String v) { this.description = v; return this; }
        public Builder icon(String v) { this.icon = v; return this; }
        public Builder pressure(Integer v) { this.pressure = v; return this; }
        public Builder visibility(Integer v) { this.visibility = v; return this; }
        public Builder fetchedAt(LocalDateTime v) { this.fetchedAt = v; return this; }
        public Builder latitude(Double v) { this.latitude = v; return this; }
        public Builder longitude(Double v) { this.longitude = v; return this; }
        public WeatherData build() { return new WeatherData(this); }
    }
}
