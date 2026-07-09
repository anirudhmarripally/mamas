package com.MAMA.Models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.MAMA.Helper.EnumCollections.AppType;
import com.MAMA.Helper.EnumCollections.CashStatus;
import com.MAMA.Helper.EnumCollections.OrderStatus;
import com.MAMA.Helper.EnumCollections.PaymentMethod;
import com.MAMA.Helper.EnumCollections.PaymentStatus;
import com.MAMA.Helper.EnumCollections.Services;
import com.MAMA.Helper.EnumCollections.WalletTypes;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "OrdersTable")

public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
	private OrderStatus status;
	private Services orderService;
	private AppType appType;
	private CashStatus cashStatus;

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

	@Enumerated(EnumType.STRING)
	private PaymentMethod paymentMethod;
	private String couponCode;

//	@Enumerated(EnumType.STRING)
	private String paymentStatus;

	private Double discountAmount;
	private Double sgst;
	private Double cgst;
//	private Double platformFee;
	private Double subTotal;
	private Double totalAmount;
	private Double serviceCharge;

	@Enumerated(EnumType.STRING)
	private PaymentMethod remainingPaymentMethod; // If wallet used and not enough
	private Double walletUsed; // How much wallet amount used
	@Enumerated(EnumType.STRING)
	private WalletTypes walletTypes;
	private Double packingCharges;
	private Double deliveryCharges;
	private Double platformCharges;
	private Long people;
	private String userName;

	private String feedback;

	private Integer ratings;

	private LocalDateTime ratedAt;
	private String transactionId;

	@OneToMany(mappedBy = "orders", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<OrderListEntity> order = new ArrayList<>();
	
	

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

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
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

	public Double getServiceCharge() {
		return serviceCharge;
	}

	public void setServiceCharge(Double serviceCharge) {
		this.serviceCharge = serviceCharge;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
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

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getCouponCode() {
		return couponCode;
	}

	public void setCouponCode(String couponCode) {
		this.couponCode = couponCode;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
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

	public List<OrderListEntity> getOrder() {
		return order;
	}

	public void setOrder(List<OrderListEntity> order) {
		this.order = order;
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

	

	public Orders(Long orderId, Long userId, Long vendorId, String location, String service, String pincode,
			LocalDate date, LocalTime time, LocalDateTime orderDateAndTime, Double grandTotal, OrderStatus status,
			Services orderService, AppType appType, CashStatus cashStatus, PaymentMethod paymentMethod,
			String couponCode, String paymentStatus, Double discountAmount, Double sgst, Double cgst, Double subTotal,
			Double totalAmount, Double serviceCharge, PaymentMethod remainingPaymentMethod, Double walletUsed,
			WalletTypes walletTypes, Double packingCharges, Double deliveryCharges, Double platformCharges, Long people,
			String userName, String feedback, Integer ratings, LocalDateTime ratedAt, String transactionId,
			List<OrderListEntity> order) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.vendorId = vendorId;
		this.location = location;
		Service = service;
		this.pincode = pincode;
		this.date = date;
		this.time = time;
		this.orderDateAndTime = orderDateAndTime;
		this.grandTotal = grandTotal;
		this.status = status;
		this.orderService = orderService;
		this.appType = appType;
		this.cashStatus = cashStatus;
		this.paymentMethod = paymentMethod;
		this.couponCode = couponCode;
		this.paymentStatus = paymentStatus;
		this.discountAmount = discountAmount;
		this.sgst = sgst;
		this.cgst = cgst;
		this.subTotal = subTotal;
		this.totalAmount = totalAmount;
		this.serviceCharge = serviceCharge;
		this.remainingPaymentMethod = remainingPaymentMethod;
		this.walletUsed = walletUsed;
		this.walletTypes = walletTypes;
		this.packingCharges = packingCharges;
		this.deliveryCharges = deliveryCharges;
		this.platformCharges = platformCharges;
		this.people = people;
		this.userName = userName;
		this.feedback = feedback;
		this.ratings = ratings;
		this.ratedAt = ratedAt;
		this.transactionId = transactionId;
		this.order = order;
	}

	public Orders() {
	}

}
