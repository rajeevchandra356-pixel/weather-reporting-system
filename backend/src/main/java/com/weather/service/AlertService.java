package com.weather.service;

import com.weather.dto.*;
import com.weather.entity.*;
import com.weather.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlertService {
    private static final Logger log = LoggerFactory.getLogger(AlertService.class);


    @Autowired private WeatherAlertRepository alertRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private WeatherApiService weatherApiService;

    public WeatherAlert createAlert(String username, AlertRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        WeatherAlert alert = WeatherAlert.builder()
                .user(user)
                .city(request.getCity())
                .alertType(request.getAlertType())
                .thresholdValue(request.getThresholdValue())
                .build();

        return alertRepository.save(alert);
    }

    public List<WeatherAlert> getUserAlerts(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return alertRepository.findByUserIdAndActiveTrue(user.getId());
    }

    public void deleteAlert(Long alertId, String username) {
        WeatherAlert alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new RuntimeException("Alert not found"));
        if (!alert.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized");
        }
        alert.setActive(false);
        alertRepository.save(alert);
    }

    public void checkAlerts(String city, WeatherResponse weather) {
        List<WeatherAlert> alerts = alertRepository.findByCityIgnoreCaseAndActiveTrue(city);
        for (WeatherAlert alert : alerts) {
            boolean triggered = switch (alert.getAlertType()) {
                case TEMPERATURE_ABOVE -> weather.getTemperature() > alert.getThresholdValue();
                case TEMPERATURE_BELOW -> weather.getTemperature() < alert.getThresholdValue();
                case HUMIDITY_ABOVE -> weather.getHumidity() > alert.getThresholdValue();
                case WIND_SPEED_ABOVE -> weather.getWindSpeed() > alert.getThresholdValue();
            };
            if (triggered) {
                log.warn("ALERT TRIGGERED for user {} in {}: {} threshold {}",
                        alert.getUser().getUsername(), city, alert.getAlertType(), alert.getThresholdValue());
                // In production: send email/push notification here
            }
        }
    }
}
