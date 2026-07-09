package com.MAMA.ServiceImpl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.MAMA.Models.User;
import com.MAMA.Paylods.ForgotPasswordDto;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.ForgotPasswordService;
import com.Util.ResourceNotFoundException;

@Service
public class ForgotPasswordServiceImpl implements ForgotPasswordService {

	@Autowired
	UserRepo userRepo;

	@Autowired
	JavaMailSender mailSender;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Override
	public void processForgotPassword(ForgotPasswordDto forgotPasswordDto) {
		try {
			String identifier = forgotPasswordDto.getIdentifier();
			User user = userRepo.findByEmailIdOrMobileNumber(identifier, identifier);

			if (user == null) {
				throw new ResourceNotFoundException("No user found with provided identifier: " + identifier);
			}

			String resetToken = UUID.randomUUID().toString();
			LocalDateTime expiryTime = LocalDateTime.now().plusHours(1);

			user.setResetToken(resetToken);
			user.setResetTokenExpiry(expiryTime);
			userRepo.save(user);

			SimpleMailMessage mailMessage = new SimpleMailMessage();
			mailMessage.setTo(user.getEmailId());
			mailMessage.setSubject("Password Reset Request");
			mailMessage.setText("To reset your password, click the following link: "
					+ "http://localhost:3000/resetpassword?token=" + resetToken);

//	            mailMessage.setText("To reset your password, click the following link: " +
//	                    "http://localhost/latest-file/maamaas/email-login.php?token=" + resetToken);

			mailSender.send(mailMessage);
		} catch (Exception e) {
			// Log the exception for debugging purposes
			e.printStackTrace();
			throw new RuntimeException("Error processing forgot password request: " + e.getMessage());
		}
	}

	@Override
	public void resetPassword(String token, String newPassword, String confirmPassword) {
		// Find user by reset token
		User user = userRepo.findByResetToken(token);
		if (user == null) {
			throw new RuntimeException("Invalid token");
		}

		// Check if the token is expired
		if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
			throw new RuntimeException("Expired token");
		}

		// Validate that newPassword and confirmPassword are the same
		if (!newPassword.equals(confirmPassword)) {
			throw new RuntimeException("Passwords do not match");
		}

		String encodedPassword = passwordEncoder.encode(newPassword);
		// Reset password
		user.setPassword(encodedPassword);
		user.setResetToken(null);
		user.setResetTokenExpiry(null);

		// Save updated user entity
		userRepo.save(user);
	}

//	    ----------To Sent The Mail To user By UserId(Without Using Token)-------
//	    @Override
//	    public void processForgotPassword(ForgotPasswordDto forgotPasswordDto) {
//	        try {
//	            Long userId = forgotPasswordDto.getUserId();
//	            User user = userRepo.findById(userId).orElse(null);
//
//	            if (user == null) {
//	                throw new IllegalArgumentException("No user found with provided ID: " + userId);
//	            }
//
//	            String resetToken = UUID.randomUUID().toString();
//	            LocalDateTime expiryTime = LocalDateTime.now().plusHours(1); 
//
//	            user.setResetToken(resetToken);
//	            user.setResetTokenExpiry(expiryTime);
//	            userRepo.save(user);
//
//	            SimpleMailMessage mailMessage = new SimpleMailMessage();
//	            mailMessage.setTo(user.getEmailId());
//	            mailMessage.setSubject("Password Reset Request");
//	            mailMessage.setText("To reset your password, click the following link: " +
//	                    "http://yourapp.com/reset-password?userId=" + userId);
//
//	            mailSender.send(mailMessage);
//	        } catch (Exception e) {
//	            // Log the exception for debugging purposes
//	            e.printStackTrace();
//	            throw new RuntimeException("Error processing forgot password request: " + e.getMessage());
//	        }
//	    }
//
//	    @Override
//	    public void resetPassword(Long userId, String newPassword) {
//	        // Find user by user ID
//	        User user = userRepo.findById(userId).orElse(null);
//	        if (user == null) {
//	            throw new RuntimeException("Invalid user ID");
//	        }
//
//	        // Check if the token is expired
//	        if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
//	            throw new RuntimeException("Expired token");
//	        }
//
//	        // Reset password
//	        user.setPassword(newPassword);
//	        user.setResetToken(null);
//	        user.setResetTokenExpiry(null);
//
//	        // Save updated user entity
//	        userRepo.save(user);
//	    }
//	    

}
