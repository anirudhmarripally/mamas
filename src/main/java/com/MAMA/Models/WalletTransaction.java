package com.MAMA.Models;

import java.time.LocalDateTime;

import com.MAMA.Helper.EnumCollections.WalletTypes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "WalletTransactions")
public class WalletTransaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long transactionId;
	private Long userId;
	private Double amount;
	private String transactionType; // "DEPOSIT" or "PAYMENT"
	private LocalDateTime transactionDate;
	private WalletTypes walletTypes;
	private String userName;
	private String description;

	public String getDescription() {
		return description;
	}
	

	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public void setDescription(String description) {
		this.description = description;
	}

	public WalletTypes getWalletTypes() {
		return walletTypes;
	}

	public void setWalletTypes(WalletTypes walletTypes) {
		this.walletTypes = walletTypes;
	}

	public Long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public LocalDateTime getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDateTime transactionDate) {
		this.transactionDate = transactionDate;
	}

	public WalletTransaction(Long transactionId, Long userId, Double amount, String transactionType,
			LocalDateTime transactionDate) {
		super();
		this.transactionId = transactionId;
		this.userId = userId;
		this.amount = amount;
		this.transactionType = transactionType;
		this.transactionDate = transactionDate;
	}

	public WalletTransaction() {
	}

}
