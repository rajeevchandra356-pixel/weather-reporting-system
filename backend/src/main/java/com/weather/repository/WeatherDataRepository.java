package com.weather.repository;

import com.weather.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    Optional<WeatherData> findTopByCityIgnoreCaseOrderByFetchedAtDesc(String city);

    List<WeatherData> findByCityIgnoreCaseAndFetchedAtAfterOrderByFetchedAtAsc(
            String city, LocalDateTime after);

    @Query("SELECT w FROM WeatherData w WHERE w.city = :city " +
           "AND w.fetchedAt = (SELECT MAX(w2.fetchedAt) FROM WeatherData w2 WHERE w2.city = :city)")
    Optional<WeatherData> findLatestByCity(@Param("city") String city);

    @Query("SELECT DISTINCT w.city FROM WeatherData w ORDER BY w.city")
    List<String> findDistinctCities();

    void deleteByCityAndFetchedAtBefore(String city, LocalDateTime before);
}
