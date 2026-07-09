package com.MAMA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Paylods.ForgotPasswordDto;
import com.MAMA.Paylods.ResetPasswordDto;
import com.MAMA.Service.ForgotPasswordService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/forgot")

public class ForgotPasswordController {

	@Autowired
	ForgotPasswordService forgotPasswordService;

	@PostMapping("/password")
	public ResponseEntity<?> processForgotPassword(@RequestBody ForgotPasswordDto forgotPasswordDto) {
		try {
			forgotPasswordService.processForgotPassword(forgotPasswordDto);
			return new ResponseEntity<>("Password reset instructions have been sent to your email.", HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			// Respond with a more detailed message when user is not found
			return new ResponseEntity<>("No user found with provided identifier:", HttpStatus.BAD_REQUEST); // Send the
																											// exception
																											// message
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while processing your request. Please try again.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/reset/{token}")
	public ResponseEntity<String> resetPassword(@PathVariable("token") String token,
			@RequestBody ResetPasswordDto resetPasswordDto) {
		try {
			forgotPasswordService.resetPassword(token, resetPasswordDto.getNewPassword(),
					resetPasswordDto.getConfirmPassword());
			return ResponseEntity.ok("Password has been reset successfully.");
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Error resetting password: " + e.getMessage());
		}
	}

//	
//	@PostMapping("/reset")
//    public ResponseEntity<String> resetPassword(@RequestParam("token") String token, @RequestBody ResetPasswordDto resetPasswordDto) {
//        try {
//        	forgotPasswordService.resetPassword(token, resetPasswordDto.getNewPassword());
//            return ResponseEntity.ok("Password has been reset successfully.");
//        } catch (Exception e) {
//            return ResponseEntity.badRequest().body("Error resetting password: " + e.getMessage());
//        }
//    }

//	-----------------------To Send The Mail without Using Token------------------------

//	 @PostMapping("/forgot-password")
//	    public ResponseEntity<String> forgotPassword(@RequestBody ForgotPasswordDto forgotPasswordDto) {
//	        try {
//	        	forgotPasswordService.processForgotPassword(forgotPasswordDto);
//	            return ResponseEntity.ok("Password reset email sent successfully.");
//	        } catch (Exception e) {
//	            return ResponseEntity.badRequest().body(e.getMessage());
//	        }
//	    }
//
//	    @PostMapping("/reset-password/{userId}")
//	    public ResponseEntity<String> resetPassword(@PathVariable Long userId, @RequestBody String newPassword) {
//	        try {
//	        	forgotPasswordService.resetPassword(userId, newPassword);
//	            return ResponseEntity.ok("Password reset successfully.");
//	        } catch (Exception e) {
//	            return ResponseEntity.badRequest().body(e.getMessage());
//	        }
//	    }

}
