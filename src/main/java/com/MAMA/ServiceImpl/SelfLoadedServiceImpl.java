package com.MAMA.ServiceImpl;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.PaymentStatus;
import com.MAMA.Helper.EnumCollections.WalletTypes;
import com.MAMA.Models.SelfLoadedEntity;
import com.MAMA.Models.User;
import com.MAMA.Models.Wallet;
import com.MAMA.Models.WalletTransaction;
import com.MAMA.Paylods.PaymentStatusDto;
import com.MAMA.Repo.SelfLoadedRepo;
import com.MAMA.Repo.WalletRepo;
import com.MAMA.Repo.WalletTransactionRepo;
import com.MAMA.Service.SelfLoadedService;
import com.Util.ResourceNotFoundException;

@Service

public class SelfLoadedServiceImpl implements SelfLoadedService {
	@Autowired
	SelfLoadedRepo selfLoadedRepo;

	@Autowired
	WalletRepo walletRepo;

	@Autowired
	WalletTransactionRepo walletTransactionRepo;

	@Override
	public PaymentStatusDto editById(PaymentStatusDto paymentStatusDto, Long selfId) {
		Optional<SelfLoadedEntity> optional = this.selfLoadedRepo.findById(selfId);

		if (optional.isPresent()) {
			SelfLoadedEntity entity = optional.get();

			if (paymentStatusDto.getPaymentStatus() != null) {
				entity.setPaymentStatus(paymentStatusDto.getPaymentStatus());

				if (paymentStatusDto.getPaymentStatus() == PaymentStatus.PAID) {

					Double amount = entity.getAmount(); // self-loaded amount
					Double cashbackPercentage = entity.getPercentageAddition(); // e.g., 5 for 5%

					// Calculate cashback
					Double cashback = (amount * cashbackPercentage) / 100;

					// Fetch Wallet
					Wallet wallet = walletRepo.findByUserId(entity.getUserId())
							.orElseThrow(() -> new ResourceNotFoundException("Wallet not found"));

					// Null-check and initialize wallet fields if needed
					if (wallet.getSelfCreditedAmount() == null)
						wallet.setSelfCreditedAmount(0.0);
					if (wallet.getCashbacks() == null)
						wallet.setCashbacks(0.0);
					if (wallet.getCompanyCreditedAmount() == null)
						wallet.setCompanyCreditedAmount(0.0);

					// Update self-loaded amount
					wallet.setSelfCreditedAmount(wallet.getSelfCreditedAmount() + amount);

					// Update cashback
					wallet.setCashbacks(wallet.getCashbacks() + cashback);

					// Recalculate balance
					double newBalance = wallet.getSelfCreditedAmount() + wallet.getCashbacks()
							+ wallet.getCompanyCreditedAmount();
					wallet.setBalance(newBalance);

					walletRepo.save(wallet);

					// Save wallet transaction - Self loaded
					WalletTransaction transaction = new WalletTransaction();
					transaction.setUserId(entity.getUserId());
					transaction.setAmount(amount);
					transaction.setTransactionType("CREDIT");
					transaction.setWalletTypes(WalletTypes.Self_Credited_Amount);
					transaction.setDescription("Amount added by User");
					transaction.setTransactionDate(LocalDateTime.now());
					walletTransactionRepo.save(transaction);

					// Save wallet transaction - Cashback
					WalletTransaction cashbackTxn = new WalletTransaction();
					cashbackTxn.setUserId(entity.getUserId());
					cashbackTxn.setAmount(cashback);
					cashbackTxn.setTransactionType("CREDIT");
					cashbackTxn.setWalletTypes(WalletTypes.Cashbacks);
					cashbackTxn.setDescription("Cashback on self-loaded amount");
					cashbackTxn.setTransactionDate(LocalDateTime.now());
					walletTransactionRepo.save(cashbackTxn);
				}
			}

			SelfLoadedEntity updatedEntity = selfLoadedRepo.save(entity);
			return convertToDto(updatedEntity);
		} else {
			throw new ResourceNotFoundException("Record Not Found With The Id: " + selfId);
		}
	}

	private PaymentStatusDto convertToDto(SelfLoadedEntity updatedEntity) {
		PaymentStatusDto dto = new PaymentStatusDto();
		dto.setPaymentStatus(updatedEntity.getPaymentStatus());
		return dto;
	}

	@Override
	public SelfLoadedEntity addAmount(SelfLoadedEntity selfLoadedEntity) {
		SelfLoadedEntity entity = this.selfLoadedRepo.save(selfLoadedEntity);
		return entity;
	}

}
