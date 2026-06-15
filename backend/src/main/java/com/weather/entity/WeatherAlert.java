package com.weather.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_alerts")
public class WeatherAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String city;

    @Enumerated(EnumType.STRING)
    @Column(name = "alert_type", nullable = false)
    private AlertType alertType;

    @Column(name = "threshold_value", nullable = false)
    private Double thresholdValue;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); active = true; }

    public enum AlertType { TEMPERATURE_ABOVE, TEMPERATURE_BELOW, HUMIDITY_ABOVE, WIND_SPEED_ABOVE }

    public WeatherAlert() {}

    private WeatherAlert(Builder b) {
        this.user = b.user; this.city = b.city;
        this.alertType = b.alertType; this.thresholdValue = b.thresholdValue;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getCity() { return city; }
    public AlertType getAlertType() { return alertType; }
    public Double getThresholdValue() { return thresholdValue; }
    public boolean isActive() { return active; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setActive(boolean active) { this.active = active; }
    public void setUser(User user) { this.user = user; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private User user; private String city;
        private AlertType alertType; private Double thresholdValue;
        public Builder user(User v) { this.user = v; return this; }
        public Builder city(String v) { this.city = v; return this; }
        public Builder alertType(AlertType v) { this.alertType = v; return this; }
        public Builder thresholdValue(Double v) { this.thresholdValue = v; return this; }
        public WeatherAlert build() { return new WeatherAlert(this); }
    }
}
