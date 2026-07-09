package com.MAMA.ServiceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.SignIn;
import com.MAMA.Repo.SignInRepo;
import com.MAMA.Service.SignInService;

@Service
public class SignInServiceImpl implements SignInService {
	@Autowired
	SignInRepo signinRepo;

	@Override
	public boolean authenticate(String username, String password) {
		Optional<SignIn> userOptional = this.signinRepo.findByUsername(username);
		if (userOptional.isPresent()) {
			SignIn signIn = userOptional.get();
			return signIn.getPassword().equals(password);
		}
		return false;
	}

}
