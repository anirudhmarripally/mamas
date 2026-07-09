package com.MAMA.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Branches")

public class Branches {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private long branchId;
	private String landmark;
	private String address;
	private long pincode;
	private String state;
	private String branchHeadName;
	private String locationUrl;

	public String getBranchHeadName() {
		return branchHeadName;
	}

	public void setBranchHeadName(String branchHeadName) {
		this.branchHeadName = branchHeadName;
	}

	public long getBranchId() {
		return branchId;
	}

	public String getLocationUrl() {
		return locationUrl;
	}

	public void setLocationUrl(String locationUrl) {
		this.locationUrl = locationUrl;
	}

	public void setBranchId(long branchId) {
		this.branchId = branchId;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getPincode() {
		return pincode;
	}

	public void setPincode(long pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

}
