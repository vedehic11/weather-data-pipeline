package com.example.consumer.repository;

import com.example.consumer.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {
    
    // Find weather data by city
    List<WeatherData> findByCity(String city);
    
    // Count records by city
    long countByCity(String city);
}