package com.MAMA.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.MAMA.Models.DeliveryPartnerSignUp;
import com.MAMA.Models.User;
import com.MAMA.Paylods.DeliveryPartnerLoginDto;
import com.MAMA.Paylods.DeliveryPartnerSignUpDto;
import com.MAMA.Paylods.UserLoginDto;
import com.MAMA.Repo.DeliveryPartnerSignUpRepo;
import com.MAMA.Service.DeliveryPartnerSignUpService;

@Service

public class DeliveryPartnerSignUpServiceImpl implements DeliveryPartnerSignUpService {
	@Autowired
	DeliveryPartnerSignUpRepo deliveryPartnerSignUpRepo;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	JavaMailSender javaMailSender;

	@Override
	public DeliveryPartnerSignUp addDeliveryPartner(DeliveryPartnerSignUpDto dto) {
		if (dto.getUserName() == null || dto.getEmailId() == null || dto.getMobileNumber() == null) {
			throw new IllegalArgumentException("Username, email, and mobile number must be provided");
		}

		// Check if email or mobile already exists
		boolean emailExists = dto.getEmailId() != null
				&& deliveryPartnerSignUpRepo.findByEmailId(dto.getEmailId()) != null;
		boolean mobileExists = dto.getMobileNumber() != null
				&& deliveryPartnerSignUpRepo.findByMobileNumber(dto.getMobileNumber()) != null;

		if (emailExists && mobileExists) {
			throw new IllegalArgumentException("Email and Mobile number already in use");
		} else if (emailExists) {
			throw new IllegalArgumentException("Email already in use");
		} else if (mobileExists) {
			throw new IllegalArgumentException("Mobile number already in use");
		}

		String userNamePart = dto.getUserName().substring(0, Math.min(3, dto.getUserName().length())).toUpperCase();
		String emailPart = dto.getEmailId().substring(0, Math.min(3, dto.getEmailId().length())).toUpperCase();
		String mobilePart = dto.getMobileNumber().replaceAll("\\D", "");
		mobilePart = mobilePart.length() >= 3 ? mobilePart.substring(mobilePart.length() - 3) : mobilePart;

		String partnerUserId = userNamePart + emailPart + mobilePart;

		DeliveryPartnerSignUp partner = new DeliveryPartnerSignUp();
		partner.setUserName(dto.getUserName());
		partner.setEmailId(dto.getEmailId());
		partner.setMobileNumber(dto.getMobileNumber());
		partner.setPartnerUserId(partnerUserId);

		String rawPassword = dto.getPassword(); // Save raw before encoding
		partner.setPassword(passwordEncoder.encode(rawPassword));

		DeliveryPartnerSignUp savedPartner = this.deliveryPartnerSignUpRepo.save(partner);

		if (savedPartner.getEmailId() != null) {
			sendPartnerConfirmationEmail(savedPartner, rawPassword); // Send email with password
		}

		return savedPartner;
	}

	private void sendPartnerConfirmationEmail(DeliveryPartnerSignUp partner, String rawPassword) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(partner.getEmailId());
		mailMessage.setSubject("Welcome to MaaMaa's House - Delivery Partner Registration");
		mailMessage.setText("Dear " + partner.getUserName() + ",\n\n"
				+ "Thank you for signing up as a delivery partner with MaaMaa's House!\n\n"
				+ "Here are your login credentials:\n" + "Partner User ID: " + partner.getPartnerUserId() + "\n"
				+ "Password: " + rawPassword + "\n\n" + "Please keep this information confidential.\n\n"
				+ "Best regards,\nMaaMaa's House Team");

		javaMailSender.send(mailMessage);
	}

	@Override
	public DeliveryPartnerSignUp partnerAuthenticate(DeliveryPartnerLoginDto partnerLoginDto) {
		if (partnerLoginDto.getIdentifier() == null || partnerLoginDto.getPassword() == null) {
			throw new IllegalArgumentException("Email/Mobile/PartnerUserId and Password must be provided");
		}

		DeliveryPartnerSignUp partner = null;

		if (partnerLoginDto.getIdentifier().contains("@")) {
			partner = deliveryPartnerSignUpRepo.findByEmailId(partnerLoginDto.getIdentifier());
		} else if (partnerLoginDto.getIdentifier().matches("\\d+")) {
			partner = deliveryPartnerSignUpRepo.findByMobileNumber(partnerLoginDto.getIdentifier());
		} else {
			partner = deliveryPartnerSignUpRepo.findByPartnerUserId(partnerLoginDto.getIdentifier());
		}

		// If user is not found in the database, throw an exception
		if (partner == null) {
			throw new IllegalArgumentException("You are not Registered With The Given MobileNumber/EmailId/PartnerUserId");
		}

		// Check if the password matches
		if (!passwordEncoder.matches(partnerLoginDto.getPassword(), partner.getPassword())) {
			throw new IllegalArgumentException("Invalid password");
		}

		return partner;
	}

}
