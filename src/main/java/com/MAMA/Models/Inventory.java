package com.MAMA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "inventory")
public class Inventory {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String itemName;
	private Double quantity;
	private Double consumed;
	private Double balance;
	
	@ManyToOne
	@JoinColumn(columnDefinition = "vendor_id")
	@JsonIgnore
	private Vendor vendor;

	@JsonProperty("vendorId")
	public Long getVendorId() {
		return (vendor != null) ? vendor.getVendorId() : null;	
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public Double getQuantity() {
		return quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	public Double getConsumed() {
		return consumed;
	}

	public void setConsumed(Double consumed) {
		this.consumed = consumed;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public Vendor getVendor() {
		return vendor;
	}

	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}

	public Inventory(Long id, String itemName, Double quantity, Double consumed, Double balance, Vendor vendor) {
		super();
		this.id = id;
		this.itemName = itemName;
		this.quantity = quantity;
		this.consumed = consumed;
		this.balance = balance;
		this.vendor = vendor;
	}
	public Inventory() {
		super();
		// TODO Auto-generated constructor stub
	}

}
