package com.MAMA.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.ChefRegistration;
import com.MAMA.Paylods.AdminChefLoginDto;
import com.MAMA.Service.ChefRegistrationService;
import com.Util.JwtUtil;
import com.Util.LoginResponse;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/chef")

public class ChefRegistrationController {

	@Autowired
	ChefRegistrationService chefService;

	@Autowired
	JwtUtil jwtUtil;

	@PostMapping("/registration")
	public ResponseEntity<?> addChef(@RequestBody ChefRegistration chefRegistration) {
		try {
			this.chefService.addChef(chefRegistration);
			return new ResponseEntity<>("Chef Registered Successfully", HttpStatus.OK);
		} catch (IllegalArgumentException e) {

			return new ResponseEntity<>("Invalid input data: " + e.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while registering the chef: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getall")
	public ResponseEntity<?> getAll() {
		List<ChefRegistration> list = this.chefService.getAll();
		if (list.isEmpty())
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		else {
			return new ResponseEntity<>(list, HttpStatus.OK);
		}
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AdminChefLoginDto loginDto) {
		boolean isAuthenticated = chefService.authenticate(loginDto.getEmailId(), loginDto.getPassword());
		if (isAuthenticated) {
			String token = jwtUtil.generateToken(loginDto.getEmailId());
			LoginResponse response = new LoginResponse("Login Successful", token);
			return ResponseEntity.ok(response);
		} else {
			return new ResponseEntity<>("Invalid username or password", HttpStatus.UNAUTHORIZED);
		}
	}

}
