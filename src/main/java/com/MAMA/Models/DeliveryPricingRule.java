package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.AppliesTo;
import com.MAMA.Helper.EnumCollections.ConditionType;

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
@Table(name = "delivery_pricing_rules")
public class DeliveryPricingRule {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ruleId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id")
    private DeliveryPartner partner;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zone_id")
    private DeliveryZone zone;
    
    @Column(nullable = false)
    private String ruleName;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ConditionType conditionType;
    
    private Double minValue;
    private Double maxValue;
    
    @Column(nullable = false)
    private Double price;
    
    private Boolean isActive = true;
    
    @Enumerated(EnumType.STRING)
    private AppliesTo appliesTo = AppliesTo.ALL;

	public Long getRuleId() {
		return ruleId;
	}

	public void setRuleId(Long ruleId) {
		this.ruleId = ruleId;
	}

	public DeliveryPartner getPartner() {
		return partner;
	}

	public void setPartner(DeliveryPartner partner) {
		this.partner = partner;
	}

	public DeliveryZone getZone() {
		return zone;
	}

	public void setZone(DeliveryZone zone) {
		this.zone = zone;
	}

	public String getRuleName() {
		return ruleName;
	}

	public void setRuleName(String ruleName) {
		this.ruleName = ruleName;
	}

	public ConditionType getConditionType() {
		return conditionType;
	}

	public void setConditionType(ConditionType conditionType) {
		this.conditionType = conditionType;
	}

	public Double getMinValue() {
		return minValue;
	}

	public void setMinValue(Double minValue) {
		this.minValue = minValue;
	}

	public Double getMaxValue() {
		return maxValue;
	}

	public void setMaxValue(Double maxValue) {
		this.maxValue = maxValue;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public AppliesTo getAppliesTo() {
		return appliesTo;
	}

	public void setAppliesTo(AppliesTo appliesTo) {
		this.appliesTo = appliesTo;
	}

	public DeliveryPricingRule(Long ruleId, DeliveryPartner partner, DeliveryZone zone, String ruleName,
			ConditionType conditionType, Double minValue, Double maxValue, Double price, Boolean isActive,
			AppliesTo appliesTo) {
		super();
		this.ruleId = ruleId;
		this.partner = partner;
		this.zone = zone;
		this.ruleName = ruleName;
		this.conditionType = conditionType;
		this.minValue = minValue;
		this.maxValue = maxValue;
		this.price = price;
		this.isActive = isActive;
		this.appliesTo = appliesTo;
	}

	public DeliveryPricingRule() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
