package com.turnhere.service;

import com.turnhere.models.Attraction;
import com.turnhere.models.City;
import com.turnhere.repository.AttractionRepository;
import com.turnhere.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttractionService {

    private final AttractionRepository attractionRepository;
    private final CityRepository cityRepository;

    public AttractionService(AttractionRepository attractionRepository,
                             CityRepository cityRepository) {
        this.attractionRepository = attractionRepository;
        this.cityRepository = cityRepository;
    }

    public List<Attraction> getByCity(Long cityId) {
        return attractionRepository.findByCityId(cityId);
    }

    public Attraction getById(Long id) {
        return attractionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attraction not found"));
    }

    public Attraction create(Attraction attraction) {
        City city = cityRepository.findById(attraction.getCity().getId())
                .orElseThrow(() -> new RuntimeException("City not found"));

        attraction.setCity(city);
        return attractionRepository.save(attraction);
    }

    public Attraction update(Long id, Attraction updated) {
        Attraction attraction = getById(id);

        attraction.setName(updated.getName());
        attraction.setType(updated.getType());
        attraction.setDescription(updated.getDescription());
        attraction.setAddress(updated.getAddress());

        if (updated.getCity() != null) {
            City city = cityRepository.findById(updated.getCity().getId())
                    .orElseThrow(() -> new RuntimeException("City not found"));
            attraction.setCity(city);
        }

        return attractionRepository.save(attraction);
    }

    public void delete(Long id) {
        if (!attractionRepository.existsById(id)) {
            throw new RuntimeException("Attraction not found");
        }
        attractionRepository.deleteById(id);
    }
}