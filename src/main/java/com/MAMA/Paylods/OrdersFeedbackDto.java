package com.MAMA.Paylods;

import java.time.LocalDateTime;

public class OrdersFeedbackDto {

	private String feedback;
	
	private Integer ratings;
	
	private LocalDateTime ratedAt;

	public String getFeedback() {
		return feedback;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public Integer getRatings() {
		return ratings;
	}

	public void setRatings(Integer ratings) {
		this.ratings = ratings;
	}

	public LocalDateTime getRatedAt() {
		return ratedAt;
	}

	public void setRatedAt(LocalDateTime ratedAt) {
		this.ratedAt = ratedAt;
	}
	
	
}
