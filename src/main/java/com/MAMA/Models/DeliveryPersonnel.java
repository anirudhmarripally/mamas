package com.MAMA.Models;

import java.util.ArrayList;
import java.util.List;

import com.MAMA.Helper.EnumCollections.AvailabilityStatus;
import com.MAMA.Helper.EnumCollections.CertificationStatus;
import com.MAMA.Helper.EnumCollections.IdType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery_personnel")
public class DeliveryPersonnel {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long personnelId;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "partner_id", nullable = false)
	    private DeliveryPartner partner;
	    
	    @Column(nullable = false)
	    private String firstName;
	    
	    @Column(nullable = false)
	    private String lastName;
	    
	    @Column(unique = true)
	    private String email;
	    
	    @Column(nullable = false)
	    private String phone;
	    
	    @Enumerated(EnumType.STRING)
	    private IdType idType;
	    
	    private String idNumber;
	    
	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private VehicleType vehicleType;
	    
	    @Enumerated(EnumType.STRING)
	    private CertificationStatus certificationStatus = CertificationStatus.PENDING;
	    
	    @Enumerated(EnumType.STRING)
	    private AvailabilityStatus availabilityStatus = AvailabilityStatus.AVAILABLE;
	    
	    private Double rating = 0.0;
	    
	    @OneToMany(mappedBy = "personnel")
	    private List<DeliveryAssignment> assignments = new ArrayList<>();
	    
	    @OneToOne(mappedBy = "personnel")
	    private Vehicle vehicle;

		public Long getPersonnelId() {
			return personnelId;
		}

		public void setPersonnelId(Long personnelId) {
			this.personnelId = personnelId;
		}

		public DeliveryPartner getPartner() {
			return partner;
		}

		public void setPartner(DeliveryPartner partner) {
			this.partner = partner;
		}

		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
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

		public IdType getIdType() {
			return idType;
		}

		public void setIdType(IdType idType) {
			this.idType = idType;
		}

		public String getIdNumber() {
			return idNumber;
		}

		public void setIdNumber(String idNumber) {
			this.idNumber = idNumber;
		}

		public VehicleType getVehicleType() {
			return vehicleType;
		}

		public void setVehicleType(VehicleType vehicleType) {
			this.vehicleType = vehicleType;
		}

		public CertificationStatus getCertificationStatus() {
			return certificationStatus;
		}

		public void setCertificationStatus(CertificationStatus certificationStatus) {
			this.certificationStatus = certificationStatus;
		}

		public AvailabilityStatus getAvailabilityStatus() {
			return availabilityStatus;
		}

		public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
			this.availabilityStatus = availabilityStatus;
		}

		public Double getRating() {
			return rating;
		}

		public void setRating(Double rating) {
			this.rating = rating;
		}

		public List<DeliveryAssignment> getAssignments() {
			return assignments;
		}

		public void setAssignments(List<DeliveryAssignment> assignments) {
			this.assignments = assignments;
		}

		public Vehicle getVehicle() {
			return vehicle;
		}

		public void setVehicle(Vehicle vehicle) {
			this.vehicle = vehicle;
		}

		public DeliveryPersonnel(Long personnelId, DeliveryPartner partner, String firstName, String lastName,
				String email, String phone, IdType idType, String idNumber, VehicleType vehicleType,
				CertificationStatus certificationStatus, AvailabilityStatus availabilityStatus, Double rating,
				List<DeliveryAssignment> assignments, Vehicle vehicle) {
			super();
			this.personnelId = personnelId;
			this.partner = partner;
			this.firstName = firstName;
			this.lastName = lastName;
			this.email = email;
			this.phone = phone;
			this.idType = idType;
			this.idNumber = idNumber;
			this.vehicleType = vehicleType;
			this.certificationStatus = certificationStatus;
			this.availabilityStatus = availabilityStatus;
			this.rating = rating;
			this.assignments = assignments;
			this.vehicle = vehicle;
		}

		public DeliveryPersonnel() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
}
