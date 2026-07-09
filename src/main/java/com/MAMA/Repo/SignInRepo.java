package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.SignIn;

public interface SignInRepo extends JpaRepository<SignIn, String> {

	Optional<SignIn> findByUsername(String username);

}
