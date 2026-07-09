package com.MAMA.Models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_subscription")
public class VendorSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "vendor_enquiry_id", referencedColumnName = "vendorId")
    private VendorEnquiry vendorEnquiry;

    
    @ManyToOne
    @JoinColumn(name = "subscription_plan_id", nullable = false)
    private SubscriptionPlan subscriptionPlan;

    
    @OneToOne
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
    
    public boolean isActive() {
        return endDate != null && endDate.isAfter(LocalDateTime.now());
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(endDate);
    }
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}



	

	public VendorEnquiry getVendorEnquiry() {
		return vendorEnquiry;
	}

	public void setVendorEnquiry(VendorEnquiry vendorEnquiry) {
		this.vendorEnquiry = vendorEnquiry;
	}

	public SubscriptionPlan getSubscriptionPlan() {
		return subscriptionPlan;
	}

	public void setSubscriptionPlan(SubscriptionPlan subscriptionPlan) {
		this.subscriptionPlan = subscriptionPlan;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public LocalDateTime getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDateTime startDate) {
		this.startDate = startDate;
	}

	public LocalDateTime getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDateTime endDate) {
		this.endDate = endDate;
	}

	

	public VendorSubscription(Long id, VendorEnquiry vendorEnquiry, SubscriptionPlan subscriptionPlan, Payment payment,
			LocalDateTime startDate, LocalDateTime endDate) {
		super();
		this.id = id;
		this.vendorEnquiry = vendorEnquiry;
		this.subscriptionPlan = subscriptionPlan;
		this.payment = payment;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public VendorSubscription() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
