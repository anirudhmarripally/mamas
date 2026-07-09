package com.MAMA.Paylods;

public class BranchEditDto {

	private String landmark;
	private String address;
	private Long pincode;
	private String state;
	private String branchHeadName;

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

	public Long getPincode() {
		return pincode;
	}

	public void setPincode(Long pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getBranchHeadName() {
		return branchHeadName;
	}

	public void setBranchHeadName(String branchHeadName) {
		this.branchHeadName = branchHeadName;
	}

}
