package com.MAMA.Models;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tracking_data")
public class TrackingData {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long trackingId;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "assignment_id", nullable = false)
	    private DeliveryAssignment assignment;
	    
	    @Column(nullable = false)
	    private Double latitude;
	    
	    @Column(nullable = false)
	    private Double longitude;
	    
	    private Integer batteryLevel;
	    private Double speedKmh;
	    private Double accuracyMeters;
	    
	    @CreationTimestamp
	    private LocalDateTime timestamp;

		public Long getTrackingId() {
			return trackingId;
		}

		public void setTrackingId(Long trackingId) {
			this.trackingId = trackingId;
		}

		public DeliveryAssignment getAssignment() {
			return assignment;
		}

		public void setAssignment(DeliveryAssignment assignment) {
			this.assignment = assignment;
		}

		public Double getLatitude() {
			return latitude;
		}

		public void setLatitude(Double latitude) {
			this.latitude = latitude;
		}

		public Double getLongitude() {
			return longitude;
		}

		public void setLongitude(Double longitude) {
			this.longitude = longitude;
		}

		public Integer getBatteryLevel() {
			return batteryLevel;
		}

		public void setBatteryLevel(Integer batteryLevel) {
			this.batteryLevel = batteryLevel;
		}

		public Double getSpeedKmh() {
			return speedKmh;
		}

		public void setSpeedKmh(Double speedKmh) {
			this.speedKmh = speedKmh;
		}

		public Double getAccuracyMeters() {
			return accuracyMeters;
		}

		public void setAccuracyMeters(Double accuracyMeters) {
			this.accuracyMeters = accuracyMeters;
		}

		public LocalDateTime getTimestamp() {
			return timestamp;
		}

		public void setTimestamp(LocalDateTime timestamp) {
			this.timestamp = timestamp;
		}

		public TrackingData(Long trackingId, DeliveryAssignment assignment, Double latitude, Double longitude,
				Integer batteryLevel, Double speedKmh, Double accuracyMeters, LocalDateTime timestamp) {
			super();
			this.trackingId = trackingId;
			this.assignment = assignment;
			this.latitude = latitude;
			this.longitude = longitude;
			this.batteryLevel = batteryLevel;
			this.speedKmh = speedKmh;
			this.accuracyMeters = accuracyMeters;
			this.timestamp = timestamp;
		}

		public TrackingData() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
}
