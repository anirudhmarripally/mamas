package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.BillingSetup;
import com.MAMA.Models.Vendor;

@Repository
public interface BillingSetupRepo extends JpaRepository<BillingSetup, Long>{
//	Optional<BillingSetup> findByVendorId(Long vendorId);
//	List<BillingSetup> findByVendorId(Long vendorId);

	Optional<BillingSetup> findByVendor_VendorId(Long vendorId);
}
