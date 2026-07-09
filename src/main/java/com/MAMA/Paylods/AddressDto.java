package com.MAMA.Paylods;

import jakarta.persistence.Column;

public class AddressDto {

	@Column(name = "AddressLine/Address")
	private String addressLine;

	@Column(name = "City/Address")
	private String city;

	@Column(name = "State/Address")
	private String state;

	@Column(name = "Pincode/Address")
	private Integer pincode;

	public String getAddressLine() {
		return addressLine;
	}

	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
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

}
