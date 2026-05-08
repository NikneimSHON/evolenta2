package org.example.location.controller;

import org.example.location.entity.Location;
import org.example.location.entity.Weather;
import org.example.location.repository.LocationRepository;
import org.example.location.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private LocationRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${url.weather}")
    private String urlWeather;

    @GetMapping
    public ResponseEntity<List<Location>> getAllLocations() {
        return ResponseEntity.ok((List<Location>) repository.findAll());
    }

    @GetMapping(params = "name")
    public ResponseEntity<Location> getLocationByName(@RequestParam String name) {
        return repository.findByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Location> createLocation(@RequestBody Location location) {
        location.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(location));
    }

    @PutMapping(params = "name")
    public ResponseEntity<Location> updateLocation(
            @RequestParam String name,
            @RequestBody Location location) {
        return repository.findByName(name).map(existing -> {
            existing.setLatitude(location.getLatitude());
            existing.setLongitude(location.getLongitude());
            existing.setName(location.getName());
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @Transactional
    @DeleteMapping(params = "name")
    public ResponseEntity<Void> deleteLocation(@RequestParam String name) {
        if (!repository.existsByName(name)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteByName(name);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/weather")
    public ResponseEntity<
            Weather> getWeatherForLocation(@RequestParam String name) {
        return repository.findByName(name).map(location -> {
            String url = String.format("%s?lat=%s&lon=%s",
                    urlWeather, location.getLatitude(), location.getLongitude());
            Weather weather = restTemplate.getForObject(url, Weather.class);
            return ResponseEntity.ok(weather);
        }).orElse(ResponseEntity.notFound().build());
    }
}