package com.MAMA.Models;

import com.MAMA.Helper.EnumCollections.Channel;
import com.MAMA.Helper.EnumCollections.NotificationType;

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
@Table(name = "notification_preferences")
public class NotificationPreference {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long preferenceId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    private DeliveryPartner partner;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType notificationType;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Channel channel;
    
    @Column(nullable = false)
    private String destination;
    
    private Boolean isActive = true;

	public Long getPreferenceId() {
		return preferenceId;
	}

	public void setPreferenceId(Long preferenceId) {
		this.preferenceId = preferenceId;
	}

	public DeliveryPartner getPartner() {
		return partner;
	}

	public void setPartner(DeliveryPartner partner) {
		this.partner = partner;
	}

	public NotificationType getNotificationType() {
		return notificationType;
	}

	public void setNotificationType(NotificationType notificationType) {
		this.notificationType = notificationType;
	}

	public Channel getChannel() {
		return channel;
	}

	public void setChannel(Channel channel) {
		this.channel = channel;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public NotificationPreference(Long preferenceId, DeliveryPartner partner, NotificationType notificationType,
			Channel channel, String destination, Boolean isActive) {
		super();
		this.preferenceId = preferenceId;
		this.partner = partner;
		this.notificationType = notificationType;
		this.channel = channel;
		this.destination = destination;
		this.isActive = isActive;
	}

	public NotificationPreference() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
