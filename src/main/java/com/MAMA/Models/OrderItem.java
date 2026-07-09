//package com.MAMA.Models;
//
//import jakarta.persistence.Entity;
//
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "orderItem")
//public class OrderItem {
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//	@ManyToOne
//	@JoinColumn(name = "order_id")
//	private Order order;
////   @ManyToOne
////   @JoinColumn(name = "dish_id")
////   private Dish dish;
//	private Double price;
//	private String dishDishName;
//	private int quantity;
//	private Double dishDishPrice;
//
//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//	public Order getOrder() {
//		return order;
//	}
//
//	public void setOrder(Order order) {
//		this.order = order;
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
//	public String getDishDishName() {
//		return dishDishName;
//	}
//
//	public void setDishDishName(String dishDishName) {
//		this.dishDishName = dishDishName;
//	}
//
//	public int getQuantity() {
//		return quantity;
//	}
//
//	public void setQuantity(int quantity) {
//		this.quantity = quantity;
//	}
//
//	public Double getDishDishPrice() {
//		return dishDishPrice;
//	}
//
//	public void setDishDishPrice(Double dishDishPrice) {
//		this.dishDishPrice = dishDishPrice;
//	}
//
//	public OrderItem(Long id, Order order, Double price, String dishDishName, int quantity, Double dishDishPrice) {
//		super();
//		this.id = id;
//		this.order = order;
//		this.price = price;
//		this.dishDishName = dishDishName;
//		this.quantity = quantity;
//		this.dishDishPrice = dishDishPrice;
//	}
//
//	public OrderItem() {
//	}
//
//}
