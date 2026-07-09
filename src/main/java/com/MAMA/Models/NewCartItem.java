//package com.MAMA.Models;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "NewCartItem")
//public class NewCartItem {
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long itemId;
//	@ManyToOne
//	@JoinColumn(name = "new_cart_id", nullable = false)
//	@JsonIgnore
//	private NewCart cart;
//
////    @ManyToOne
////    @JoinColumn(name = "dish_id", nullable = false)
////    private Dish dish;
//
//	private Double price;
//	private String dishName;
//	private Long dishId;
//
//	private Integer quantity;
//	private Double totalPrice;
//
//	public Long getItemId() {
//		return itemId;
//	}
//
//	public void setItemId(Long itemId) {
//		this.itemId = itemId;
//	}
//
//	public Double getPrice() {
//		return price;
//	}
//
//	public void setPrice(Double price) {
//		this.price = price;
//	}
//
//	public String getDishName() {
//		return dishName;
//	}
//
//	public void setDishName(String dishName) {
//		this.dishName = dishName;
//	}
//
//	public Long getDishId() {
//		return dishId;
//	}
//
//	public void setDishId(Long dishId) {
//		this.dishId = dishId;
//	}
//
//	public NewCart getCart() {
//		return cart;
//	}
//
//	public void setCart(NewCart cart) {
//		this.cart = cart;
//	}
//
//	public Integer getQuantity() {
//		return quantity;
//	}
//
//	public void setQuantity(Integer quantity) {
//		this.quantity = quantity;
//	}
//
//	public Double getTotalPrice() {
//		return totalPrice;
//	}
//
//	public void setTotalPrice(Double totalPrice) {
//		this.totalPrice = totalPrice;
//	}
//
//	public NewCartItem(Long itemId, NewCart cart, Double price, String dishName, Long dishId, Integer quantity,
//			Double totalPrice) {
//		super();
//		this.itemId = itemId;
//		this.cart = cart;
//		this.price = price;
//		this.dishName = dishName;
//		this.dishId = dishId;
//		this.quantity = quantity;
//		this.totalPrice = totalPrice;
//	}
//
//	public NewCartItem() {
//	}
//}
