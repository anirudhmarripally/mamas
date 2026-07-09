package com.MAMA.Models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.MAMA.Helper.EnumCollections.PartnerStatus;
import com.MAMA.Helper.EnumCollections.PricingModel;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
//import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery_partners")
public class DeliveryPartner {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long partnerId;

	@Column(nullable = false)
	private String companyName;

	private String contactPerson;

	@Column(nullable = false, unique = true)
	private String email;

	@Column(nullable = false)
	private String phone;

	@Column(nullable = false)
	private LocalDateTime registrationDate;

	@Enumerated(EnumType.STRING)
	private PartnerStatus status = PartnerStatus.ACTIVE;

	@Column(columnDefinition = "json")
	private String serviceAreas;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PricingModel pricingModel;

	@Lob
	private String slaAgreement;

	@OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
	private List<DeliveryPersonnel> personnel = new ArrayList<>();

	@OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
	private List<Vehicle> vehicles = new ArrayList<>();

	@OneToMany(mappedBy = "partner")
	private List<PartnerZoneMapping> zoneMappings = new ArrayList<>();

	@OneToMany(mappedBy = "partner")
	private List<PartnerPayment> payments = new ArrayList<>();

	public Long getPartnerId() {
		return partnerId;
	}

	public void setPartnerId(Long partnerId) {
		this.partnerId = partnerId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public LocalDateTime getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(LocalDateTime registrationDate) {
		this.registrationDate = registrationDate;
	}

	public PartnerStatus getStatus() {
		return status;
	}

	public void setStatus(PartnerStatus status) {
		this.status = status;
	}

	public String getServiceAreas() {
		return serviceAreas;
	}

	public void setServiceAreas(String serviceAreas) {
		this.serviceAreas = serviceAreas;
	}

	public PricingModel getPricingModel() {
		return pricingModel;
	}

	public void setPricingModel(PricingModel pricingModel) {
		this.pricingModel = pricingModel;
	}

	public String getSlaAgreement() {
		return slaAgreement;
	}

	public void setSlaAgreement(String slaAgreement) {
		this.slaAgreement = slaAgreement;
	}

	public List<DeliveryPersonnel> getPersonnel() {
		return personnel;
	}

	public void setPersonnel(List<DeliveryPersonnel> personnel) {
		this.personnel = personnel;
	}

	public List<Vehicle> getVehicles() {
		return vehicles;
	}

	public void setVehicles(List<Vehicle> vehicles) {
		this.vehicles = vehicles;
	}

	public List<PartnerZoneMapping> getZoneMappings() {
		return zoneMappings;
	}

	public void setZoneMappings(List<PartnerZoneMapping> zoneMappings) {
		this.zoneMappings = zoneMappings;
	}

	public List<PartnerPayment> getPayments() {
		return payments;
	}

	public void setPayments(List<PartnerPayment> payments) {
		this.payments = payments;
	}

	public DeliveryPartner() {
		super();

	}

	public DeliveryPartner(Long partnerId, String companyName, String contactPerson, String email, String phone,
			LocalDateTime registrationDate, PartnerStatus status, String serviceAreas, PricingModel pricingModel,
			String slaAgreement, List<DeliveryPersonnel> personnel, List<Vehicle> vehicles,
			List<PartnerZoneMapping> zoneMappings, List<PartnerPayment> payments) {
		super();
		this.partnerId = partnerId;
		this.companyName = companyName;
		this.contactPerson = contactPerson;
		this.email = email;
		this.phone = phone;
		this.registrationDate = registrationDate;
		this.status = status;
		this.serviceAreas = serviceAreas;
		this.pricingModel = pricingModel;
		this.slaAgreement = slaAgreement;
		this.personnel = personnel;
		this.vehicles = vehicles;
		this.zoneMappings = zoneMappings;
		this.payments = payments;
	}

}
