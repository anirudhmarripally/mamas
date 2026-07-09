package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.Franchises;

public interface FranchisesRepo extends JpaRepository<Franchises, Long> {

	Optional<Franchises> findFirstByOrderByFranchiseIdDesc();

}
