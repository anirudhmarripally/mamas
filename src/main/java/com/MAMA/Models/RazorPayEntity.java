package com.MAMA.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "RazorpayEntity")
public class RazorPayEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long razorpayId;
	private Double amount;
	private String currency;
	private String receipt;
	private String notes;
	private Long orderId;
	public Long getRazorpayId() {
		return razorpayId;
	}
	public void setRazorpayId(Long razorpayId) {
		this.razorpayId = razorpayId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getReceipt() {
		return receipt;
	}
	public void setReceipt(String receipt) {
		this.receipt = receipt;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public RazorPayEntity(Long razorpayId, Double amount, String currency, String receipt, String notes, Long orderId) {
		super();
		this.razorpayId = razorpayId;
		this.amount = amount;
		this.currency = currency;
		this.receipt = receipt;
		this.notes = notes;
		this.orderId = orderId;
	}
	public RazorPayEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}

