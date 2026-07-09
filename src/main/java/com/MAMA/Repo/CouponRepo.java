package com.MAMA.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Coupon;

public interface CouponRepo extends JpaRepository<Coupon, Long> {

	Optional<Coupon> findByUserId(Long userId);

	Optional<Coupon> findByCouponCode(String couponCode);

	Coupon findByUserIdAndCouponCode(Long userId, String couponCode);

	List<Coupon> findAllByUserId(Long userId);
	
	@Modifying
	@Query(value = "DELETE FROM coupon WHERE user_id = :userId", nativeQuery = true)
	void deleteByUserId(@Param("userId") Long userId);


}
