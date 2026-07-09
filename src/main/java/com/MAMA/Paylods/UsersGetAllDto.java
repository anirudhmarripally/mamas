package com.MAMA.Paylods;

import com.MAMA.Helper.EnumCollections.Role;

public class UsersGetAllDto {

	private Long userId;
	private String userName;
	private String emailId;
	private String mobileNumber;
	private Role role;
	private String userUserId;
	private Long ordersCount;

	public Long getOrdersCount() {
		return ordersCount;
	}

	public void setOrdersCount(Long ordersCount) {
		this.ordersCount = ordersCount;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getUserUserId() {
		return userUserId;
	}

	public void setUserUserId(String userUserId) {
		this.userUserId = userUserId;
	}

}
