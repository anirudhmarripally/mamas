package com.MAMA.Models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.MAMA.Helper.EnumCollections.PaymentMethod;
import com.MAMA.Helper.EnumCollections.PaymentStatus;
import com.MAMA.Helper.EnumCollections.Services;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "CheckOut")

public class Checkout {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long userId;
	private String Location;
	private String service;
	private String pincode;
	private LocalDate date;
	private LocalTime time;
	@OneToMany(mappedBy = "checkout", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<CartCheckOutListEntity> checkout = new ArrayList<>();
	private LocalDateTime checkoutDateAndTime = LocalDateTime.now();
//	private Double subTotal;
//	private Double platformFee;
//	private Double cgst;
//	private Double sgst;
//	private Double discountAmount;
//	private Double grandTotal;
//	private PaymentStatus paymentStatus;
//	private PaymentMethod paymentMethod;
//	private String couponCode;

//	public String getCouponCode() {
//		return couponCode;
//	}
//
//	public void setCouponCode(String couponCode) {
//		this.couponCode = couponCode;
//	}

//	public Double getSubTotal() {
//		return subTotal;
//	}
//
//	public void setSubTotal(Double subTotal) {
//		this.subTotal = subTotal;
//	}
//
//	public Double getPlatformFee() {
//		return platformFee;
//	}
//
//	public void setPlatformFee(Double platformFee) {
//		this.platformFee = platformFee;
//	}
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
//	public Double getDiscountAmount() {
//		return discountAmount;
//	}
//
//	public void setDiscountAmount(Double discountAmount) {
//		this.discountAmount = discountAmount;
//	}
//
//	public Double getGrandTotal() {
//		return grandTotal;
//	}
//
//	public void setGrandTotal(Double grandTotal) {
//		this.grandTotal = grandTotal;
//	}

//	public PaymentStatus getPaymentStatus() {
//		return paymentStatus;
//	}
//
//	public void setPaymentStatus(PaymentStatus paymentStatus) {
//		this.paymentStatus = paymentStatus;
//	}
//
//	public PaymentMethod getPaymentMethod() {
//		return paymentMethod;
//	}
//
//	public void setPaymentMethod(PaymentMethod paymentMethod) {
//		this.paymentMethod = paymentMethod;
//	}

	public LocalDateTime getCheckoutDateAndTime() {
		return checkoutDateAndTime;
	}

	public void setCheckoutDateAndTime(LocalDateTime checkoutDateAndTime) {
		this.checkoutDateAndTime = checkoutDateAndTime;
	}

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

	public String getLocation() {
		return Location;
	}

	public void setLocation(String location) {
		Location = location;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public List<CartCheckOutListEntity> getCheckout() {
		return checkout;
	}

	public void setCheckout(List<CartCheckOutListEntity> checkout) {
		this.checkout = checkout;
	}

}
