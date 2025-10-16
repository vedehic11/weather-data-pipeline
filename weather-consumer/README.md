# Weather Pipeline Spring Boot Consumer

A Spring Boot application that consumes weather data from Kafka and stores it in MySQL database.

## Features

- **Kafka Consumer**: Consumes weather data from `weather-stream` topic
- **Database Storage**: Stores weather data in MySQL using JPA/Hibernate
- **REST API**: Provides endpoints to query stored weather data
- **Logging**: Comprehensive logging with Logback configuration
- **Auto-Configuration**: Automatic database table creation

## Project Structure

```
weather-pipeline-springboot/
├── src/main/java/com/example/consumer/
│   ├── ConsumerApplication.java          # Main Spring Boot application
│   ├── KafkaConsumerService.java         # Kafka message consumer
│   ├── entity/WeatherData.java           # JPA entity for weather data
│   ├── repository/WeatherDataRepository.java # Spring Data JPA repository
│   └── controller/WeatherDataController.java # REST API controller
├── src/main/resources/
│   ├── application.properties            # Application configuration
│   └── logback-spring.xml               # Logging configuration
└── pom.xml                              # Maven dependencies
```

## Prerequisites

- Java 17+
- Maven 3.6+
- Running Kafka (localhost:9092)
- Running MySQL (localhost:3306)
- Database `weather_db` created in MySQL

## Configuration

The application is configured to connect to:
- **Kafka**: localhost:9092
- **MySQL**: localhost:3306/weather_db (username: root, password: password)

## Building and Running

1. **Build the application**:
   ```bash
   cd weather-pipeline-springboot
   mvn clean compile
   ```

2. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

3. **Alternative - Run as JAR**:
   ```bash
   mvn clean package
   java -jar target/weather-pipeline-springboot-1.0.0.jar
   ```

## Database Schema

The application automatically creates the following table:

```sql
CREATE TABLE weather_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    city VARCHAR(255) NOT NULL,
    weather_state VARCHAR(255),
    temp DOUBLE NOT NULL,
    humidity INT NOT NULL,
    recorded_time TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## REST API Endpoints

Once running, the following endpoints are available at `http://localhost:8080`:

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/weather/all` | GET | Get all weather data |
| `/api/weather/city/{city}` | GET | Get weather data for specific city |
| `/api/weather/latest` | GET | Get latest weather data for all cities |
| `/api/weather/latest/{city}` | GET | Get latest weather data for specific city |
| `/api/weather/recent?hours=1` | GET | Get weather data from last N hours |
| `/api/weather/count` | GET | Get total number of records |
| `/api/weather/count/{city}` | GET | Get number of records for specific city |

## Example Usage

1. **Start the weather producer** (Python script)
2. **Start this Spring Boot consumer**
3. **View consumed data**:
   ```bash
   curl http://localhost:8080/api/weather/latest
   curl http://localhost:8080/api/weather/city/London
   curl http://localhost:8080/api/weather/recent?hours=2
   ```

## Monitoring

- **Application logs**: Check console output or log files
- **Database**: Query `weather_data` table directly
- **Health check**: Application runs on port 8080

## Development

- **Hot reload**: Use `mvn spring-boot:run` for development
- **Database changes**: Modify `application.properties` for different DB settings
- **Kafka settings**: Update Kafka configuration in `application.properties`