package com.turnhere.controllers;

import com.turnhere.models.Attraction;
import com.turnhere.repository.AttractionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.turnhere.models.Attraction;

import java.util.List;

@RestController
@RequestMapping("/api/attractions")
@CrossOrigin(origins = "http://localhost:3000")
public class AttractionController {

    private final AttractionRepository attractionRepository;

    public AttractionController(AttractionRepository attractionRepository) {
        this.attractionRepository = attractionRepository;
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<Attraction>> getByCity(@PathVariable Long cityId) {
        return ResponseEntity.ok(attractionRepository.findByCityId(cityId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Attraction> getById(@PathVariable Long id) {
        Attraction attraction = attractionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attraction not found"));
        return ResponseEntity.ok(attraction);

    }
}