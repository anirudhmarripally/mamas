package com.MAMA.Models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.MAMA.Helper.EnumCollections.PaymentStatus;

import jakarta.persistence.Column;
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
@Table(name = "partner_payments")
public class PartnerPayment {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    private DeliveryPartner partner;
    
    @Column(nullable = false)
    private LocalDate paymentPeriodStart;
    
    @Column(nullable = false)
    private LocalDate paymentPeriodEnd;
    
    @Column(nullable = false)
    private Double totalAmount;
    
    @Column(nullable = false)
    private Double commissionRate;
    
    @Column(nullable = false)
    private Double commissionAmount;
    
    private Double deductions = 0.0;
    
    @Column(nullable = false)
    private Double netAmount;
    
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;
    
    private String transactionReference;
    private LocalDateTime paymentDate;
    
    @CreationTimestamp
    private LocalDateTime createdAt;

	public Long getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(Long paymentId) {
		this.paymentId = paymentId;
	}

	public DeliveryPartner getPartner() {
		return partner;
	}

	public void setPartner(DeliveryPartner partner) {
		this.partner = partner;
	}

	public LocalDate getPaymentPeriodStart() {
		return paymentPeriodStart;
	}

	public void setPaymentPeriodStart(LocalDate paymentPeriodStart) {
		this.paymentPeriodStart = paymentPeriodStart;
	}

	public LocalDate getPaymentPeriodEnd() {
		return paymentPeriodEnd;
	}

	public void setPaymentPeriodEnd(LocalDate paymentPeriodEnd) {
		this.paymentPeriodEnd = paymentPeriodEnd;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getCommissionRate() {
		return commissionRate;
	}

	public void setCommissionRate(Double commissionRate) {
		this.commissionRate = commissionRate;
	}

	public Double getCommissionAmount() {
		return commissionAmount;
	}

	public void setCommissionAmount(Double commissionAmount) {
		this.commissionAmount = commissionAmount;
	}

	public Double getDeductions() {
		return deductions;
	}

	public void setDeductions(Double deductions) {
		this.deductions = deductions;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getTransactionReference() {
		return transactionReference;
	}

	public void setTransactionReference(String transactionReference) {
		this.transactionReference = transactionReference;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public PartnerPayment(Long paymentId, DeliveryPartner partner, LocalDate paymentPeriodStart,
			LocalDate paymentPeriodEnd, Double totalAmount, Double commissionRate, Double commissionAmount,
			Double deductions, Double netAmount, PaymentStatus paymentStatus, String transactionReference,
			LocalDateTime paymentDate, LocalDateTime createdAt) {
		super();
		this.paymentId = paymentId;
		this.partner = partner;
		this.paymentPeriodStart = paymentPeriodStart;
		this.paymentPeriodEnd = paymentPeriodEnd;
		this.totalAmount = totalAmount;
		this.commissionRate = commissionRate;
		this.commissionAmount = commissionAmount;
		this.deductions = deductions;
		this.netAmount = netAmount;
		this.paymentStatus = paymentStatus;
		this.transactionReference = transactionReference;
		this.paymentDate = paymentDate;
		this.createdAt = createdAt;
	}

	public PartnerPayment() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
