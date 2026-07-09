//package com.MAMA.Models;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.ArrayList;
//import java.util.List;
//
//import com.MAMA.Helper.EnumCollections.Services;
//
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.OneToMany;
//import jakarta.persistence.Table;
//
//@Entity
//@Table
//public class NewCart {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long newCartId;
//
//	@OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
//	private List<NewCartItem> cartItems = new ArrayList<>();
//	private Long userId;
//
//	private boolean active = true;
//
//	private Services service;
//	private LocalDate serviceDate;
//	private LocalTime serviceTime;
//	private Long members;
//
//	public Services getService() {
//		return service;
//	}
//
//	public void setService(Services service) {
//		this.service = service;
//	}
//
//	public LocalDate getServiceDate() {
//		return serviceDate;
//	}
//
//	public void setServiceDate(LocalDate serviceDate) {
//		this.serviceDate = serviceDate;
//	}
//
//	public LocalTime getServiceTime() {
//		return serviceTime;
//	}
//
//	public void setServiceTime(LocalTime serviceTime) {
//		this.serviceTime = serviceTime;
//	}
//
//	public Long getMembers() {
//		return members;
//	}
//
//	public void setMembers(Long members) {
//		this.members = members;
//	}
//
//	public boolean isActive() {
//		return active;
//	}
//
//	public void setActive(boolean active) {
//		this.active = active;
//	}
//
//	public Long getNewCartId() {
//		return newCartId;
//	}
//
//	public void setNewCartId(Long newCartId) {
//		this.newCartId = newCartId;
//	}
//
//	public List<NewCartItem> getCartItems() {
//		return cartItems;
//	}
//
//	public void setCartItems(List<NewCartItem> cartItems) {
//		this.cartItems = cartItems;
//	}
//
//	public Long getUserId() {
//		return userId;
//	}
//
//	public void setUserId(Long userId) {
//		this.userId = userId;
//	}
//
//	public NewCart() {
//	}
//
//}
