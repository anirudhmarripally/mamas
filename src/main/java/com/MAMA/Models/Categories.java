//package com.MAMA.Models;
//
//
//import com.MAMA.helper.EnumCollections.Tag;
//
//import jakarta.persistence.Basic;
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.FetchType;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Lob;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "Categories")
//
//public class Categories {
//	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	
//	private Long categoryId;
//	
//	@Column(unique = true)
//	private String categoryName;
//	
//	@Lob
//	@Basic(fetch = FetchType.LAZY)
//	@Column(columnDefinition = "LONGBLOB")
//	private byte[] image;
//	
//	private Tag tag;
//
//
//	
////	@OneToMany(mappedBy = "categories" , cascade = CascadeType.ALL , orphanRemoval = true)
//	
////	private List<Dish> dishes;
//	
//	public Tag getTag() {
//		return tag;
//	}
//
//	public void setTag(Tag tag) {
//		this.tag = tag;
//	}
//
//	public Long getCategoryId() {
//		return categoryId;
//	}
//
//	public void setCategoryId(Long categoryId) {
//		this.categoryId = categoryId;
//	}
//
//	public String getCategoryName() {
//		return categoryName;
//	}
//
//	public void setCategoryName(String categoryName) {
//		this.categoryName = categoryName;
//	}
//
//	public byte[] getImage() {
//		return image;
//	}
//
//	public void setImage(byte[] image) {
//		this.image = image;
//	}
//
//
//
////	public List<Dish> getDishes() {
////		return dishes;
////	}
////
////	public void setDishes(List<Dish> dishes) {
////		this.dishes = dishes;
////	}
//	
//	
//
//}
