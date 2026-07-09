package com.MAMA.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Cart;

public interface CartRepo extends JpaRepository<Cart, Long> {

	Optional<Cart> findByUserId(Long userId);

	@Modifying
	@Query(value = "DELETE FROM cart WHERE user_id = :userId", nativeQuery = true)
	void deleteByUserId(@Param("userId") Long userId);

	List<Cart> findAllCartsByUserId(Long userId);
	
	@Query(value = "SELECT c.* FROM cart c JOIN cart_items i ON c.cart_id = i.cart_id WHERE c.user_id = :userId AND i.dish_id = :dishId", nativeQuery = true)
	Optional<Cart> findCartByUserIdAndDishId(@Param("userId") Long userId, @Param("dishId") Long dishId);

	Optional<Cart> findByVendorId(Long vendorId);


}
