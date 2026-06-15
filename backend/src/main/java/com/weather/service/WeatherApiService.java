package com.weather.service;

import com.weather.dto.*;
import com.weather.entity.WeatherData;
import com.weather.repository.WeatherDataRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.*;
import com.fasterxml.jackson.databind.*;
import java.time.*;
import java.util.*;

@Service

public class WeatherApiService {
    private static final Logger log = LoggerFactory.getLogger(WeatherApiService.class);


    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.base-url}")
    private String baseUrl;

    @Autowired
    private WeatherDataRepository weatherDataRepository;

    @Autowired
    private RestTemplate restTemplate;

    public WeatherResponse fetchCurrentWeather(String city) {
        try {
            String url = String.format("%s/weather?q=%s&appid=%s&units=metric", baseUrl, city, apiKey);
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            WeatherData data = mapToWeatherData(response);
            weatherDataRepository.save(data);
            return mapToWeatherResponse(data);
        } catch (HttpClientErrorException e) {
            log.error("City not found: {}", city);
            throw new RuntimeException("City not found: " + city);
        } catch (Exception e) {
            log.error("Error fetching weather for {}: {}", city, e.getMessage());
            // Fall back to cached data
            return weatherDataRepository.findTopByCityIgnoreCaseOrderByFetchedAtDesc(city)
                    .map(this::mapToWeatherResponse)
                    .orElseThrow(() -> new RuntimeException("Weather data unavailable for: " + city));
        }
    }

    public ForecastResponse fetchForecast(String city) {
        try {
            String url = String.format("%s/forecast?q=%s&appid=%s&units=metric&cnt=40", baseUrl, city, apiKey);
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            return mapToForecastResponse(city, response);
        } catch (Exception e) {
            log.error("Error fetching forecast for {}: {}", city, e.getMessage());
            throw new RuntimeException("Forecast data unavailable for: " + city);
        }
    }

    @SuppressWarnings("unchecked")
    private WeatherData mapToWeatherData(Map<String, Object> response) {
        Map<String, Object> main = (Map<String, Object>) response.get("main");
        Map<String, Object> wind = (Map<String, Object>) response.get("wind");
        Map<String, Object> coord = (Map<String, Object>) response.get("coord");
        Map<String, Object> sys = (Map<String, Object>) response.get("sys");
        List<Map<String, Object>> weatherList = (List<Map<String, Object>>) response.get("weather");
        Map<String, Object> weatherInfo = weatherList.get(0);

        return WeatherData.builder()
                .city((String) response.get("name"))
                .country((String) sys.get("country"))
                .temperature(toDouble(main.get("temp")))
                .feelsLike(toDouble(main.get("feels_like")))
                .humidity(toInt(main.get("humidity")))
                .pressure(toInt(main.get("pressure")))
                .windSpeed(toDouble(wind.get("speed")))
                .windDirection(wind.containsKey("deg") ? toInt(wind.get("deg")) : 0)
                .description((String) weatherInfo.get("description"))
                .icon((String) weatherInfo.get("icon"))
                .visibility(response.containsKey("visibility") ? toInt(response.get("visibility")) : 10000)
                .latitude(toDouble(coord.get("lat")))
                .longitude(toDouble(coord.get("lon")))
                .fetchedAt(LocalDateTime.now())
                .build();
    }

    @SuppressWarnings("unchecked")
    private ForecastResponse mapToForecastResponse(String city, Map<String, Object> response) {
        Map<String, Object> cityInfo = (Map<String, Object>) response.get("city");
        Map<String, Object> coord = (Map<String, Object>) cityInfo.get("coord");
        List<Map<String, Object>> list = (List<Map<String, Object>>) response.get("list");

        Map<LocalDate, List<Map<String, Object>>> byDay = new LinkedHashMap<>();
        for (Map<String, Object> item : list) {
            long dt = toLong(item.get("dt"));
            LocalDate date = Instant.ofEpochSecond(dt)
                    .atZone(ZoneId.systemDefault()).toLocalDate();
            byDay.computeIfAbsent(date, k -> new ArrayList<>()).add(item);
        }

        List<ForecastResponse.DailyForecast> forecasts = new ArrayList<>();
        byDay.entrySet().stream().limit(7).forEach(entry -> {
            List<Map<String, Object>> dayItems = entry.getValue();
            double minTemp = dayItems.stream()
                    .mapToDouble(i -> toDouble(((Map<?,?>) i.get("main")).get("temp_min")))
                    .min().orElse(0);
            double maxTemp = dayItems.stream()
                    .mapToDouble(i -> toDouble(((Map<?,?>) i.get("main")).get("temp_max")))
                    .max().orElse(0);
            double avgTemp = dayItems.stream()
                    .mapToDouble(i -> toDouble(((Map<?,?>) i.get("main")).get("temp")))
                    .average().orElse(0);
            int humidity = (int) dayItems.stream()
                    .mapToInt(i -> toInt(((Map<?,?>) i.get("main")).get("humidity")))
                    .average().orElse(0);
            double windSpeed = dayItems.stream()
                    .mapToDouble(i -> toDouble(((Map<?,?>) i.get("wind")).get("speed")))
                    .average().orElse(0);
            Map<String, Object> midWeather = (Map<String, Object>)
                    ((List<?>) dayItems.get(dayItems.size() / 2).get("weather")).get(0);
            String icon = (String) midWeather.get("icon");
            String desc = (String) midWeather.get("description");

            forecasts.add(ForecastResponse.DailyForecast.builder()
                    .date(entry.getKey())
                    .minTemp(Math.round(minTemp * 10.0) / 10.0)
                    .maxTemp(Math.round(maxTemp * 10.0) / 10.0)
                    .avgTemp(Math.round(avgTemp * 10.0) / 10.0)
                    .humidity(humidity)
                    .windSpeed(Math.round(windSpeed * 10.0) / 10.0)
                    .description(desc)
                    .icon(icon)
                    .iconUrl("https://openweathermap.org/img/wn/" + icon + "@2x.png")
                    .build());
        });

        return ForecastResponse.builder()
                .city((String) cityInfo.get("name"))
                .country((String) cityInfo.get("country"))
                .forecasts(forecasts)
                .build();
    }

    public WeatherResponse mapToWeatherResponse(WeatherData data) {
        return WeatherResponse.builder()
                .id(data.getId())
                .city(data.getCity())
                .country(data.getCountry())
                .temperature(data.getTemperature())
                .feelsLike(data.getFeelsLike())
                .humidity(data.getHumidity())
                .windSpeed(data.getWindSpeed())
                .windDirection(data.getWindDirection())
                .description(data.getDescription())
                .icon(data.getIcon())
                .iconUrl("https://openweathermap.org/img/wn/" + data.getIcon() + "@2x.png")
                .pressure(data.getPressure())
                .visibility(data.getVisibility())
                .latitude(data.getLatitude())
                .longitude(data.getLongitude())
                .fetchedAt(data.getFetchedAt())
                .build();
    }

    private Double toDouble(Object val) {
        if (val instanceof Number) return ((Number) val).doubleValue();
        return 0.0;
    }

    private Integer toInt(Object val) {
        if (val instanceof Number) return ((Number) val).intValue();
        return 0;
    }

    private Long toLong(Object val) {
        if (val instanceof Number) return ((Number) val).longValue();
        return 0L;
    }
}
