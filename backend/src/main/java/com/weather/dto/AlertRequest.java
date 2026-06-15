package com.weather.dto;

import com.weather.entity.WeatherAlert;
import jakarta.validation.constraints.*;

public class AlertRequest {
    @NotBlank private String city;
    @NotNull private WeatherAlert.AlertType alertType;
    @NotNull private Double thresholdValue;

    public AlertRequest() {}
    public String getCity() { return city; }
    public WeatherAlert.AlertType getAlertType() { return alertType; }
    public Double getThresholdValue() { return thresholdValue; }
    public void setCity(String v) { this.city = v; }
    public void setAlertType(WeatherAlert.AlertType v) { this.alertType = v; }
    public void setThresholdValue(Double v) { this.thresholdValue = v; }
}
