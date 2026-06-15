package com.weather.scheduler;

import com.weather.dto.WeatherResponse;
import com.weather.repository.WeatherDataRepository;
import com.weather.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class WeatherScheduler {
    private static final Logger log = LoggerFactory.getLogger(WeatherScheduler.class);


    @Autowired private WeatherDataRepository weatherDataRepository;
    @Autowired private WeatherApiService weatherApiService;
    @Autowired private AlertService alertService;

    // Default cities to auto-refresh every 30 minutes
    private static final List<String> DEFAULT_CITIES = List.of(
            "Hyderabad", "Mumbai", "Delhi", "Bangalore", "Chennai",
            "London", "New York", "Tokyo", "Paris", "Sydney"
    );

    @Scheduled(cron = "${weather.scheduler.cron}")
    public void refreshWeatherData() {
        log.info("Starting scheduled weather data refresh...");
        int successCount = 0;

        // Refresh default cities
        for (String city : DEFAULT_CITIES) {
            try {
                WeatherResponse weather = weatherApiService.fetchCurrentWeather(city);
                alertService.checkAlerts(city, weather);
                successCount++;
                Thread.sleep(300); // Rate limiting
            } catch (Exception e) {
                log.error("Failed to refresh weather for {}: {}", city, e.getMessage());
            }
        }

        // Refresh cities tracked by users
        List<String> trackedCities = weatherDataRepository.findDistinctCities();
        for (String city : trackedCities) {
            if (!DEFAULT_CITIES.contains(city)) {
                try {
                    WeatherResponse weather = weatherApiService.fetchCurrentWeather(city);
                    alertService.checkAlerts(city, weather);
                    successCount++;
                    Thread.sleep(300);
                } catch (Exception e) {
                    log.error("Failed to refresh weather for {}: {}", city, e.getMessage());
                }
            }
        }

        log.info("Weather refresh complete. {}/{} cities updated.",
                successCount, DEFAULT_CITIES.size() + trackedCities.size());
    }
}
