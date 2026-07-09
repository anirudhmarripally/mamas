package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.ApplicationStatus;
import com.MAMA.Helper.EnumCollections.PartnerStatus;
import com.MAMA.Helper.EnumCollections.SubscriptionStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "DeliveryPartnerSignUp")
public class DeliveryPartnerSignUp {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long partnerId;
	private String userName;
	private String emailId;
	private String password;
	private String mobileNumber;
	private ApplicationStatus applicationStatus;
	private PartnerStatus partnerStatus;
	private SubscriptionStatus subscriptionStatus;
	private String partnerUserId;
	@OneToOne(mappedBy = "partner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private DeliveryPartnerDocuments documents;

	
	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getPartnerUserId() {
		return partnerUserId;
	}

	public void setPartnerUserId(String partnerUserId) {
		this.partnerUserId = partnerUserId;
	}

	public Long getPartnerId() {
		return partnerId;
	}

	public void setPartnerId(Long partnerId) {
		this.partnerId = partnerId;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public ApplicationStatus getApplicationStatus() {
		return applicationStatus;
	}

	public void setApplicationStatus(ApplicationStatus applicationStatus) {
		this.applicationStatus = applicationStatus;
	}

	public PartnerStatus getPartnerStatus() {
		return partnerStatus;
	}

	public void setPartnerStatus(PartnerStatus partnerStatus) {
		this.partnerStatus = partnerStatus;
	}

	public SubscriptionStatus getSubscriptionStatus() {
		return subscriptionStatus;
	}

	public void setSubscriptionStatus(SubscriptionStatus subscriptionStatus) {
		this.subscriptionStatus = subscriptionStatus;
	}

	public DeliveryPartnerDocuments getDocuments() {
		return documents;
	}

	public void setDocuments(DeliveryPartnerDocuments documents) {
		this.documents = documents;
	}

}
