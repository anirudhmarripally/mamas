package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.ChefRegistration;

public interface ChefRegistrationService {

	ChefRegistration addChef(ChefRegistration chefRegistration);

	List<ChefRegistration> getAll();

	boolean authenticate(String emailId, String password);

}
