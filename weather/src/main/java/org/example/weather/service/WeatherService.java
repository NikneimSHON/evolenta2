package org.example.weather.service;

import org.example.weather.entity.Weather;
import org.example.weather.repository.WeatherRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WeatherService {

    private final WeatherRepository weatherRepository;

    public WeatherService(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    public Iterable<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }

    public Optional<Weather> getWeatherById(Integer id) {
        return weatherRepository.findById(id);
    }

    public Optional<Weather> getWeatherByCoords(Double latitude, Double longitude) {
        return weatherRepository.findByLatitudeAndLongitude(latitude, longitude);
    }

    public Weather createWeather(Weather weather) {
        weather.setId(null);
        return weatherRepository.save(weather);
    }

    public Optional<Weather> updateWeather(Integer id, Weather weather) {
        return weatherRepository.findById(id).map(existing -> {
            existing.setLatitude(weather.getLatitude());
            existing.setLongitude(weather.getLongitude());
            existing.setTemperature(weather.getTemperature());
            existing.setDescription(weather.getDescription());
            existing.setTime(weather.getTime());
            return weatherRepository.save(existing);
        });
    }

    public boolean deleteWeather(Integer id) {
        if (!weatherRepository.existsById(id)) {
            return false;
        }
        weatherRepository.deleteById(id);
        return true;
    }
}