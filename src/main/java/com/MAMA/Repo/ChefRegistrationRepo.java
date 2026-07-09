package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.ChefRegistration;

public interface ChefRegistrationRepo extends JpaRepository<ChefRegistration, Long> {

	Optional<ChefRegistration> findByEmailId(String emailId);

}
