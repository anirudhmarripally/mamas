package com.MAMA.Paylods;

import java.time.LocalDate; 
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.MAMA.Helper.EnumCollections.AppType;
import com.MAMA.Helper.EnumCollections.CashStatus;
import com.MAMA.Helper.EnumCollections.OrderStatus;
import com.MAMA.Helper.EnumCollections.PaymentMethod;
import com.MAMA.Helper.EnumCollections.Services;
import com.MAMA.Helper.EnumCollections.WalletTypes;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class OrdersDto {
	private Long orderId;
	private Long userId;
	private Long vendorId;
	private String location;
	private String Service;
	private String pincode;
	private LocalDate date;
	private LocalTime time;
	private LocalDateTime orderDateAndTime = LocalDateTime.now();
	private Double grandTotal;
	private String couponCode;
	private Double discountAmount;
	private Double sgst;
	private Double cgst;
	private Double subTotal;
//	private Double payableAmount;
	private List<OrderListDto> order = new ArrayList<>();

	@Enumerated(EnumType.STRING)
	private PaymentMethod paymentMethod; // Wallet, Cash, Online
	@Enumerated(EnumType.STRING)
	private PaymentMethod remainingPaymentMethod; // If wallet used and not enough
	private Double walletUsed; // How much wallet amount used
	private String userName;
	private Double totalAmount;
	private Double serviceCharge;
	@Enumerated(EnumType.STRING)
	private WalletTypes walletTypes;
	private Double packingCharges;
	private Double deliveryCharges;
	private Double platformCharges;
	private Long people;
	private OrderStatus status;
	private Services orderService;
	private AppType  appType;
	
	private String transactionId;
	private String paymentStatus;
	
	private CashStatus cashStatus;
	
	private String feedback;
	
	private Integer ratings;
	
	private LocalDateTime ratedAt;
	
	
	public CashStatus getCashStatus() {
		return cashStatus;
	}

	public void setCashStatus(CashStatus cashStatus) {
		this.cashStatus = cashStatus;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public Services getOrderService() {
		return orderService;
	}

	public void setOrderService(Services orderService) {
		this.orderService = orderService;
	}

	public AppType getAppType() {
		return appType;
	}

	public void setAppType(AppType appType) {
		this.appType = appType;
	}

	public Long getPeople() {
		return people;
	}

	public void setPeople(Long people) {
		this.people = people;
	}

	public Double getPackingCharges() {
		return packingCharges;
	}

	public void setPackingCharges(Double packingCharges) {
		this.packingCharges = packingCharges;
	}

	public Double getDeliveryCharges() {
		return deliveryCharges;
	}

	public void setDeliveryCharges(Double deliveryCharges) {
		this.deliveryCharges = deliveryCharges;
	}

	public Double getPlatformCharges() {
		return platformCharges;
	}

	public void setPlatformCharges(Double platformCharges) {
		this.platformCharges = platformCharges;
	}

	public WalletTypes getWalletTypes() {
		return walletTypes;
	}

	public void setWalletTypes(WalletTypes walletTypes) {
		this.walletTypes = walletTypes;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getServiceCharge() {
		return serviceCharge;
	}

	public void setServiceCharge(Double serviceCharge) {
		this.serviceCharge = serviceCharge;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public PaymentMethod getRemainingPaymentMethod() {
		return remainingPaymentMethod;
	}

	public void setRemainingPaymentMethod(PaymentMethod remainingPaymentMethod) {
		this.remainingPaymentMethod = remainingPaymentMethod;
	}

	public Double getWalletUsed() {
		return walletUsed;
	}

	public void setWalletUsed(Double walletUsed) {
		this.walletUsed = walletUsed;
	}

	public List<OrderListDto> getOrder() {
		return order;
	}

	public void setOrder(List<OrderListDto> order) {
		this.order = order;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getService() {
		return Service;
	}

	public void setService(String service) {
		Service = service;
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

	public LocalDateTime getOrderDateAndTime() {
		return orderDateAndTime;
	}

	public void setOrderDateAndTime(LocalDateTime orderDateAndTime) {
		this.orderDateAndTime = orderDateAndTime;
	}

	public Double getGrandTotal() {
		return grandTotal;
	}

	public void setGrandTotal(Double grandTotal) {
		this.grandTotal = grandTotal;
	}

	public String getCouponCode() {
		return couponCode;
	}

	public void setCouponCode(String couponCode) {
		this.couponCode = couponCode;
	}

	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getSgst() {
		return sgst;
	}

	public void setSgst(Double sgst) {
		this.sgst = sgst;
	}

	public Double getCgst() {
		return cgst;
	}

	public void setCgst(Double cgst) {
		this.cgst = cgst;
	}

	public Double getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}

	public String getFeedback() {
		return feedback;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public Integer getRatings() {
		return ratings;
	}

	public void setRatings(Integer ratings) {
		this.ratings = ratings;
	}

	public LocalDateTime getRatedAt() {
		return ratedAt;
	}

	public void setRatedAt(LocalDateTime ratedAt) {
		this.ratedAt = ratedAt;
	}
	
	
}
