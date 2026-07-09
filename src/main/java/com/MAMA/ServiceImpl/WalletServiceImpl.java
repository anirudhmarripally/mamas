package com.MAMA.ServiceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.WalletTypes;
import com.MAMA.Models.Wallet;
import com.MAMA.Models.WalletTransaction;
import com.MAMA.Paylods.WalletTransactionDto;
import com.MAMA.Paylods.WalletUpdateDto;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Repo.WalletRepo;
import com.MAMA.Repo.WalletTransactionRepo;
import com.MAMA.Service.WalletService;

import jakarta.transaction.Transactional;

@Service
public class WalletServiceImpl implements WalletService {

	@Autowired
	WalletRepo walletRepo;

	@Autowired
	UserRepo userRepo;

	@Autowired
	WalletTransactionRepo walletTransactionRepo;

//	@Override
//	@Transactional
//	public Wallet addMoney(Long userId, Double amount) {
//		// Try to find the wallet by userId
//		Optional<Wallet> walletOpt = walletRepo.findByUserId(userId);
//
//		Wallet wallet;
//
//		if (walletOpt.isEmpty()) {
//			// If no wallet exists for the user, create a new wallet
//			wallet = new Wallet();
//			wallet.setUserId(userId);
//			wallet.setBalance(amount); // Set the initial balance to the deposited amount
//			wallet = walletRepo.save(wallet); // Save the new wallet to the database
//		} else {
//			// If wallet exists, update the balance
//			wallet = walletOpt.get();
//			wallet.setBalance(wallet.getBalance() + amount); // Update the existing balance
//			wallet = walletRepo.save(wallet); // Save the updated wallet
//		}
//
//		// Save the transaction record
//		WalletTransaction transaction = new WalletTransaction();
//		transaction.setUserId(userId);
//		transaction.setAmount(amount);
//		transaction.setTransactionType("DEPOSIT");
//		transaction.setTransactionDate(LocalDateTime.now());
//
//		walletTransactionRepo.save(transaction); // Save the transaction
//
//		return wallet; // Return the wallet (new or updated)
//	}
	
	@Override
	@Transactional
	public Wallet addCompanyCreditedAmount(Long userId, Double amount, String description) {
	    Wallet wallet = walletRepo.findByUserId(userId).orElseGet(() -> {
	        Wallet newWallet = new Wallet();
	        newWallet.setUserId(userId);
	        newWallet.setCompanyCreditedAmount(0.0);
	        newWallet.setSelfCreditedAmount(0.0);
	        newWallet.setEarnedAmount(0.0);
	        newWallet.setCashbacks(0.0);
	        newWallet.setBalance(0.0);
	        return newWallet;
	    });

	    // Update company credited amount
	    wallet.setCompanyCreditedAmount(wallet.getCompanyCreditedAmount() + amount);

	    // Recalculate total balance
	    double newBalance = wallet.getCompanyCreditedAmount()
	                       + wallet.getSelfCreditedAmount()
	                       + wallet.getEarnedAmount()
	                       + wallet.getCashbacks();
	    wallet.setBalance(newBalance);

	    // Set latest description
//	    wallet.setDescription(description);

	    walletRepo.save(wallet);

	    // Save wallet transaction
	    WalletTransaction transaction = new WalletTransaction();
	    transaction.setUserId(userId);
	    transaction.setAmount(amount);
	    transaction.setTransactionType("DEPOSIT");
	    transaction.setWalletTypes(WalletTypes.Company_Credited_Amount);
	    transaction.setTransactionDate(LocalDateTime.now());
	    transaction.setDescription(description); // if your WalletTransaction entity has this field

	    walletTransactionRepo.save(transaction);

	    return wallet;
	}


	@Override
	@Transactional
	public List<Wallet> addMoneyForMultipleUsers(List<WalletUpdateDto> walletUpdates) {
		List<Wallet> updatedWallets = new ArrayList<>();
		List<WalletTransaction> transactions = new ArrayList<>();

		for (WalletUpdateDto update : walletUpdates) {
			Optional<Wallet> walletOpt = walletRepo.findByUserId(update.getUserId());

			Wallet wallet;
			if (walletOpt.isPresent()) {
				// If wallet exists, update the balance
				wallet = walletOpt.get();
				wallet.setBalance(wallet.getBalance() + update.getAmount());
			} else {
				// If wallet doesn't exist, create a new wallet
				wallet = new Wallet();
				wallet.setUserId(update.getUserId());
				wallet.setBalance(update.getAmount()); // Set the initial balance to the deposited amount
				walletRepo.save(wallet); // Save the new wallet
			}

			updatedWallets.add(wallet);

			// Create a transaction record
			WalletTransaction transaction = new WalletTransaction();
			transaction.setUserId(update.getUserId());
			transaction.setAmount(update.getAmount());
			transaction.setTransactionType("DEPOSIT");
			transaction.setTransactionDate(LocalDateTime.now());

			transactions.add(transaction);
		}

		walletRepo.saveAll(updatedWallets); // Save all wallets in batch
		walletTransactionRepo.saveAll(transactions); // Save all transactions in batch

		return updatedWallets;
	}

	@Override
	public Optional<Wallet> getWalletByUserId(Long userId) {
		Optional<Wallet> wallet = this.walletRepo.findByUserId(userId);
		return wallet;
	}

}
