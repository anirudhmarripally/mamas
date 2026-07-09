package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Checkout;

public interface CheckoutRepo extends JpaRepository<Checkout, Long> {

	Optional<Checkout> findByUserId(Long userId);

//	double getTotalSpentByUserInMonth(Long userId, int monthValue);
	
	@Modifying
	@Query(value = "DELETE FROM checkout WHERE user_id = :userId", nativeQuery = true)
	void deleteByUserId(@Param("userId") Long userId);

}
