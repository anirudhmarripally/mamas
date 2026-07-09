package com.MAMA.Models;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Catering {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDate date;
	private LocalTime time;
	private String mobileNumber;
	private String addressLine;
	private String city;
	private String state;
	private Long pincode;
	private Long userId;
	private boolean approved = false;
	@OneToMany(mappedBy = "catering", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<FoodItem> foodItems = new ArrayList<>();

	// Constructors
	public Catering() {
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getTime() {
		return time;
	}

	public void setTime(LocalTime time) {
		this.time = time;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getAddressLine() {
		return addressLine;
	}

	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Long getPincode() {
		return pincode;
	}

	public void setPincode(Long pincode) {
		this.pincode = pincode;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public List<FoodItem> getFoodItems() {
		return foodItems;
	}

	public void setFoodItems(List<FoodItem> foodItems) {
		// Ensure each food item is linked back to this Catering
		this.foodItems.clear();
		if (foodItems != null) {
			foodItems.forEach(item -> item.setCatering(this));
			this.foodItems.addAll(foodItems);
		}
	}

	// Helper method to add a single FoodItem
	public void addFoodItem(FoodItem foodItem) {
		foodItem.setCatering(this);
		this.foodItems.add(foodItem);
	}

	public boolean isApproved() {
		return approved;
	}

	public void setApproved(boolean approved) {
		this.approved = approved;
	}

}
