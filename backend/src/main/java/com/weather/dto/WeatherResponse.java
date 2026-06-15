package com.weather.dto;

import java.time.LocalDateTime;

public class WeatherResponse {
    private Long id; private String city, country, description, icon, iconUrl;
    private Double temperature, feelsLike, windSpeed, latitude, longitude;
    private Integer humidity, windDirection, pressure, visibility;
    private LocalDateTime fetchedAt;

    public WeatherResponse() {}

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public String getCity() { return city; } public void setCity(String v) { this.city = v; }
    public String getCountry() { return country; } public void setCountry(String v) { this.country = v; }
    public String getDescription() { return description; } public void setDescription(String v) { this.description = v; }
    public String getIcon() { return icon; } public void setIcon(String v) { this.icon = v; }
    public String getIconUrl() { return iconUrl; } public void setIconUrl(String v) { this.iconUrl = v; }
    public Double getTemperature() { return temperature; } public void setTemperature(Double v) { this.temperature = v; }
    public Double getFeelsLike() { return feelsLike; } public void setFeelsLike(Double v) { this.feelsLike = v; }
    public Double getWindSpeed() { return windSpeed; } public void setWindSpeed(Double v) { this.windSpeed = v; }
    public Double getLatitude() { return latitude; } public void setLatitude(Double v) { this.latitude = v; }
    public Double getLongitude() { return longitude; } public void setLongitude(Double v) { this.longitude = v; }
    public Integer getHumidity() { return humidity; } public void setHumidity(Integer v) { this.humidity = v; }
    public Integer getWindDirection() { return windDirection; } public void setWindDirection(Integer v) { this.windDirection = v; }
    public Integer getPressure() { return pressure; } public void setPressure(Integer v) { this.pressure = v; }
    public Integer getVisibility() { return visibility; } public void setVisibility(Integer v) { this.visibility = v; }
    public LocalDateTime getFetchedAt() { return fetchedAt; } public void setFetchedAt(LocalDateTime v) { this.fetchedAt = v; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final WeatherResponse r = new WeatherResponse();
        public Builder id(Long v) { r.id=v; return this; }
        public Builder city(String v) { r.city=v; return this; }
        public Builder country(String v) { r.country=v; return this; }
        public Builder description(String v) { r.description=v; return this; }
        public Builder icon(String v) { r.icon=v; return this; }
        public Builder iconUrl(String v) { r.iconUrl=v; return this; }
        public Builder temperature(Double v) { r.temperature=v; return this; }
        public Builder feelsLike(Double v) { r.feelsLike=v; return this; }
        public Builder windSpeed(Double v) { r.windSpeed=v; return this; }
        public Builder windDirection(Integer v) { r.windDirection=v; return this; }
        public Builder humidity(Integer v) { r.humidity=v; return this; }
        public Builder pressure(Integer v) { r.pressure=v; return this; }
        public Builder visibility(Integer v) { r.visibility=v; return this; }
        public Builder latitude(Double v) { r.latitude=v; return this; }
        public Builder longitude(Double v) { r.longitude=v; return this; }
        public Builder fetchedAt(LocalDateTime v) { r.fetchedAt=v; return this; }
        public WeatherResponse build() { return r; }
    }
}
