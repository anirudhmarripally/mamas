package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.Branches;

public interface BranchesRepo extends JpaRepository<Branches, Long> {

	Optional<Branches> findFirstByOrderByBranchIdDesc();

}
