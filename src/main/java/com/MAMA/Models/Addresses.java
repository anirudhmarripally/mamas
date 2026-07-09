package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.AddressCategory;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name = "UserAddresses")

public class Addresses {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long addressId;
	private String location;
	private String doorNumber;
	private String addressLine;
	private String landMark;
	private String city;
	private String state;
	private Integer pincode;
	private Long userId;
	@Enumerated(EnumType.STRING)
	private AddressCategory categoree;
//	@ManyToOne
//	@JoinColumn(name = "user_id",nullable = false)
//	private User user;

     
     
     
	
	public String getDoorNumber() {
		return doorNumber;
	}

	public void setDoorNumber(String doorNumber) {
		this.doorNumber = doorNumber;
	}


	public Long getAddressId() {
		return addressId;
	}

	public AddressCategory getCategoree() {
		return categoree;
	}

	public void setCategoree(AddressCategory categoree) {
		this.categoree = categoree;
	}

	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getAddressLine() {
		return addressLine;
	}

	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
	}

	public String getLandMark() {
		return landMark;
	}

	public void setLandMark(String landMark) {
		this.landMark = landMark;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Integer getPincode() {
		return pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	

	public Addresses(Long addressId, String location,String doorNumber, String addressLine, String landMark, String city, String state,
			Integer pincode, Long userId, AddressCategory categoree) {
		super();
		this.addressId = addressId;
		this.doorNumber = doorNumber;
		this.location = location;
		this.addressLine = addressLine;
		this.landMark = landMark;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.userId = userId;
		this.categoree = categoree;
		
	}

	public Addresses() {

	}

}
