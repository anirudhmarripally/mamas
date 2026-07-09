package com.MAMA.Paylods;

import com.MAMA.Helper.EnumCollections.StockStatus;
import com.MAMA.Helper.EnumCollections.Tag;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.Lob;

public class NewMenuDto {

	private long dishId;
	private Double price;
	private String subCategory;
	private Tag tag;
	private StockStatus stock;
//	private Long page;

	private Long categoryId;

	private String categoryName;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] image;

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public long getDishId() {
		return dishId;
	}

	public void setDishId(long dishId) {
		this.dishId = dishId;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getSubCategory() {
		return subCategory;
	}

	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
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

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

//	public Long getPage() {
//		return page;
//	}
//
//
//	public void setPage(Long page) {
//		this.page = page;
//	}

}
