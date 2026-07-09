package com.MAMA.Controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Cart;
import com.MAMA.Models.CartItems;
import com.MAMA.Paylods.CartItemsDto;
import com.MAMA.Service.CartService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/cart")

public class CartController {

	@Autowired
	CartService cartService;

	@PostMapping("/add1/{vendorId}")
	public ResponseEntity<?> addItemToCartByVendor(@PathVariable Long vendorId, @RequestBody CartItemsDto itemData) {
		try {
			Cart cart = this.cartService.addItemToCartByVendor(vendorId, itemData);
			return new ResponseEntity<>(cart, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("Vendor not found: " + e.getMessage(), HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Error occurred while adding items to the cart",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@PostMapping("/add/{userId}")
	public ResponseEntity<?> addItemToCart(@PathVariable Long userId, @RequestBody CartItemsDto itemData) {
		try {
			Cart cart = this.cartService.addItemToCart(userId, itemData);
			return new ResponseEntity<>(cart, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("User not found: " + e.getMessage(), HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Error occurred while adding items to the cart",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping("/get/{vendorId}")
	public Cart getCartByVendorId(@PathVariable Long vendorId) {
		return cartService.getCartByVendorId(vendorId);
	}

	@GetMapping("/{userId}")
	public Cart getCartByUserId(@PathVariable Long userId) {
		return cartService.getCartByUserId(userId);
	}
	@DeleteMapping("/removeitem/{vendorId}/{itemId}")
	public String removeItemFromVendorCart(@PathVariable Long vendorId, @PathVariable Long itemId) {
		cartService.removeItemFromVendorCart(vendorId, itemId);
		return "Item removed successfully!";
	}

	
	@DeleteMapping("/remove/{userId}/{itemId}")
	public String removeItemFromCart(@PathVariable Long userId, @PathVariable Long itemId) {
		cartService.removeItemFromCart(userId, itemId);
		return "Item removed successfully!";
	}

	@DeleteMapping("/clearp/{vendorId}")
	public String clearVendorCart(@PathVariable Long vendorId) {
		cartService.clearVendorCart(vendorId);
		return "Cart cleared successfully!";
	}
	@DeleteMapping("/clear/{userId}")
	public String clearCart(@PathVariable Long userId) {
		cartService.clearCart(userId);
		return "Cart cleared successfully!";
	}
	@GetMapping("/countp/{vendorId}")
	public ResponseEntity<Integer> getVendorCartItemCount(@PathVariable Long vendorId) {
		int itemCount = cartService.countVendorItemsInCart(vendorId);
		return ResponseEntity.ok(itemCount);
	}

	@GetMapping("/count/{userId}")
	public ResponseEntity<Integer> getCartItemCount(@PathVariable Long userId) {
		int itemCount = cartService.countItemsInCart(userId);
		return ResponseEntity.ok(itemCount);
	}

	@GetMapping("/{cartId}/dish/{dishId}")
	public CartItems getDishByIdInCart(@PathVariable Long cartId, @PathVariable Long dishId) {
		return cartService.getDishByIdInCart(cartId, dishId);
	}

	@DeleteMapping("/removeitemp/{vendorId}/{dishId}")
	public ResponseEntity<String> ItemRemoveFromVendorCart(@PathVariable Long vendorId, @PathVariable Long dishId) {
		cartService.itemRemoveFromvendorCart(vendorId, dishId);
		return ResponseEntity.ok("Item removed from cart successfully.");
	}
	@DeleteMapping("/remove-item/{userId}/{dishId}")
	public ResponseEntity<String> ItemRemoveFromCart(@PathVariable Long userId, @PathVariable Long dishId) {
		cartService.itemRemoveFromCart(userId, dishId);
		return ResponseEntity.ok("Item removed from cart successfully.");
	}

}
