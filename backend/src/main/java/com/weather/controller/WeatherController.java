package com.weather.controller;

import com.weather.dto.*;
import com.weather.entity.WeatherData;
import com.weather.repository.WeatherDataRepository;
import com.weather.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired private WeatherApiService weatherApiService;
    @Autowired private WeatherDataRepository weatherDataRepository;
    @Autowired private AlertService alertService;

    @GetMapping("/current/{city}")
    public ResponseEntity<ApiResponse<WeatherResponse>> getCurrentWeather(@PathVariable String city) {
        WeatherResponse response = weatherApiService.fetchCurrentWeather(city);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<WeatherResponse>> searchWeather(@RequestParam String city) {
        WeatherResponse response = weatherApiService.fetchCurrentWeather(city);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/forecast/{city}")
    public ResponseEntity<ApiResponse<ForecastResponse>> getForecast(@PathVariable String city) {
        ForecastResponse response = weatherApiService.fetchForecast(city);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/history/{city}")
    public ResponseEntity<ApiResponse<List<WeatherResponse>>> getHistory(
            @PathVariable String city,
            @RequestParam(defaultValue = "24") int hours) {
        LocalDateTime since = LocalDateTime.now().minusHours(hours);
        List<WeatherResponse> history = weatherDataRepository
                .findByCityIgnoreCaseAndFetchedAtAfterOrderByFetchedAtAsc(city, since)
                .stream()
                .map(weatherApiService::mapToWeatherResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(history));
    }

    @GetMapping("/cities")
    public ResponseEntity<ApiResponse<List<String>>> getTrackedCities() {
        return ResponseEntity.ok(ApiResponse.success(weatherDataRepository.findDistinctCities()));
    }

    @GetMapping("/favorites")
    public ResponseEntity<ApiResponse<List<WeatherResponse>>> getFavoriteWeather(
            @AuthenticationPrincipal UserDetails userDetails) {
        // Fetch weather for favorite locations of the logged-in user
        List<WeatherResponse> result = weatherDataRepository.findDistinctCities()
                .stream().limit(10)
                .map(city -> weatherApiService.fetchCurrentWeather(city))
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}
