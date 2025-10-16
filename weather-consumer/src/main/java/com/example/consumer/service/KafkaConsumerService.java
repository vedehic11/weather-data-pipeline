package com.example.consumer.service;

import com.example.consumer.entity.WeatherData;
import com.example.consumer.repository.WeatherDataRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    
    @Autowired
    private WeatherDataRepository repository;
    
    private final ObjectMapper mapper = new ObjectMapper();

    @KafkaListener(topics = "weather-stream", groupId = "weather-group")
    public void consume(String message) {
        try {
            System.out.println(message);
            
            // Parse JSON to WeatherData object
            WeatherData weather = mapper.readValue(message, WeatherData.class);
            
            // Save to database
            repository.save(weather);
            
        } catch (Exception e) {
            System.err.println("[ERROR] Error processing message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}