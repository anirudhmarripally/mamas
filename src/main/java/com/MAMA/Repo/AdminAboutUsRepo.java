package com.MAMA.Repo;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.AdminAboutUs;
import com.MAMA.Models.Vendor;

@Repository
public interface AdminAboutUsRepo extends JpaRepository<AdminAboutUs, Long>{

	
//	Optional<AdminAboutUs> findByUserUserId(Long userId);
//
//	Optional<Vendor> findByVendorVendorId(Long vendorId);
//
//	Optional<Vendor> findByVendor_VendorId(Long vendorId);

//	Optional<Vendor> findByVendorId(Long vendorId);
	
	Optional<AdminAboutUs> findByVendorVendorId(Long vendorId);
}
