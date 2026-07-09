package com.MAMA.Models;

import java.time.LocalDate;

import com.MAMA.Helper.EnumCollections.VehicleStatus;
import com.MAMA.Helper.EnumCollections.VehicleType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicles")
public class Vehicle {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long vehicleId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "partner_id", nullable = false)
	private DeliveryPartner partner;

	@OneToOne
	@JoinColumn(name = "personnel_id")
	private DeliveryPersonnel personnel;

	@Column(nullable = false, unique = true)
	private String registrationNumber;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private VehicleType vehicleType;

	private String make;
	private String model;
	private Integer year;
	private Double capacityKg;
	private String insuranceNumber;
	private LocalDate insuranceExpiry;
	private LocalDate lastMaintenanceDate;

	@Enumerated(EnumType.STRING)
	private VehicleStatus status = VehicleStatus.ACTIVE;

	public Long getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}

	public DeliveryPartner getPartner() {
		return partner;
	}

	public void setPartner(DeliveryPartner partner) {
		this.partner = partner;
	}

	public DeliveryPersonnel getPersonnel() {
		return personnel;
	}

	public void setPersonnel(DeliveryPersonnel personnel) {
		this.personnel = personnel;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public VehicleType getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(VehicleType vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getMake() {
		return make;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public Double getCapacityKg() {
		return capacityKg;
	}

	public void setCapacityKg(Double capacityKg) {
		this.capacityKg = capacityKg;
	}

	public String getInsuranceNumber() {
		return insuranceNumber;
	}

	public void setInsuranceNumber(String insuranceNumber) {
		this.insuranceNumber = insuranceNumber;
	}

	public LocalDate getInsuranceExpiry() {
		return insuranceExpiry;
	}

	public void setInsuranceExpiry(LocalDate insuranceExpiry) {
		this.insuranceExpiry = insuranceExpiry;
	}

	public LocalDate getLastMaintenanceDate() {
		return lastMaintenanceDate;
	}

	public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) {
		this.lastMaintenanceDate = lastMaintenanceDate;
	}

	public VehicleStatus getStatus() {
		return status;
	}

	public void setStatus(VehicleStatus status) {
		this.status = status;
	}

	public Vehicle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Vehicle(Long vehicleId, DeliveryPartner partner, DeliveryPersonnel personnel, String registrationNumber,
			VehicleType vehicleType, String make, String model, Integer year, Double capacityKg, String insuranceNumber,
			LocalDate insuranceExpiry, LocalDate lastMaintenanceDate, VehicleStatus status) {
		super();
		this.vehicleId = vehicleId;
		this.partner = partner;
		this.personnel = personnel;
		this.registrationNumber = registrationNumber;
		this.vehicleType = vehicleType;
		this.make = make;
		this.model = model;
		this.year = year;
		this.capacityKg = capacityKg;
		this.insuranceNumber = insuranceNumber;
		this.insuranceExpiry = insuranceExpiry;
		this.lastMaintenanceDate = lastMaintenanceDate;
		this.status = status;
	}

}
