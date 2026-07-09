package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.SeatingStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "seating")
public class Seating {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	@Enumerated(EnumType.STRING)
	private SeatingStatus seatingStatus;
	private Integer capacity;
	private String description;
	private String remarks;
	@ManyToOne
	@JoinColumn(name = "vendor_id")
	@JsonIgnore
	private Vendor vendor;
	@ManyToOne
	@JoinColumn(name = "user_id",unique = true)
	@JsonIgnore
	private User user;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public SeatingStatus getSeatingStatus() {
		return seatingStatus;
	}
	public void setSeatingStatus(SeatingStatus seatingStatus) {
		this.seatingStatus = seatingStatus;
	}
	public Integer getCapacity() {
		return capacity;
	}
	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Vendor getVendor() {
		return vendor;
	}
	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Seating(Long id, String name, SeatingStatus seatingStatus, Integer capacity, String description,
			String remarks, Vendor vendor, User user) {
		super();
		this.id = id;
		this.name = name;
		this.seatingStatus = seatingStatus;
		this.capacity = capacity;
		this.description = description;
		this.remarks = remarks;
		this.vendor = vendor;
		this.user = user;
	}
	public Seating() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
}

