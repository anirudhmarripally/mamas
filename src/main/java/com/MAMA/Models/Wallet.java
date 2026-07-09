package com.MAMA.Models;

import java.time.LocalDateTime;

import com.MAMA.Helper.EnumCollections.Role1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Wallet")
public class Wallet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long walletId;
	private Long userId;
	private Double balance;
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt = LocalDateTime.now();
	private Double companyCreditedAmount;
	private Double selfCreditedAmount;
	private Double earnedAmount;
	private Double cashbacks;
	private Role1 role;
//	private String description;

	public Long getWalletId() {
		return walletId;
	}

	public Role1 getRole() {
		return role;
	}

	public void setRole(Role1 role) {
		this.role = role;
	}

	public void setWalletId(Long walletId) {
		this.walletId = walletId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Double getCompanyCreditedAmount() {
		return companyCreditedAmount;
	}

	public void setCompanyCreditedAmount(Double companyCreditedAmount) {
		this.companyCreditedAmount = companyCreditedAmount;
	}

	public Double getSelfCreditedAmount() {
		return selfCreditedAmount;
	}

	public void setSelfCreditedAmount(Double selfCreditedAmount) {
		this.selfCreditedAmount = selfCreditedAmount;
	}

	public Double getEarnedAmount() {
		return earnedAmount;
	}

	public void setEarnedAmount(Double earnedAmount) {
		this.earnedAmount = earnedAmount;
	}

	public Double getCashbacks() {
		return cashbacks;
	}

	public void setCashbacks(Double cashbacks) {
		this.cashbacks = cashbacks;
	}

//	public String getDescription() {
//		return description;
//	}
//
//	public void setDescription(String description) {
//		this.description = description;
//	}

//	public Wallet(Long walletId, Long userId, Double balance, LocalDateTime createdAt) {
//		super();
//		this.walletId = walletId;
//		this.userId = userId;
//		this.balance = balance;
//		this.createdAt = createdAt;
//	}
//
//	public Wallet() {
//	}

}
