package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.VendorEnquiry;
import com.MAMA.Models.VendorSubscription;

public interface VendorSubscriptionRepo extends JpaRepository<VendorSubscription, Long>{

	Optional<VendorSubscription> findTopByVendorEnquiry_VendorIdOrderByEndDateDesc(Long vendorId);


}
