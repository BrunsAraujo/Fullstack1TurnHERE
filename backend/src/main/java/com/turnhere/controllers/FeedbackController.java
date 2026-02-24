package com.turnhere.controllers;

import com.turnhere.dto.FeedbackRequest;
import com.turnhere.dto.FeedbackResponse;
import com.turnhere.service.FeedbackService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "http://localhost:3000")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping("/itinerary/{itineraryId}")
    public ResponseEntity<List<FeedbackResponse>> getByItinerary(@PathVariable Long itineraryId) {
        return ResponseEntity.ok(feedbackService.getByItinerary(itineraryId));
    }

    @PostMapping
    public ResponseEntity<FeedbackResponse> create(@RequestBody FeedbackRequest request) {
        return ResponseEntity.ok(feedbackService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FeedbackResponse> update(@PathVariable Long id,
                                                   @RequestBody FeedbackRequest request) {
        return ResponseEntity.ok(feedbackService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        feedbackService.delete(id);
        return ResponseEntity.noContent().build();
    }
}