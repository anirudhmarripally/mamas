package com.MAMA.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.WalletTransaction;
import com.MAMA.Paylods.WalletTransactionDto;
import com.MAMA.Service.WalletTransactionService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/transactions")

public class WalletTransactionController {

	@Autowired
	WalletTransactionService transactionService;

	@GetMapping("/get/{userId}")
	public ResponseEntity<?> getTransactions(@PathVariable Long userId) {
		Optional<WalletTransactionDto> dto = this.transactionService.getTransactionByUserId(userId);
		if (dto.isPresent()) {
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Details Not Found", HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAllTransactions() {
		List<WalletTransaction> list = this.transactionService.getAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

}
