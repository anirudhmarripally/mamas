package com.MAMA.Models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery_zones")
public class DeliveryZone {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long zoneId;
	    
	    @Column(nullable = false)
	    private String zoneName;
	    
	    @Column(columnDefinition = "json", nullable = false)
	    private String polygonCoordinates;
	    
	    @Column(nullable = false)
	    private Double baseFee;
	    
	    @Column(nullable = false)
	    private Double perKmRate;
	    
	    private Double minOrderAmount = 0.0;
	    private Integer estimatedDeliveryTimeMin;
	    private Boolean isActive = true;
	    
	    @OneToMany(mappedBy = "zone")
	    private List<PartnerZoneMapping> partnerMappings = new ArrayList<>();
	    
	    @OneToMany(mappedBy = "zone")
	    private List<DeliveryPricingRule> pricingRules = new ArrayList<>();

		public Long getZoneId() {
			return zoneId;
		}

		public void setZoneId(Long zoneId) {
			this.zoneId = zoneId;
		}

		public String getZoneName() {
			return zoneName;
		}

		public void setZoneName(String zoneName) {
			this.zoneName = zoneName;
		}

		public String getPolygonCoordinates() {
			return polygonCoordinates;
		}

		public void setPolygonCoordinates(String polygonCoordinates) {
			this.polygonCoordinates = polygonCoordinates;
		}

		public Double getBaseFee() {
			return baseFee;
		}

		public void setBaseFee(Double baseFee) {
			this.baseFee = baseFee;
		}

		public Double getPerKmRate() {
			return perKmRate;
		}

		public void setPerKmRate(Double perKmRate) {
			this.perKmRate = perKmRate;
		}

		public Double getMinOrderAmount() {
			return minOrderAmount;
		}

		public void setMinOrderAmount(Double minOrderAmount) {
			this.minOrderAmount = minOrderAmount;
		}

		public Integer getEstimatedDeliveryTimeMin() {
			return estimatedDeliveryTimeMin;
		}

		public void setEstimatedDeliveryTimeMin(Integer estimatedDeliveryTimeMin) {
			this.estimatedDeliveryTimeMin = estimatedDeliveryTimeMin;
		}

		public Boolean getIsActive() {
			return isActive;
		}

		public void setIsActive(Boolean isActive) {
			this.isActive = isActive;
		}

		public List<PartnerZoneMapping> getPartnerMappings() {
			return partnerMappings;
		}

		public void setPartnerMappings(List<PartnerZoneMapping> partnerMappings) {
			this.partnerMappings = partnerMappings;
		}

		public List<DeliveryPricingRule> getPricingRules() {
			return pricingRules;
		}

		public void setPricingRules(List<DeliveryPricingRule> pricingRules) {
			this.pricingRules = pricingRules;
		}

		public DeliveryZone(Long zoneId, String zoneName, String polygonCoordinates, Double baseFee, Double perKmRate,
				Double minOrderAmount, Integer estimatedDeliveryTimeMin, Boolean isActive,
				List<PartnerZoneMapping> partnerMappings, List<DeliveryPricingRule> pricingRules) {
			super();
			this.zoneId = zoneId;
			this.zoneName = zoneName;
			this.polygonCoordinates = polygonCoordinates;
			this.baseFee = baseFee;
			this.perKmRate = perKmRate;
			this.minOrderAmount = minOrderAmount;
			this.estimatedDeliveryTimeMin = estimatedDeliveryTimeMin;
			this.isActive = isActive;
			this.partnerMappings = partnerMappings;
			this.pricingRules = pricingRules;
		}

		public DeliveryZone() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
}
