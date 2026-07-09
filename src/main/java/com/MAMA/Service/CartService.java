package com.MAMA.Service;

import com.MAMA.Models.Cart;

import com.MAMA.Models.CartItems;
import com.MAMA.Paylods.CartItemsDto;

public interface CartService {

	Cart addItemToCart(Long userId, CartItemsDto itemData);

	Cart getCartByUserId(Long userId);

	void removeItemFromCart(Long userId, Long itemId);

	void clearCart(Long userId);

	int countItemsInCart(Long userId);

	CartItems getDishByIdInCart(Long cartId, Long dishId);

	void itemRemoveFromCart(Long userId, Long dishId);

	Cart addItemToCartByVendor(Long vendorId, CartItemsDto itemData);

	Cart getCartByVendorId(Long vendorId);

	void removeItemFromVendorCart(Long vendorId, Long itemId);

	void clearVendorCart(Long vendorId);

	int countVendorItemsInCart(Long vendorId);

	void itemRemoveFromvendorCart(Long vendorId, Long dishId);

}
