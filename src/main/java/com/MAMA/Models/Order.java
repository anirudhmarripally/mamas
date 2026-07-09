//package com.MAMA.Models;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import com.MAMA.Helper.EnumCollections.OrderStatus;
//
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.Entity;
//import jakarta.persistence.EnumType;
//import jakarta.persistence.Enumerated;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.OneToMany;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "orders")
//public class Order {
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
//	private List<OrderItem> items; // List of items in the order
//	private double totalPrice;
//	private Long userId;
//	private LocalDateTime orderDate;
//	@Enumerated(EnumType.STRING)
//	private OrderStatus status;
//	private Double cgst;
//	private Double sgst;
//	private String couponCode;
//
//	public Double getCgst() {
//		return cgst;
//	}
//
//	public void setCgst(Double cgst) {
//		this.cgst = cgst;
//	}
//
//	public Double getSgst() {
//		return sgst;
//	}
//
//	public void setSgst(Double sgst) {
//		this.sgst = sgst;
//	}
//
//	public String getCouponCode() {
//		return couponCode;
//	}
//
//	public void setCouponCode(String couponCode) {
//		this.couponCode = couponCode;
//	}
//
//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//	public List<OrderItem> getItems() {
//		return items;
//	}
//
//	public void setItems(List<OrderItem> items) {
//		this.items = items;
//	}
//
//	public double getTotalPrice() {
//		return totalPrice;
//	}
//
//	public void setTotalPrice(double totalPrice) {
//		this.totalPrice = totalPrice;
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
//	public LocalDateTime getOrderDate() {
//		return orderDate;
//	}
//
//	public void setOrderDate(LocalDateTime orderDate) {
//		this.orderDate = orderDate;
//	}
//
//	public OrderStatus getStatus() {
//		return status;
//	}
//
//	public void setStatus(OrderStatus status) {
//		this.status = status;
//	}
//
//	public Order(Long id, List<OrderItem> items, double totalPrice, Long userId, LocalDateTime orderDate,
//			OrderStatus status, Double cgst, Double sgst, String couponCode) {
//		super();
//		this.id = id;
//		this.items = items;
//		this.totalPrice = totalPrice;
//		this.userId = userId;
//		this.orderDate = orderDate;
//		this.status = status;
//		this.cgst = cgst;
//		this.sgst = sgst;
//		this.couponCode = couponCode;
//	}
//
//	public Order() {
//	}
//}
