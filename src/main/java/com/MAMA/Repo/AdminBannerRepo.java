package com.MAMA.Repo;

import java.util.Optional;



import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.AdminBannerEntity;

//import com.MAMA.Models.AdminBannerEntity;


public interface AdminBannerRepo extends JpaRepository<AdminBannerEntity, Long>{
	
//	Optional<AdminBannerEntity> findByUserUserId(Long userId);

	Optional<AdminBannerEntity> findByVendorVendorId(Long vendorId);

}
