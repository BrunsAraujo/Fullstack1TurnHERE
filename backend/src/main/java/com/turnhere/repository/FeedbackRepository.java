package com.turnhere.repository;

import com.turnhere.models.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByItineraryId(Long itineraryId);

    List<Feedback> findByUserId(Long userId);
}