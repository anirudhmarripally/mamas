package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Cart;
import com.MAMA.Models.CartItems;

public interface CartItemsRepo extends JpaRepository<CartItems, Long> {

	int countByCart(Cart cart);

//	void deleteByCartId(Long cartId);
	
	@Modifying
	@Query("DELETE FROM CartItems ci WHERE ci.cart.cartId = :cartId")
	void deleteByCartId(@Param("cartId") Long cartId);


}
