package com.MAMA.Models;

import java.time.LocalTime;

import com.MAMA.Helper.EnumCollections.RestaurantStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_timings")
public class VendorTimings {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long vendorId;
	private String day;
	private RestaurantStatus restaurantStatus;
	
	private LocalTime startTime;
	private LocalTime LastTime;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getVendorId() {
		return vendorId;
	}
	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}
	public String getDay() {
		return day;
	}
	public void setDay(String day) {
		this.day = day;
	}
	public RestaurantStatus getRestaurantStatus() {
		return restaurantStatus;
	}
	public void setRestaurantStatus(RestaurantStatus restaurantStatus) {
		this.restaurantStatus = restaurantStatus;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}
	public LocalTime getLastTime() {
		return LastTime;
	}
	public void setLastTime(LocalTime lastTime) {
		LastTime = lastTime;
	}
	public VendorTimings(Long id, Long vendorId, String day, RestaurantStatus restaurantStatus, LocalTime startTime,
			LocalTime lastTime) {
		super();
		this.id = id;
		this.vendorId = vendorId;
		this.day = day;
		this.restaurantStatus = restaurantStatus;
		this.startTime = startTime;
		LastTime = lastTime;
	}
	public VendorTimings() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}

