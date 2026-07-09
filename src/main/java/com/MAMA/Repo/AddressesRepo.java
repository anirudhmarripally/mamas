package com.MAMA.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Addresses;

public interface AddressesRepo extends JpaRepository<Addresses, Long> {

	@Query(value = "SELECT * FROM user_addresses WHERE user_id = :userId", nativeQuery = true)
	List<Addresses> findByUserId(@Param("userId") Long userId);

	@Modifying
	@Query(value = "DELETE FROM user_addresses WHERE user_id = :userId", nativeQuery = true)
	void deleteByUserId(@Param("userId") Long userId);

}
