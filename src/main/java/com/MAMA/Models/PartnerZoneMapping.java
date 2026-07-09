package com.MAMA.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "partner_zone_mapping")
public class PartnerZoneMapping {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mappingId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    private DeliveryPartner partner;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zone_id", nullable = false)
    private DeliveryZone zone;
    
    private Boolean isPrimary = false;

	public Long getMappingId() {
		return mappingId;
	}

	public void setMappingId(Long mappingId) {
		this.mappingId = mappingId;
	}

	public DeliveryPartner getPartner() {
		return partner;
	}

	public void setPartner(DeliveryPartner partner) {
		this.partner = partner;
	}

	public DeliveryZone getZone() {
		return zone;
	}

	public void setZone(DeliveryZone zone) {
		this.zone = zone;
	}

	public Boolean getIsPrimary() {
		return isPrimary;
	}

	public void setIsPrimary(Boolean isPrimary) {
		this.isPrimary = isPrimary;
	}

	public PartnerZoneMapping() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PartnerZoneMapping(Long mappingId, DeliveryPartner partner, DeliveryZone zone, Boolean isPrimary) {
		super();
		this.mappingId = mappingId;
		this.partner = partner;
		this.zone = zone;
		this.isPrimary = isPrimary;
	}
    
    
}
