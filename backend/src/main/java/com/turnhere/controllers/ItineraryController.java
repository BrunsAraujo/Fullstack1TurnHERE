package com.turnhere.controllers;

import com.turnhere.dto.ItineraryRequest;
import com.turnhere.dto.ItineraryResponse;
import com.turnhere.service.ItineraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/itineraries")
@CrossOrigin(origins = "http://localhost:3000")
public class ItineraryController {

    private final ItineraryService itineraryService;

    public ItineraryController(ItineraryService itineraryService) {
        this.itineraryService = itineraryService;
    }

    @GetMapping
    public ResponseEntity<List<ItineraryResponse>> getAll(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long cityId) {

        return ResponseEntity.ok(itineraryService.getAllItineraries(userId, cityId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItineraryResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(itineraryService.getItinerary(id));
    }

    @PostMapping
    public ResponseEntity<ItineraryResponse> create(@RequestBody ItineraryRequest request) {
        return ResponseEntity.ok(itineraryService.createItinerary(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItineraryResponse> update(@PathVariable Long id,
                                                    @RequestBody ItineraryRequest request) {
        return ResponseEntity.ok(itineraryService.updateItinerary(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itineraryService.deleteItinerary(id);
        return ResponseEntity.noContent().build();
    }
}