package com.MAMA.Models;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "DeliveryPartnerDocuments")

public class DeliveryPartnerDocuments {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long documentId;
	private String vehicalType;
	private String vehicalNumber;
	private String carryingCapacity;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] aadharCardFront;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] aadharCardBack;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] panCard;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] drivingLicence;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] registrationCertificate;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] pollutionCertificate;
	private String aadharNumber;
	private String licenceNumber;
	private String panNumber;

	@OneToOne
	@JoinColumn(name = "partner_id", referencedColumnName = "partnerId", nullable = false)
	private DeliveryPartnerSignUp partner;

	public Long getDocumentId() {
		return documentId;
	}

	public void setDocumentId(Long documentId) {
		this.documentId = documentId;
	}

	public String getVehicalType() {
		return vehicalType;
	}

	public void setVehicalType(String vehicalType) {
		this.vehicalType = vehicalType;
	}

	public String getVehicalNumber() {
		return vehicalNumber;
	}

	public void setVehicalNumber(String vehicalNumber) {
		this.vehicalNumber = vehicalNumber;
	}

	public String getCarryingCapacity() {
		return carryingCapacity;
	}

	public void setCarryingCapacity(String carryingCapacity) {
		this.carryingCapacity = carryingCapacity;
	}

	public byte[] getAadharCardFront() {
		return aadharCardFront;
	}

	public void setAadharCardFront(byte[] aadharCardFront) {
		this.aadharCardFront = aadharCardFront;
	}

	public byte[] getAadharCardBack() {
		return aadharCardBack;
	}

	public void setAadharCardBack(byte[] aadharCardBack) {
		this.aadharCardBack = aadharCardBack;
	}

	public byte[] getPanCard() {
		return panCard;
	}

	public void setPanCard(byte[] panCard) {
		this.panCard = panCard;
	}

	public byte[] getDrivingLicence() {
		return drivingLicence;
	}

	public void setDrivingLicence(byte[] drivingLicence) {
		this.drivingLicence = drivingLicence;
	}

	public byte[] getRegistrationCertificate() {
		return registrationCertificate;
	}

	public void setRegistrationCertificate(byte[] registrationCertificate) {
		this.registrationCertificate = registrationCertificate;
	}

	public byte[] getPollutionCertificate() {
		return pollutionCertificate;
	}

	public void setPollutionCertificate(byte[] pollutionCertificate) {
		this.pollutionCertificate = pollutionCertificate;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getLicenceNumber() {
		return licenceNumber;
	}

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public DeliveryPartnerSignUp getPartner() {
		return partner;
	}

	public void setPartner(DeliveryPartnerSignUp partner) {
		this.partner = partner;
	}

}
