package com.weather.dto;

import java.time.LocalDate;
import java.util.List;

public class ForecastResponse {
    private String city, country;
    private List<DailyForecast> forecasts;

    public ForecastResponse() {}
    public String getCity() { return city; } public void setCity(String v) { this.city = v; }
    public String getCountry() { return country; } public void setCountry(String v) { this.country = v; }
    public List<DailyForecast> getForecasts() { return forecasts; } public void setForecasts(List<DailyForecast> v) { this.forecasts = v; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final ForecastResponse r = new ForecastResponse();
        public Builder city(String v) { r.city=v; return this; }
        public Builder country(String v) { r.country=v; return this; }
        public Builder forecasts(List<DailyForecast> v) { r.forecasts=v; return this; }
        public ForecastResponse build() { return r; }
    }

    public static class DailyForecast {
        private LocalDate date;
        private Double minTemp, maxTemp, avgTemp, windSpeed;
        private Integer humidity;
        private String description, icon, iconUrl;

        public DailyForecast() {}
        public LocalDate getDate() { return date; } public void setDate(LocalDate v) { this.date = v; }
        public Double getMinTemp() { return minTemp; } public void setMinTemp(Double v) { this.minTemp = v; }
        public Double getMaxTemp() { return maxTemp; } public void setMaxTemp(Double v) { this.maxTemp = v; }
        public Double getAvgTemp() { return avgTemp; } public void setAvgTemp(Double v) { this.avgTemp = v; }
        public Double getWindSpeed() { return windSpeed; } public void setWindSpeed(Double v) { this.windSpeed = v; }
        public Integer getHumidity() { return humidity; } public void setHumidity(Integer v) { this.humidity = v; }
        public String getDescription() { return description; } public void setDescription(String v) { this.description = v; }
        public String getIcon() { return icon; } public void setIcon(String v) { this.icon = v; }
        public String getIconUrl() { return iconUrl; } public void setIconUrl(String v) { this.iconUrl = v; }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private final DailyForecast r = new DailyForecast();
            public Builder date(LocalDate v) { r.date=v; return this; }
            public Builder minTemp(Double v) { r.minTemp=v; return this; }
            public Builder maxTemp(Double v) { r.maxTemp=v; return this; }
            public Builder avgTemp(Double v) { r.avgTemp=v; return this; }
            public Builder windSpeed(Double v) { r.windSpeed=v; return this; }
            public Builder humidity(Integer v) { r.humidity=v; return this; }
            public Builder description(String v) { r.description=v; return this; }
            public Builder icon(String v) { r.icon=v; return this; }
            public Builder iconUrl(String v) { r.iconUrl=v; return this; }
            public DailyForecast build() { return r; }
        }
    }
}
