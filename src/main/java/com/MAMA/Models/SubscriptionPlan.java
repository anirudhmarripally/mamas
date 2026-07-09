package com.MAMA.Models;

import java.util.HashSet;
import java.util.Set;

import com.MAMA.Helper.EnumCollections.BusinessModule;
import com.MAMA.Helper.EnumCollections.PlanType;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "subscription_plan")
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private PlanType planType;   
    private Double price;      
    private int days;
    private String description;
    @ElementCollection(targetClass = BusinessModule.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
      name = "business_modules",
      joinColumns = @JoinColumn(name = "id")
    )
    @Column(name = "module")
    private Set<BusinessModule> businessModules = new HashSet<>();
    
   
	public Set<BusinessModule> getBusinessModules() {
		return businessModules;
	}


	public void setBusinessModules(Set<BusinessModule> businessModules) {
		this.businessModules = businessModules;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public PlanType getPlanType() {
		return planType;
	}


	public void setPlanType(PlanType planType) {
		this.planType = planType;
	}


	public Double getPrice() {
		return price;
	}


	public void setPrice(Double price) {
		this.price = price;
	}


	


	public int getDays() {
		return days;
	}


	public void setDays(int days) {
		this.days = days;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	


	public SubscriptionPlan(Long id, String name, PlanType planType, Double price, int days, String description,
			Set<BusinessModule> businessModules) {
		super();
		this.id = id;
		this.name = name;
		this.planType = planType;
		this.price = price;
		this.days = days;
		this.description = description;
		this.businessModules = businessModules;
	}


	public SubscriptionPlan() {}

    
}
