from kafka import KafkaProducer
import json, time, requests
from datetime import datetime

producer = KafkaProducer(
    bootstrap_servers=['localhost:9092'],
    value_serializer=lambda x: json.dumps(x).encode('utf-8')
)

cities = {
    "London": {"lat": 51.5074, "lon": -0.1278},
    "New York": {"lat": 40.7128, "lon": -74.0060},
    "Tokyo": {"lat": 35.6762, "lon": 139.6503}
}

while True:
    for city, coords in cities.items():
        url = f"https://api.open-meteo.com/v1/forecast?latitude={coords['lat']}&longitude={coords['lon']}&current=temperature_2m,relative_humidity_2m,weather_code"
        response = requests.get(url).json()
        '''
            "latitude": 51.5,
            "longitude": -0.12,
            "current": {
                "time": "2025-10-16T14:30",
                "temperature_2m": 13.6,
                "relative_humidity_2m": 58,
                "weather_code": 0
        '''

        current = response['current']
        # Simple weather code mapping
        weather_states = {0: "Clear", 1: "Mostly Clear", 2: "Partly Cloudy", 3: "Cloudy", 61: "Rain", 71: "Snow"}
        
        message = {
            "city": city,
            "weather_state": weather_states.get(current['weather_code'], "Unknown"),
            "temp": current['temperature_2m'],
            "humidity": current['relative_humidity_2m'],
            "time": datetime.now().isoformat()[:19]
        }
        producer.send('weather-stream', value=message)
        print(f"Sent: {message}")
    time.sleep(30)  # every 30 seconds
