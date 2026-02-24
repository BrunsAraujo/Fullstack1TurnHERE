package com.turnhere.service;

import com.turnhere.dto.FeedbackRequest;
import com.turnhere.dto.FeedbackResponse;
import com.turnhere.models.Feedback;
import com.turnhere.models.Itinerary;
import com.turnhere.models.User;
import com.turnhere.repository.FeedbackRepository;
import com.turnhere.repository.ItineraryRepository;
import com.turnhere.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;
    private final ItineraryRepository itineraryRepository;

    public FeedbackService(FeedbackRepository feedbackRepository,
                           UserRepository userRepository,
                           ItineraryRepository itineraryRepository) {
        this.feedbackRepository = feedbackRepository;
        this.userRepository = userRepository;
        this.itineraryRepository = itineraryRepository;
    }

    public List<FeedbackResponse> getByItinerary(Long itineraryId) {
        return feedbackRepository.findByItineraryId(itineraryId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public FeedbackResponse create(FeedbackRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Itinerary itinerary = itineraryRepository.findById(request.getItineraryId())
                .orElseThrow(() -> new RuntimeException("Itinerary not found"));

        Feedback feedback = new Feedback();
        feedback.setRating(request.getRating());
        feedback.setComment(request.getComment());
        feedback.setUser(user);
        feedback.setItinerary(itinerary);

        return toResponse(feedbackRepository.save(feedback));
    }

    public FeedbackResponse update(Long id, FeedbackRequest request) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        feedback.setRating(request.getRating());
        feedback.setComment(request.getComment());

        return toResponse(feedbackRepository.save(feedback));
    }

    public void delete(Long id) {
        if (!feedbackRepository.existsById(id)) {
            throw new RuntimeException("Feedback not found");
        }
        feedbackRepository.deleteById(id);
    }

    private FeedbackResponse toResponse(Feedback feedback) {
        FeedbackResponse res = new FeedbackResponse();

        res.setId(feedback.getId());
        res.setRating(feedback.getRating());
        res.setComment(feedback.getComment());
        res.setCreatedAt(feedback.getCreatedAt());

        res.setUserId(feedback.getUser().getId());
        res.setUserName(feedback.getUser().getName());

        res.setItineraryId(feedback.getItinerary().getId());
        res.setItineraryTitle(feedback.getItinerary().getTitle());

        return res;
    }
}