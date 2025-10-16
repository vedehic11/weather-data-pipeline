package com.example.consumer.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "weather_data")
public class WeatherData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String city;
    
    @JsonProperty("weather_state")
    @Column(name = "weather_state")
    private String weatherState;
    
    private Double temp;
    private Integer humidity;
    private String time;
    
    // Default constructor
    public WeatherData() {
    }
    
    // Constructor with parameters
    public WeatherData(String city, String weatherState, Double temp, Integer humidity, String time) {
        this.city = city;
        this.weatherState = weatherState;
        this.temp = temp;
        this.humidity = humidity;
        this.time = time;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getWeatherState() {
        return weatherState;
    }
    
    public void setWeatherState(String weatherState) {
        this.weatherState = weatherState;
    }
    
    public Double getTemp() {
        return temp;
    }
    
    public void setTemp(Double temp) {
        this.temp = temp;
    }
    
    public Integer getHumidity() {
        return humidity;
    }
    
    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }
    
    public String getTime() {
        return time;
    }
    
    public void setTime(String time) {
        this.time = time;
    }
    
    @Override
    public String toString() {
        return "WeatherData{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", weatherState='" + weatherState + '\'' +
                ", temp=" + temp +
                ", humidity=" + humidity +
                ", time='" + time + '\'' +
                '}';
    }
}