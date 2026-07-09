package com.MAMA.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Wallet;
import com.MAMA.Paylods.WalletUpdateDto;
import com.MAMA.Service.WalletService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/wallet")
public class WalletController {
	@Autowired
	WalletService walletService;
//	
//	 @PostMapping("/addmoney/{userId}")
//	    public ResponseEntity<Wallet> addMoney(@PathVariable Long userId, @RequestParam Double amount) {
//	        Wallet updatedWallet = walletService.addMoney(userId, amount);
//	        return ResponseEntity.ok(updatedWallet);
//	    }

	@PostMapping("/addmoney/bulk")
	public ResponseEntity<List<Wallet>> addMoneyForMultipleUsers(@RequestBody List<WalletUpdateDto> walletUpdates) {
		List<Wallet> updatedWallets = walletService.addMoneyForMultipleUsers(walletUpdates);
		return ResponseEntity.ok(updatedWallets);
	}
	
	@GetMapping("/getwallet/{userId}")
	public ResponseEntity<?> getWalletMoney (@PathVariable Long userId) {
		Optional<Wallet> opt = this.walletService.getWalletByUserId(userId);
		return new ResponseEntity<>(opt, HttpStatus.OK);
	}

}
