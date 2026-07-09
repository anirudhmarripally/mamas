package com.MAMA.Models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.MAMA.Helper.EnumCollections.AssignmentStatus;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery_assignments")
public class DeliveryAssignment {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignmentId;
    
    @Column(nullable = false)
    private String orderReference;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personnel_id")
    private DeliveryPersonnel personnel;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;
    
    @Column(nullable = false)
    private String pickupLocation;
    private Double pickupLatitude;
    private Double pickupLongitude;
    
    @Column(nullable = false)
    private String deliveryLocation;
    private Double deliveryLatitude;
    private Double deliveryLongitude;
    
    private Double estimatedDistanceKm;
    private Integer estimatedDurationMin;
    private LocalDateTime scheduledPickupTime;
    private LocalDateTime scheduledDeliveryTime;
    private LocalDateTime actualPickupTime;
    private LocalDateTime actualDeliveryTime;
    
    @Enumerated(EnumType.STRING)
    private AssignmentStatus status = AssignmentStatus.PENDING;
    
    private Double deliveryFee;
    private String notes;
    
    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL)
    private List<TrackingData> trackingData = new ArrayList<>();
    
    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL)
    private List<DeliveryDocument> documents = new ArrayList<>();
    
    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL)
    private List<IncidentReport> incidents = new ArrayList<>();

	public Long getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(Long assignmentId) {
		this.assignmentId = assignmentId;
	}

	public String getOrderReference() {
		return orderReference;
	}

	public void setOrderReference(String orderReference) {
		this.orderReference = orderReference;
	}

	public DeliveryPersonnel getPersonnel() {
		return personnel;
	}

	public void setPersonnel(DeliveryPersonnel personnel) {
		this.personnel = personnel;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public String getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public Double getPickupLatitude() {
		return pickupLatitude;
	}

	public void setPickupLatitude(Double pickupLatitude) {
		this.pickupLatitude = pickupLatitude;
	}

	public Double getPickupLongitude() {
		return pickupLongitude;
	}

	public void setPickupLongitude(Double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}

	public String getDeliveryLocation() {
		return deliveryLocation;
	}

	public void setDeliveryLocation(String deliveryLocation) {
		this.deliveryLocation = deliveryLocation;
	}

	public Double getDeliveryLatitude() {
		return deliveryLatitude;
	}

	public void setDeliveryLatitude(Double deliveryLatitude) {
		this.deliveryLatitude = deliveryLatitude;
	}

	public Double getDeliveryLongitude() {
		return deliveryLongitude;
	}

	public void setDeliveryLongitude(Double deliveryLongitude) {
		this.deliveryLongitude = deliveryLongitude;
	}

	public Double getEstimatedDistanceKm() {
		return estimatedDistanceKm;
	}

	public void setEstimatedDistanceKm(Double estimatedDistanceKm) {
		this.estimatedDistanceKm = estimatedDistanceKm;
	}

	public Integer getEstimatedDurationMin() {
		return estimatedDurationMin;
	}

	public void setEstimatedDurationMin(Integer estimatedDurationMin) {
		this.estimatedDurationMin = estimatedDurationMin;
	}

	public LocalDateTime getScheduledPickupTime() {
		return scheduledPickupTime;
	}

	public void setScheduledPickupTime(LocalDateTime scheduledPickupTime) {
		this.scheduledPickupTime = scheduledPickupTime;
	}

	public LocalDateTime getScheduledDeliveryTime() {
		return scheduledDeliveryTime;
	}

	public void setScheduledDeliveryTime(LocalDateTime scheduledDeliveryTime) {
		this.scheduledDeliveryTime = scheduledDeliveryTime;
	}

	public LocalDateTime getActualPickupTime() {
		return actualPickupTime;
	}

	public void setActualPickupTime(LocalDateTime actualPickupTime) {
		this.actualPickupTime = actualPickupTime;
	}

	public LocalDateTime getActualDeliveryTime() {
		return actualDeliveryTime;
	}

	public void setActualDeliveryTime(LocalDateTime actualDeliveryTime) {
		this.actualDeliveryTime = actualDeliveryTime;
	}

	public AssignmentStatus getStatus() {
		return status;
	}

	public void setStatus(AssignmentStatus status) {
		this.status = status;
	}

	public Double getDeliveryFee() {
		return deliveryFee;
	}

	public void setDeliveryFee(Double deliveryFee) {
		this.deliveryFee = deliveryFee;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public List<TrackingData> getTrackingData() {
		return trackingData;
	}

	public void setTrackingData(List<TrackingData> trackingData) {
		this.trackingData = trackingData;
	}

	public List<DeliveryDocument> getDocuments() {
		return documents;
	}

	public void setDocuments(List<DeliveryDocument> documents) {
		this.documents = documents;
	}

	public List<IncidentReport> getIncidents() {
		return incidents;
	}

	public void setIncidents(List<IncidentReport> incidents) {
		this.incidents = incidents;
	}

	public DeliveryAssignment(Long assignmentId, String orderReference, DeliveryPersonnel personnel, Vehicle vehicle,
			String pickupLocation, Double pickupLatitude, Double pickupLongitude, String deliveryLocation,
			Double deliveryLatitude, Double deliveryLongitude, Double estimatedDistanceKm, Integer estimatedDurationMin,
			LocalDateTime scheduledPickupTime, LocalDateTime scheduledDeliveryTime, LocalDateTime actualPickupTime,
			LocalDateTime actualDeliveryTime, AssignmentStatus status, Double deliveryFee, String notes,
			List<TrackingData> trackingData, List<DeliveryDocument> documents, List<IncidentReport> incidents) {
		super();
		this.assignmentId = assignmentId;
		this.orderReference = orderReference;
		this.personnel = personnel;
		this.vehicle = vehicle;
		this.pickupLocation = pickupLocation;
		this.pickupLatitude = pickupLatitude;
		this.pickupLongitude = pickupLongitude;
		this.deliveryLocation = deliveryLocation;
		this.deliveryLatitude = deliveryLatitude;
		this.deliveryLongitude = deliveryLongitude;
		this.estimatedDistanceKm = estimatedDistanceKm;
		this.estimatedDurationMin = estimatedDurationMin;
		this.scheduledPickupTime = scheduledPickupTime;
		this.scheduledDeliveryTime = scheduledDeliveryTime;
		this.actualPickupTime = actualPickupTime;
		this.actualDeliveryTime = actualDeliveryTime;
		this.status = status;
		this.deliveryFee = deliveryFee;
		this.notes = notes;
		this.trackingData = trackingData;
		this.documents = documents;
		this.incidents = incidents;
	}

	public DeliveryAssignment() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
