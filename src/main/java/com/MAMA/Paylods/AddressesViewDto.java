package com.MAMA.Paylods;

import com.MAMA.Helper.EnumCollections.AddressCategory;

public class AddressesViewDto {

	private Long addressId;
	private String location;
	private String addressLine;
	private String landMark;
	private String city;
	private String state;
	private Integer pincode;
	private Long userId;
	private AddressCategory categoree;



	public AddressCategory getCategoree() {
		return categoree;
	}

	public void setCategoree(AddressCategory categoree) {
		this.categoree = categoree;
	}

	public Long getAddressId() {
		return addressId;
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

}
