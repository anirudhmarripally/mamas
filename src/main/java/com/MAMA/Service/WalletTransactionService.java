package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.WalletTransaction;
import com.MAMA.Paylods.WalletTransactionDto;

public interface WalletTransactionService {

	Optional<WalletTransactionDto> getTransactionByUserId(Long userId);
	
	List<WalletTransaction> getAll();

}
