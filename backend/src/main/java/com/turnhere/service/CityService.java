package com.turnhere.service;

import com.turnhere.models.City;
import com.turnhere.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public List<City> getAll() {
        return cityRepository.findAll();
    }

    public City getById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found"));
    }

    public City create(City city) {
        return cityRepository.save(city);
    }

    public City update(Long id, City updated) {
        City city = getById(id);

        city.setName(updated.getName());
        city.setState(updated.getState());
        city.setCountry(updated.getCountry());

        return cityRepository.save(city);
    }

    public void delete(Long id) {
        if (!cityRepository.existsById(id)) {
            throw new RuntimeException("City not found");
        }
        cityRepository.deleteById(id);
    }
}