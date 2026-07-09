package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Wallet;
import com.MAMA.Models.WalletTransaction;
import com.MAMA.Paylods.WalletTransactionDto;
import com.MAMA.Repo.WalletRepo;
import com.MAMA.Repo.WalletTransactionRepo;
import com.MAMA.Service.WalletTransactionService;

@Service
public class WalletTransactionServiceImpl implements WalletTransactionService {

	@Autowired
	WalletRepo walletRepo;

	@Autowired
	WalletTransactionRepo walletTransactionRepo;

	@Override
	public Optional<WalletTransactionDto> getTransactionByUserId(Long userId) {
		Optional<Wallet> optionalWallet = walletRepo.findByUserId(userId);

		if (optionalWallet.isEmpty()) {
			return Optional.empty(); // If wallet doesn't exist for the given userId
		}

		Wallet wallet = optionalWallet.get(); // Retrieve the Wallet object from Optional

		// Fetch transactions related to the userId
		List<WalletTransaction> transactions = walletTransactionRepo.findByUserId(userId);

		// Create and populate the WalletTransactionDto
		WalletTransactionDto dto = new WalletTransactionDto();
		dto.setBalance(wallet.getBalance()); // Access balance from the Wallet object
		dto.setTransactions(transactions); // Set the list of transactions

		return Optional.of(dto);
	}

	@Override
	public List<WalletTransaction> getAll() {
		List<WalletTransaction> list = this.walletTransactionRepo.findAll();
		return list;
	}

}
