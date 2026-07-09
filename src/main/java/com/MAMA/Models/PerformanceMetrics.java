package com.MAMA.Models;

import java.time.LocalDate;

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
@Table(name = "performance_metrics")
public class PerformanceMetrics {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long metricId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "personnel_id", nullable = false)
	private DeliveryPersonnel personnel;

	@Column(nullable = false)
	private LocalDate date;

	private Integer deliveriesCompleted = 0;
	private Integer deliveriesFailed = 0;
	private Double onTimePercentage = 0.0;
	private Double averageRating = 0.0;
	private Double totalDistanceKm = 0.0;

	public Long getMetricId() {
		return metricId;
	}

	public void setMetricId(Long metricId) {
		this.metricId = metricId;
	}

	public DeliveryPersonnel getPersonnel() {
		return personnel;
	}

	public void setPersonnel(DeliveryPersonnel personnel) {
		this.personnel = personnel;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Integer getDeliveriesCompleted() {
		return deliveriesCompleted;
	}

	public void setDeliveriesCompleted(Integer deliveriesCompleted) {
		this.deliveriesCompleted = deliveriesCompleted;
	}

	public Integer getDeliveriesFailed() {
		return deliveriesFailed;
	}

	public void setDeliveriesFailed(Integer deliveriesFailed) {
		this.deliveriesFailed = deliveriesFailed;
	}

	public Double getOnTimePercentage() {
		return onTimePercentage;
	}

	public void setOnTimePercentage(Double onTimePercentage) {
		this.onTimePercentage = onTimePercentage;
	}

	public Double getAverageRating() {
		return averageRating;
	}

	public void setAverageRating(Double averageRating) {
		this.averageRating = averageRating;
	}

	public Double getTotalDistanceKm() {
		return totalDistanceKm;
	}

	public void setTotalDistanceKm(Double totalDistanceKm) {
		this.totalDistanceKm = totalDistanceKm;
	}

	public PerformanceMetrics(Long metricId, DeliveryPersonnel personnel, LocalDate date, Integer deliveriesCompleted,
			Integer deliveriesFailed, Double onTimePercentage, Double averageRating, Double totalDistanceKm) {
		super();
		this.metricId = metricId;
		this.personnel = personnel;
		this.date = date;
		this.deliveriesCompleted = deliveriesCompleted;
		this.deliveriesFailed = deliveriesFailed;
		this.onTimePercentage = onTimePercentage;
		this.averageRating = averageRating;
		this.totalDistanceKm = totalDistanceKm;
	}

	public PerformanceMetrics() {
		super();
		// TODO Auto-generated constructor stub
	}

}
