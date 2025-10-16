package com.example.consumer.controller;

import com.example.consumer.entity.WeatherData;
import com.example.consumer.repository.WeatherDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherDataController {
    
    @Autowired
    private WeatherDataRepository weatherDataRepository;
    
    @GetMapping("/all")
    public List<WeatherData> getAllWeatherData() {
        return weatherDataRepository.findAll();
    }
    
    @GetMapping("/city/{city}")
    public List<WeatherData> getWeatherByCity(@PathVariable String city) {
        return weatherDataRepository.findByCity(city);
    }
    
    @GetMapping("/count")
    public long getTotalCount() {
        return weatherDataRepository.count();
    }
    
    @GetMapping("/count/{city}")
    public long getCountByCity(@PathVariable String city) {
        return weatherDataRepository.countByCity(city);
    }
}