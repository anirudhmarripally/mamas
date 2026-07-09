package com.MAMA.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
public class FoodItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String foodName;
	private Long foodQuantity;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "catering_id", nullable = false)
	@JsonBackReference
	private Catering catering;

	// Constructors
	public FoodItem() {
	}

	public FoodItem(String foodName, Long foodQuantity) {
		this.foodName = foodName;
		this.foodQuantity = foodQuantity;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public String getFoodName() {
		return foodName;
	}

	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}

	public Long getFoodQuantity() {
		return foodQuantity;
	}

	public void setFoodQuantity(Long foodQuantity) {
		this.foodQuantity = foodQuantity;
	}

	public Catering getCatering() {
		return catering;
	}

	public void setCatering(Catering catering) {
		this.catering = catering;
	}
}
