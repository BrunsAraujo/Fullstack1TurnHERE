package com.turnhere.dto;

public class FeedbackRequest {

    private int rating;
    private String comment;
    private Long userId;        // ← REQUIRED
    private Long itineraryId;   // ← REQUIRED

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Long getUserId() {        // ← REQUIRED
        return userId;
    }

    public void setUserId(Long userId) {  // ← REQUIRED
        this.userId = userId;
    }

    public Long getItineraryId() {        // ← REQUIRED
        return itineraryId;
    }

    public void setItineraryId(Long itineraryId) {  // ← REQUIRED
        this.itineraryId = itineraryId;
    }
}