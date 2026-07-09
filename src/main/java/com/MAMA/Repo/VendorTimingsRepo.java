package com.MAMA.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.VendorTimings;

@Repository
public interface VendorTimingsRepo extends JpaRepository<VendorTimings, Long>{
	List<VendorTimings> findByVendorId(Long vendorId);
}

