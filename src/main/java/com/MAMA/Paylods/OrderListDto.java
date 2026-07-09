package com.MAMA.Paylods;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.Lob;

public class OrderListDto {

//	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
//	private Long dishId;
	private Double price;
	private Integer quantity;
	private Double totalPrice;
	private String dishName;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] dishImage;

	
//	public Long getDishId() {
//		return dishId;
//	}
//
//	public void setDishId(Long dishId) {
//		this.dishId = dishId;
//	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getTotalPrice() {
		return totalPrice;
	}

	

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public String getDishName() {
		return dishName;
	}

	public void setDishName(String dishName) {
		this.dishName = dishName;
	}

	public byte[] getDishImage() {
		return dishImage;
	}

	public void setDishImage(byte[] dishImage) {
		this.dishImage = dishImage;
	}

}
