package com.MAMA.Repo;



import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.MAMA.Models.Vendor;

@Repository
public interface VendorRepo extends JpaRepository<Vendor, Long>{

	Optional<Vendor> findByUserName(String vendorUsername);
	
//	Optional<Vendor> findByUserUserId(Long userId);
	
//	Optional<Vendor> findByUserNameAndPassword(String userName, String password);
}
