package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.MAMA.Models.VendorEnquiry;


@Repository
public interface VendorEnquiryRepo extends JpaRepository<VendorEnquiry, Long>{
	Optional<VendorEnquiry> findByUsernameAndPassword(String useranme, String password);

	Optional<VendorEnquiry> findByUsername(String username);
	boolean existsByUsername(String username);
    boolean existsByEmail(String email);

	VendorEnquiry findByEmail(String email);
}
