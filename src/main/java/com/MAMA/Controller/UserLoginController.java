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

import com.MAMA.Models.User;
import com.MAMA.Paylods.UserLoginDto;
import com.MAMA.Service.UserLoginService;
import com.Util.JwtUtil;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/login")

public class UserLoginController {
	@Autowired
	UserLoginService userLoginService;

	@Autowired
	JwtUtil jwtUtil;

//	-----------------------Response With Token--------------------------

//	@PostMapping("/user")
//	public ResponseEntity<?> loginUser(@RequestBody UserLoginDto loginDto) {
//	    try {
//	        User authenticatedUser = userLoginService.authenticate(loginDto); // Get the authenticated user
//	        String token = jwtUtil.generateToken(authenticatedUser.getEmailId()); // Generate token
//
//	        // Creating a response object that includes the token, userId, and other details
//	        Map<String, Object> responseBody = new HashMap<>();
//	        responseBody.put("message", "Login Successful");
//	        responseBody.put("token", token);
//	        responseBody.put("userId", authenticatedUser.getUserId()); // Add the authenticated user to the response
//
//	        return ResponseEntity.ok(responseBody); // Return the response body
//	    } catch (IllegalArgumentException e) {
//	        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
//	    } catch (Exception e) {
//	        return new ResponseEntity<>("An error occurred during login. Please try again.", HttpStatus.INTERNAL_SERVER_ERROR);
//	    }
//	}

	@PostMapping("/user")
	public ResponseEntity<?> loginUser(@RequestBody UserLoginDto loginDto) {
		try {
			User user = this.userLoginService.authenticate(loginDto);

			loginDto.setUserId(user.getUserId()); // Set the userId from the User entity

			// Create a response object that includes only the userId
			Map<String, Object> response = new HashMap<>();
			response.put("userId", loginDto.getUserId());

			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (IllegalArgumentException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred during login. Please try again.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
