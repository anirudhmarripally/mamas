package com.MAMA.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Orders;

public interface OrdersRepo extends JpaRepository<Orders, Long> {

	List<Orders> findAllByUserId(Long UserId);

	@Modifying
	@Query(value = "DELETE FROM orders_table WHERE user_id = :userId", nativeQuery = true)
	void deleteByUserId(@Param("userId") Long userId);

	Long countByUserId(Long userId);

	List<Orders> findAllByVendorId(Long vendorId);

}
