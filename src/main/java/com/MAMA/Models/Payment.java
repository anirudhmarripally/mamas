package com.MAMA.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.MAMA.Helper.EnumCollections.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import com.subm.model.SubscriptionPlan;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "payments")
public class Payment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_enquiry_id") // DB column
    private VendorEnquiry vendorEnquiry;
    @ManyToOne
    @JoinColumn(name = "subscription_plan_id", nullable = false)
    private SubscriptionPlan subscriptionPlan;

    private BigDecimal amount;
    private LocalDateTime paymentDate;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private String transactionId;
    
	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}






	public SubscriptionPlan getSubscriptionPlan() {
		return subscriptionPlan;
	}

	public void setSubscriptionPlan(SubscriptionPlan subscriptionPlan) {
		this.subscriptionPlan = subscriptionPlan;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}

	public PaymentStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentStatus status) {
		this.status = status;
	}
    
    
	

	public Payment(Long id, VendorEnquiry vendorEnquiry, SubscriptionPlan subscriptionPlan, BigDecimal amount,
			LocalDateTime paymentDate, PaymentStatus status, String transactionId) {
		super();
		this.id = id;
		this.vendorEnquiry = vendorEnquiry;
		this.subscriptionPlan = subscriptionPlan;
		this.amount = amount;
		this.paymentDate = paymentDate;
		this.status = status;
		this.transactionId = transactionId;
	}

	public VendorEnquiry getVendorEnquiry() {
		return vendorEnquiry;
	}

	public void setVendorEnquiry(VendorEnquiry vendorEnquiry) {
		this.vendorEnquiry = vendorEnquiry;
	}

	public Payment() {}
}
