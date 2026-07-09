package com.MAMA.Models;

import java.math.BigDecimal;

import com.MAMA.Helper.EnumCollections.PlanType;
import com.MAMA.Helper.EnumCollections.SubscriptionDuration;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SubscriptionPlans")

public class SubscriptionPlans {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	private PlanType planType;

	@Enumerated(EnumType.STRING)
	private SubscriptionDuration duration;
	private BigDecimal price;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public PlanType getPlanType() {
		return planType;
	}

	public void setPlanType(PlanType planType) {
		this.planType = planType;
	}

	public SubscriptionDuration getDuration() {
		return duration;
	}

	public void setDuration(SubscriptionDuration duration) {
		this.duration = duration;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

}
