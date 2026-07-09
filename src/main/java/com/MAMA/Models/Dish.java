package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.MenuStatus;
import com.MAMA.Helper.EnumCollections.StockStatus;
import com.MAMA.Helper.EnumCollections.Tag;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "Dishes")
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

public class Dish {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long dishId;
	private Double price;
	private String dishName;
	private Tag tag;
	private StockStatus stock;
	private Long parentId;
	private MenuStatus menuStatus;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] dishImage;

	private String description;
	private Long stockQuantity;
	private Long consumedQuantity;
	private Long balanceQuantity;

	@Transient // Not stored in the database
	private Double effectivePrice;
	
	@ManyToOne
	@JoinColumn(name = "vendor_id")
	@JsonIgnore
	private Vendor vendor;
	
	
	@JsonProperty("vendorId")
	public Long getVendorId() {
		return (vendor != null) ? vendor.getVendorId() : null;	
	}
	
	public Vendor getVendor() {
		return vendor;
	}

	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}

	public Long getConsumedQuantity() {
		return consumedQuantity;
	}

	public void setConsumedQuantity(Long consumedQuantity) {
		this.consumedQuantity = consumedQuantity;
	}

	public Long getBalanceQuantity() {
		return balanceQuantity;
	}

	public void setBalanceQuantity(Long balanceQuantity) {
		this.balanceQuantity = balanceQuantity;
	}


	public Long getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(Long stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public Double getEffectivePrice() {
		return effectivePrice != null ? effectivePrice : price;
	}

	public void setEffectivePrice(Double effectivePrice) {
		this.effectivePrice = effectivePrice;
	}

	public Long getDishId() {
		return dishId;
	}

	public void setDishId(Long dishId) {
		this.dishId = dishId;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getDishName() {
		return dishName;
	}

	public void setDishName(String dishName) {
		this.dishName = dishName;
	}

	public Tag getTag() {
		return tag;
	}

	public void setTag(Tag tag) {
		this.tag = tag;
	}


	public StockStatus getStock() {
		return stock;
	}

	public void setStock(StockStatus stock) {
		this.stock = stock;
	}

	public MenuStatus getMenuStatus() {
		return menuStatus;
	}

	public void setMenuStatus(MenuStatus menuStatus) {
		this.menuStatus = menuStatus;
	}

	public Long getParentId() {
		return parentId;
	}

	public void setParentId(Long parentId) {
		this.parentId = parentId;
	}

	public byte[] getDishImage() {
		return dishImage;
	}

	public void setDishImage(byte[] dishImage) {
		this.dishImage = dishImage;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	
	public Dish(Long dishId, Double price, String dishName, Tag tag, StockStatus stock, Long parentId,
			MenuStatus menuStatus, byte[] dishImage, String description, Long stockQuantity, Long consumedQuantity,
			Long balanceQuantity, Double effectivePrice, Vendor vendor) {
		super();
		this.dishId = dishId;
		this.price = price;
		this.dishName = dishName;
		this.tag = tag;
		this.stock = stock;
		this.parentId = parentId;
		this.menuStatus = menuStatus;
		this.dishImage = dishImage;
		this.description = description;
		this.stockQuantity = stockQuantity;
		this.consumedQuantity = consumedQuantity;
		this.balanceQuantity = balanceQuantity;
		this.effectivePrice = effectivePrice;
		this.vendor = vendor;
	}

	public Dish() {
	}

//	public Long getVendorId() {
//		// TODO Auto-generated method stub
//		return null;
//	}

}
