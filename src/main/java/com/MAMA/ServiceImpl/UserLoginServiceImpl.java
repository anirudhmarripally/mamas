package com.MAMA.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.MAMA.Models.User;
import com.MAMA.Paylods.UserLoginDto;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.UserLoginService;

@Service
public class UserLoginServiceImpl implements UserLoginService {

	@Autowired
	UserRepo userRepo;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Override
	public User authenticate(UserLoginDto userLoginDto) {
		if (userLoginDto.getIdentifier() == null || userLoginDto.getPassword() == null) {
			throw new IllegalArgumentException("Email/Mobile and Password must be provided");
		}

		User user = null;

		// Check if identifier is an email or mobile number
		if (userLoginDto.getIdentifier().contains("@")) {
			user = userRepo.findByEmailId(userLoginDto.getIdentifier());
		} else {
			user = userRepo.findByMobileNumber(userLoginDto.getIdentifier());
		}

		// If user is not found in the database, throw an exception
		if (user == null) {
			throw new IllegalArgumentException("You are not Registered With The Given MobileNumber/EmailId");
		}

		// Check if the password matches
		if (!passwordEncoder.matches(userLoginDto.getPassword(), user.getPassword())) {
			throw new IllegalArgumentException("Invalid password");
		}

		return user;
	}

}
