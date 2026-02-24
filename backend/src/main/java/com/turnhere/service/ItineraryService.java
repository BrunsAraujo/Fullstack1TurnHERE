package com.turnhere.service;

import com.turnhere.dto.ItineraryRequest;
import com.turnhere.dto.ItineraryResponse;
import com.turnhere.models.Attraction;
import com.turnhere.models.City;
import com.turnhere.models.Itinerary;
import com.turnhere.models.User;
import com.turnhere.repository.AttractionRepository;
import com.turnhere.repository.CityRepository;
import com.turnhere.repository.ItineraryRepository;
import com.turnhere.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItineraryService {

    private final ItineraryRepository itineraryRepository;
    private final UserRepository userRepository;
    private final CityRepository cityRepository;
    private final AttractionRepository attractionRepository;

    public ItineraryService(ItineraryRepository itineraryRepository,
                            UserRepository userRepository,
                            CityRepository cityRepository,
                            AttractionRepository attractionRepository) {
        this.itineraryRepository = itineraryRepository;
        this.userRepository = userRepository;
        this.cityRepository = cityRepository;
        this.attractionRepository = attractionRepository;
    }

    public List<ItineraryResponse> getAllItineraries(Long userId, Long cityId) {
        List<Itinerary> itineraries;

        if (userId != null) {
            itineraries = itineraryRepository.findByUserId(userId);
        } else if (cityId != null) {
            itineraries = itineraryRepository.findByCityId(cityId);
        } else {
            itineraries = itineraryRepository.findAll();
        }

        return itineraries.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ItineraryResponse getItinerary(Long id) {
        Itinerary itinerary = itineraryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Itinerary not found"));
        return toResponse(itinerary);
    }

    public ItineraryResponse createItinerary(ItineraryRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new RuntimeException("City not found"));

        List<Attraction> attractions = attractionRepository.findAllById(request.getAttractionIds());

        Itinerary itinerary = new Itinerary();
        itinerary.setTitle(request.getTitle());
        itinerary.setDescription(request.getDescription());
        itinerary.setUser(user);
        itinerary.setCity(city);
        itinerary.setAttractions(attractions);
        itinerary.setCreatedAt(LocalDateTime.now());

        return toResponse(itineraryRepository.save(itinerary));
    }

    public ItineraryResponse updateItinerary(Long id, ItineraryRequest request) {
        Itinerary itinerary = itineraryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Itinerary not found"));

        itinerary.setTitle(request.getTitle());
        itinerary.setDescription(request.getDescription());
        itinerary.setUpdatedAt(LocalDateTime.now());

        if (request.getCityId() != null) {
            City city = cityRepository.findById(request.getCityId())
                    .orElseThrow(() -> new RuntimeException("City not found"));
            itinerary.setCity(city);
        }

        if (request.getAttractionIds() != null) {
            List<Attraction> attractions = attractionRepository.findAllById(request.getAttractionIds());
            itinerary.setAttractions(attractions);
        }

        return toResponse(itineraryRepository.save(itinerary));
    }

    public void deleteItinerary(Long id) {
        if (!itineraryRepository.existsById(id)) {
            throw new RuntimeException("Itinerary not found");
        }
        itineraryRepository.deleteById(id);
    }

    private ItineraryResponse toResponse(Itinerary itinerary) {
        ItineraryResponse response = new ItineraryResponse();

        response.setId(itinerary.getId());
        response.setTitle(itinerary.getTitle());
        response.setDescription(itinerary.getDescription());
        response.setCreatedAt(itinerary.getCreatedAt());
        response.setUpdatedAt(itinerary.getUpdatedAt());

        response.setUserId(itinerary.getUser().getId());
        response.setUserName(itinerary.getUser().getName());

        response.setCityId(itinerary.getCity().getId());
        response.setCityName(itinerary.getCity().getName());

        List<ItineraryResponse.AttractionSummary> attractionSummaries =
                itinerary.getAttractions().stream().map(a -> {
                    ItineraryResponse.AttractionSummary s = new ItineraryResponse.AttractionSummary();
                    s.setId(a.getId());
                    s.setName(a.getName());
                    s.setType(a.getType().name());
                    return s;
                }).collect(Collectors.toList());

        response.setAttractions(attractionSummaries);

        return response;
    }
}