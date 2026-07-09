package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Wallet;
import com.MAMA.Paylods.WalletTransactionDto;
import com.MAMA.Paylods.WalletUpdateDto;

public interface WalletService {

//	Wallet addMoney(Long userId, Double amount);

	Optional<Wallet> getWalletByUserId(Long userId);

	List<Wallet> addMoneyForMultipleUsers(List<WalletUpdateDto> walletUpdates);

	Wallet addCompanyCreditedAmount(Long userId, Double amount, String description);

}
