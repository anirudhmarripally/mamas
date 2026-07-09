package com.MAMA.Models;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.MAMA.Helper.EnumCollections.IncidentType;
import com.MAMA.Helper.EnumCollections.ResolutionStatus;
import com.MAMA.Helper.EnumCollections.Severity;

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
import jakarta.persistence.Table;

@Entity
@Table(name = "incident_reports")
public class IncidentReport {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long incidentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id", nullable = false)
    private DeliveryAssignment assignment;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personnel_id")
    private DeliveryPersonnel personnel;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IncidentType incidentType;
    
    @Enumerated(EnumType.STRING)
    private Severity severity = Severity.MEDIUM;
    
    @Column(nullable = false)
    private String description;
    
    @Enumerated(EnumType.STRING)
    private ResolutionStatus resolutionStatus = ResolutionStatus.OPEN;
    
    private Double compensationAmount = 0.0;
    
    @CreationTimestamp
    private LocalDateTime reportedAt;
    
    private LocalDateTime resolvedAt;

	public Long getIncidentId() {
		return incidentId;
	}

	public void setIncidentId(Long incidentId) {
		this.incidentId = incidentId;
	}

	public DeliveryAssignment getAssignment() {
		return assignment;
	}

	public void setAssignment(DeliveryAssignment assignment) {
		this.assignment = assignment;
	}

	public DeliveryPersonnel getPersonnel() {
		return personnel;
	}

	public void setPersonnel(DeliveryPersonnel personnel) {
		this.personnel = personnel;
	}

	public IncidentType getIncidentType() {
		return incidentType;
	}

	public void setIncidentType(IncidentType incidentType) {
		this.incidentType = incidentType;
	}

	public Severity getSeverity() {
		return severity;
	}

	public void setSeverity(Severity severity) {
		this.severity = severity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public ResolutionStatus getResolutionStatus() {
		return resolutionStatus;
	}

	public void setResolutionStatus(ResolutionStatus resolutionStatus) {
		this.resolutionStatus = resolutionStatus;
	}

	public Double getCompensationAmount() {
		return compensationAmount;
	}

	public void setCompensationAmount(Double compensationAmount) {
		this.compensationAmount = compensationAmount;
	}

	public LocalDateTime getReportedAt() {
		return reportedAt;
	}

	public void setReportedAt(LocalDateTime reportedAt) {
		this.reportedAt = reportedAt;
	}

	public LocalDateTime getResolvedAt() {
		return resolvedAt;
	}

	public void setResolvedAt(LocalDateTime resolvedAt) {
		this.resolvedAt = resolvedAt;
	}

	public IncidentReport(Long incidentId, DeliveryAssignment assignment, DeliveryPersonnel personnel,
			IncidentType incidentType, Severity severity, String description, ResolutionStatus resolutionStatus,
			Double compensationAmount, LocalDateTime reportedAt, LocalDateTime resolvedAt) {
		super();
		this.incidentId = incidentId;
		this.assignment = assignment;
		this.personnel = personnel;
		this.incidentType = incidentType;
		this.severity = severity;
		this.description = description;
		this.resolutionStatus = resolutionStatus;
		this.compensationAmount = compensationAmount;
		this.reportedAt = reportedAt;
		this.resolvedAt = resolvedAt;
	}

	public IncidentReport() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
