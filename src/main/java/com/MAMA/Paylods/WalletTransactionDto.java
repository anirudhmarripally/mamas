package com.MAMA.Paylods;

import java.util.List;

import com.MAMA.Models.WalletTransaction;

public class WalletTransactionDto {

	private Double balance;
	private List<WalletTransaction> transactions;

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public List<WalletTransaction> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<WalletTransaction> transactions) {
		this.transactions = transactions;
	}

}
