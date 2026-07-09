package com.MAMA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Paylods.CartCheckOutListDto;
import com.MAMA.Service.CheckoutService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/checkout")

public class CheckoutController {

	@Autowired
	CheckoutService checkoutService;

	@PostMapping("/save/{userId}")
	public ResponseEntity<CartCheckOutListDto> saveCheckout(@PathVariable Long userId,
			@RequestBody CartCheckOutListDto cartCheckOutListDto) {
		try {
			CartCheckOutListDto savedDto = checkoutService.saveDto(cartCheckOutListDto, userId);
			return new ResponseEntity<>(savedDto, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<?> getCheckoutByUserId(@PathVariable Long id) {
		CartCheckOutListDto checkoutDto = checkoutService.getCheckoutById(id);
		return new ResponseEntity<>(checkoutDto, HttpStatus.OK);
	}

}
