
package com.hrmanagement.hr.service;

import com.hrmanagement.hr.entity.Location;
import com.hrmanagement.hr.exception.ResourceNotFoundException;
import com.hrmanagement.hr.repository.LocationRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LocationService {

    private final LocationRepository repository;

    public LocationService(LocationRepository repository) {
        this.repository = repository;
    }

    // Get all locations
    public List<Location> findAll() {
        return repository.findAll();
    }

    // Find location by ID
    public Location findById(BigDecimal id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Location", id));
    }

    // Add new location
    public Location create(Location entity) {
        return repository.save(entity);
    }

    // Update location
    public Location update(BigDecimal id, Location entity) {
        Location existing = findById(id);

        existing.setStreetAddress(entity.getStreetAddress());
        existing.setPostalCode(entity.getPostalCode());
        existing.setCity(entity.getCity());
        existing.setStateProvince(entity.getStateProvince());
        existing.setCountryId(entity.getCountryId());

        return repository.save(existing);
    }

    // Delete location
    public void delete(BigDecimal id) {
        Location existing = findById(id);
        repository.delete(existing);
    }
}
