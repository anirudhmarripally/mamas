package com.MAMA.Paylods;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.MAMA.Helper.EnumCollections.Services;

public class CartCheckOutListDto {

	private List<CartCheckoutDto> checkout;
	private String Location;
	private String service;
	private String pincode;
	private LocalDate date;
	private LocalTime time;
//	private Double subTotal;
//	private Double platformFee;
//	private Double cgst;
//	private Double sgst;
//	private Double disountAmount;
//	private Double grandTotal;
//	private String couponCode;
	private Long userId;
	
	private Long id;

	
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

	public List<CartCheckoutDto> getCheckout() {
		return checkout;
	}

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
//	public Double getDisountAmount() {
//		return disountAmount;
//	}
//
//	public void setDisountAmount(Double disountAmount) {
//		this.disountAmount = disountAmount;
//	}
//
//	public Double getGrandTotal() {
//		return grandTotal;
//	}
//
//	public void setGrandTotal(Double grandTotal) {
//		this.grandTotal = grandTotal;
//	}

	public void setCheckout(List<CartCheckoutDto> checkout) {
		this.checkout = checkout;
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

}
