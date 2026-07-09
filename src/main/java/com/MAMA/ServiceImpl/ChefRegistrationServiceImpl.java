package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.ChefRegistration;
import com.MAMA.Repo.ChefRegistrationRepo;
import com.MAMA.Service.ChefRegistrationService;

@Service
public class ChefRegistrationServiceImpl implements ChefRegistrationService {

	@Autowired
	ChefRegistrationRepo chefRepo;

	@Override
	public ChefRegistration addChef(ChefRegistration chefRegistration) {
		try {

			this.chefRepo.save(chefRegistration);
		} catch (Exception e) {

			System.err.println("Error saving chef registration: " + e.getMessage());

			throw new RuntimeException("Error saving chef registration", e);
		}

		return chefRegistration;
	}

	@Override
	public List<ChefRegistration> getAll() {
		return this.chefRepo.findAll();
	}

	@Override
	public boolean authenticate(String emailId, String password) {
		Optional<ChefRegistration> chefOptional = this.chefRepo.findByEmailId(emailId);
		if (chefOptional.isPresent()) {
			ChefRegistration login = chefOptional.get();
			return login.getPassword().equals(password);
		}
		return false;
	}

}
