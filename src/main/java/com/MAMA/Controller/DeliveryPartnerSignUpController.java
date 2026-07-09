package com.MAMA.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.DeliveryPartnerSignUp;
import com.MAMA.Paylods.DeliveryPartnerLoginDto;
import com.MAMA.Paylods.DeliveryPartnerSignUpDto;
import com.MAMA.Service.DeliveryPartnerSignUpService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/signup")

public class DeliveryPartnerSignUpController {
	@Autowired
	DeliveryPartnerSignUpService partnerSignUpService;

	@PostMapping("/deliveryPartner")
	public ResponseEntity<?> addDeliveryPartner(@RequestBody DeliveryPartnerSignUpDto deliveryPartnerSignUpDto) {
		DeliveryPartnerSignUp dto = this.partnerSignUpService.addDeliveryPartner(deliveryPartnerSignUpDto);
		return new ResponseEntity<>(dto, HttpStatus.CREATED);

	}
	
	@PostMapping("/login/deliverypartner")
	public ResponseEntity<?> loginUser(@RequestBody DeliveryPartnerLoginDto loginDto) {
		try {
			DeliveryPartnerSignUp partner = this.partnerSignUpService.partnerAuthenticate(loginDto);

			loginDto.setPartnerId(partner.getPartnerId()); // Set the userId from the User entity

			// Create a response object that includes only the userId
			Map<String, Object> response = new HashMap<>();
			response.put("partnerId", loginDto.getPartnerId());

			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (IllegalArgumentException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred during login. Please try again.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
