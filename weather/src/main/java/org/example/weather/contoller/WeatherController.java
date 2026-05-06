package org.example.weather.contoller;

import org.example.weather.entity.Weather;
import org.example.weather.service.WeatherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public ResponseEntity<Iterable<Weather>> getAllWeather() {
        return ResponseEntity.ok(weatherService.getAllWeather());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Weather> getWeatherById(@PathVariable Integer id) {
        return weatherService.getWeatherById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/coords")
    public ResponseEntity<Weather> getWeatherByCoords(
            @RequestParam Double lat,
            @RequestParam Double lon) {
        return weatherService.getWeatherByCoords(lat, lon)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Weather> createWeather(@RequestBody Weather weather) {
        return ResponseEntity.status(HttpStatus.CREATED).body(weatherService.createWeather(weather));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Weather> updateWeather(@PathVariable Integer id, @RequestBody Weather weather) {
        return weatherService.updateWeather(id, weather)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWeather(@PathVariable Integer id) {
        if (weatherService.deleteWeather(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}