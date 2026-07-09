//package com.MAMA.Models;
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
//@Table(name = "Biryani Table")
//
//public class Biryani {
//	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	
//	private int id;
//	private String description;
//	private double price;
//	private String title;
//	@Lob
//	@Basic(fetch = FetchType.LAZY)
//	@Column(columnDefinition = "LONGBLOB")
//	private byte[] biryaniImage;
//	
//	
//	
//	
//	public int getId() {
//		return id;
//	}
//	public void setId(int id) {
//		this.id = id;
//	}
//	public String getDescription() {
//		return description;
//	}
//	public void setDescription(String description) {
//		this.description = description;
//	}
//	public double getPrice() {
//		return price;
//	}
//	public void setPrice(double price) {
//		this.price = price;
//	}
//	public String getTitle() {
//		return title;
//	}
//	public void setTitle(String title) {
//		this.title = title;
//	}
//	public byte[] getBiryaniImage() {
//		return biryaniImage;
//	}
//	public void setBiryaniImage(byte[] biryaniImage) {
//		this.biryaniImage = biryaniImage;
//	}
//	
//	
//	
//
//}
