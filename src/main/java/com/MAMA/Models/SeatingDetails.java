package com.MAMA.Models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "seating_details")
public class SeatingDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long userId;
	private Long seatingId;
	private LocalDateTime bookingTime;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getSeatingId() {
		return seatingId;
	}
	public void setSeatingId(Long seatingId) {
		this.seatingId = seatingId;
	}
	public LocalDateTime getBookingTime() {
		return bookingTime;
	}
	public void setBookingTime(LocalDateTime bookingTime) {
		this.bookingTime = bookingTime;
	}
	public SeatingDetails(Long id, Long userId, Long seatingId, LocalDateTime bookingTime) {
		super();
		this.id = id;
		this.userId = userId;
		this.seatingId = seatingId;
		this.bookingTime = bookingTime;
	}
	public SeatingDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
