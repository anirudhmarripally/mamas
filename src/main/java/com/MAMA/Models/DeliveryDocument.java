package com.MAMA.Models;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.MAMA.Helper.EnumCollections.DocumentType;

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
@Table(name = "delivery_documents")
public class DeliveryDocument {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id", nullable = false)
    private DeliveryAssignment assignment;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentType documentType;
    
    @Column(nullable = false)
    private String filePath;
    
    private String notes;
    
    @CreationTimestamp
    private LocalDateTime uploadedAt;

	public Long getDocumentId() {
		return documentId;
	}

	public void setDocumentId(Long documentId) {
		this.documentId = documentId;
	}

	public DeliveryAssignment getAssignment() {
		return assignment;
	}

	public void setAssignment(DeliveryAssignment assignment) {
		this.assignment = assignment;
	}

	public DocumentType getDocumentType() {
		return documentType;
	}

	public void setDocumentType(DocumentType documentType) {
		this.documentType = documentType;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public LocalDateTime getUploadedAt() {
		return uploadedAt;
	}

	public void setUploadedAt(LocalDateTime uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

	public DeliveryDocument(Long documentId, DeliveryAssignment assignment, DocumentType documentType, String filePath,
			String notes, LocalDateTime uploadedAt) {
		super();
		this.documentId = documentId;
		this.assignment = assignment;
		this.documentType = documentType;
		this.filePath = filePath;
		this.notes = notes;
		this.uploadedAt = uploadedAt;
	}

	public DeliveryDocument() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
