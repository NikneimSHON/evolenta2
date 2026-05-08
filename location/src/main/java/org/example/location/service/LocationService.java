package org.example.location.service;

import org.example.location.entity.Location;
import org.example.location.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LocationService {
    /*

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public Iterable<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Optional<Location> getLocationById(Integer id) {
        return locationRepository.findById(id);
    }

    public Optional<Location> getLocationByPersonId(Integer personId) {
        return locationRepository.findByPersonId(personId);
    }

    public Location createLocation(Location location) {
        location.setId(null);
        return locationRepository.save(location);
    }

    public Optional<Location> updateLocation(Integer id, Location location) {
        return locationRepository.findById(id).map(existing -> {
            existing.setCity(location.getCity());
            existing.setCountry(location.getCountry());
            existing.setLatitude(location.getLatitude());
            existing.setLongitude(location.getLongitude());
            existing.setPersonId(location.getPersonId());
            return locationRepository.save(existing);
        });
    }

    public boolean deleteLocation(Integer id) {
        if (!locationRepository.existsById(id)) {
            return false;
        }
        locationRepository.deleteById(id);
        return true;
    }

     */
}
