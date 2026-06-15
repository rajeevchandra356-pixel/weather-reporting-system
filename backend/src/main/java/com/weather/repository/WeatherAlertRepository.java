package com.weather.repository;

import com.weather.entity.WeatherAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WeatherAlertRepository extends JpaRepository<WeatherAlert, Long> {
    List<WeatherAlert> findByUserIdAndActiveTrue(Long userId);
    List<WeatherAlert> findByCityIgnoreCaseAndActiveTrue(String city);
}
