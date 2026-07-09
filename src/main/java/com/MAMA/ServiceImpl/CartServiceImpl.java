package com.MAMA.ServiceImpl;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Cart;
import com.MAMA.Models.CartItems;
import com.MAMA.Models.Dish;
import com.MAMA.Models.User;
import com.MAMA.Paylods.CartItemsDto;
import com.MAMA.Repo.CartItemsRepo;
import com.MAMA.Repo.CartRepo;
import com.MAMA.Repo.DishRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.CartService;
import com.Util.ResourceNotFoundException;

@Service
public class CartServiceImpl implements CartService {

	@Autowired
	CartRepo cartRepo;

	@Autowired
	UserRepo userRepo;

	@Autowired
	DishRepo dishRepo;

	@Autowired
	CartItemsRepo cartItemsRepo;

	@Autowired
	VendorRepo vendorRepo;

	@Override
	public CartItems getDishByIdInCart(Long cartId, Long dishId) {
		return cartRepo.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found with id: " + cartId))
				.getCartItems().stream().filter(item -> item.getDishId().equals(dishId)).findFirst()
				.orElseThrow(() -> new RuntimeException("Dish not found in cart with dishId: " + dishId));
	}

	@Override
//	public Cart addItemToCart(Long userId, CartItemsDto itemData) {
//
//		// Check if user exists
//		userRepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("User with ID " + userId + " not found"));
//
//		// Fetch the dish details
//		Dish dish = dishRepo.findById(itemData.getDishId()).orElseThrow(
//				() -> new ResourceNotFoundException("Dish with ID " + itemData.getDishId() + " not found"));
//
//		// Fetch existing cart or create a new one
//		Cart cart = cartRepo.findByUserId(userId).orElseGet(() -> {
//			Cart newCart = new Cart();
//			newCart.setUserId(userId);
//			return cartRepo.save(newCart);
//		});
//
//		// Check if the item already exists in the cart
//		Optional<CartItems> existingItem = cart.getCartItems().stream()
//				.filter(cartItem -> cartItem.getDishId().equals(dish.getDishId())).findFirst();
//
//		if (existingItem.isPresent()) {
//			// If item exists, update the quantity and total price
//			CartItems cartItem = existingItem.get();
//			int updatedQuantity = cartItem.getQuantity() + itemData.getQuantity();
//			double updatedTotalPrice = updatedQuantity * itemData.getPrice();
//
//			cartItem.setQuantity(updatedQuantity);
//			cartItem.setTotalPrice(updatedTotalPrice);
//
//			System.out.println("Updating Item - Dish: " + dish.getDishName() + ", Quantity: " + updatedQuantity
//					+ ", Total Price: " + updatedTotalPrice);
//
//			// Save the updated cart item explicitly
//			cartItemsRepo.save(cartItem);
//		} else {
//			// Create a new CartItem and add it to the cart
//			CartItems newItem = new CartItems();
//			newItem.setCart(cart);
//			newItem.setDishId(dish.getDishId());
//			newItem.setDishName(dish.getDishName()); // Fetch from Dish table
//			newItem.setDishImage(dish.getDishImage()); // Fetch from Dish table
//			newItem.setQuantity(itemData.getQuantity());
//			newItem.setPrice(itemData.getPrice()); // Set price externally
//			newItem.setTotalPrice(itemData.getQuantity() * itemData.getPrice()); // Calculate total price
//
//			System.out.println("Creating New Item - Dish: " + dish.getDishName() + ", Quantity: "
//					+ newItem.getQuantity() + ", Total Price: " + newItem.getTotalPrice());
//
//			cart.getCartItems().add(newItem);
//
//			// Save the new cart item explicitly
//			cartItemsRepo.save(newItem);
//		}
//
//		// Save the cart to persist changes
//		return cartRepo.save(cart);
//	}

	public Cart addItemToCart(Long userId, CartItemsDto itemData) {

	    // Check if user exists
	    userRepo.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("User with ID " + userId + " not found"));

	    // Fetch the dish details
	    Dish dish = dishRepo.findById(itemData.getDishId()).orElseThrow(
	            () -> new ResourceNotFoundException("Dish with ID " + itemData.getDishId() + " not found"));

	    // Fetch existing cart or create a new one
	    Cart cart = cartRepo.findByUserId(userId).orElseGet(() -> {
	        Cart newCart = new Cart();
	        newCart.setUserId(userId);
	        return cartRepo.save(newCart);
	    });

	    // ✅ Vendor restriction: Ensure all dishes in cart are from the same vendor
	    if (!cart.getCartItems().isEmpty()) {
	        Long existingVendorId = dishRepo.findById(cart.getCartItems().get(0).getDishId())
	                .map(Dish::getVendorId)
	                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found for existing dish"));

	        if (!existingVendorId.equals(dish.getVendorId())) {
	            throw new RuntimeException("You can only add items from the same vendor to the cart.");
	        }
	    }

	    // Check if the item already exists in the cart
	    Optional<CartItems> existingItem = cart.getCartItems().stream()
	            .filter(cartItem -> cartItem.getDishId().equals(dish.getDishId())).findFirst();

	    if (existingItem.isPresent()) {
	        // If item exists, update the quantity and total price
	        CartItems cartItem = existingItem.get();
	        int updatedQuantity = cartItem.getQuantity() + itemData.getQuantity();
	        double updatedTotalPrice = updatedQuantity * itemData.getPrice();

	        cartItem.setQuantity(updatedQuantity);
	        cartItem.setTotalPrice(updatedTotalPrice);

	        System.out.println("Updating Item - Dish: " + dish.getDishName() + ", Quantity: " + updatedQuantity
	                + ", Total Price: " + updatedTotalPrice);

	        cartItemsRepo.save(cartItem);
	    } else {
	        // Create a new CartItem and add it to the cart
	        CartItems newItem = new CartItems();
	        newItem.setCart(cart);
	        newItem.setDishId(dish.getDishId());
	        newItem.setDishName(dish.getDishName());
	        newItem.setDishImage(dish.getDishImage());
	        newItem.setQuantity(itemData.getQuantity());
	        newItem.setPrice(itemData.getPrice());
	        newItem.setTotalPrice(itemData.getQuantity() * itemData.getPrice());

	        System.out.println("Creating New Item - Dish: " + dish.getDishName() + ", Quantity: "
	                + newItem.getQuantity() + ", Total Price: " + newItem.getTotalPrice());

	        cart.getCartItems().add(newItem);

	        cartItemsRepo.save(newItem);
	    }

	    // Save the cart to persist changes
	    return cartRepo.save(cart);
	}

	@Override
	public Cart getCartByUserId(Long userId) {
		return cartRepo.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Cart not found for user ID: " + userId));
	}

	@Override
	public void removeItemFromCart(Long userId, Long itemId) {
		// Fetch the cart for the user
		Cart cart = cartRepo.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Cart not found for user ID: " + userId));

		// Find the item in the cart
		Optional<CartItems> existingItem = cart.getCartItems().stream().filter(item -> item.getItemId().equals(itemId))
				.findFirst();

		if (existingItem.isPresent()) {
			CartItems cartItem = existingItem.get();

			// If quantity > 1, decrease it and update the total price
			if (cartItem.getQuantity() > 1) {
				cartItem.setQuantity(cartItem.getQuantity() - 1);
				cartItem.setTotalPrice(cartItem.getQuantity() * cartItem.getPrice());

				cartItemsRepo.save(cartItem); // Save the updated item
			} else {
				// If only 1 item remains, remove it from the cart
				cart.getCartItems().remove(cartItem);
				cartItemsRepo.delete(cartItem); // Delete the item from DB
			}

			cartRepo.save(cart); // Save the updated cart
		} else {
			throw new RuntimeException("Item not found in cart for item ID: " + itemId);
		}
	}

	@Override
	public void clearCart(Long userId) {
		Cart cart = cartRepo.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Cart not found for user ID: " + userId));

		cart.getCartItems().clear();
		cartRepo.save(cart);
	}

	@Override
	public int countItemsInCart(Long userId) {
		// Find the cart for the user
		Cart cart = cartRepo.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Cart not found for user ID: " + userId));

		// Count the items in the cart
		return cartItemsRepo.countByCart(cart);
	}

	@Override
	public void itemRemoveFromCart(Long userId, Long dishId) {
		// Fetch the cart for the user
		Cart cart = cartRepo.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Cart not found for user ID: " + userId));

		// Find the item in the cart by dishId
		Optional<CartItems> existingItem = cart.getCartItems().stream().filter(item -> item.getDishId().equals(dishId))
				.findFirst();

		if (existingItem.isPresent()) {
			CartItems cartItem = existingItem.get();

			if (cartItem.getQuantity() > 1) {
				// Reduce quantity and update total price
				cartItem.setQuantity(cartItem.getQuantity() - 1);
				cartItem.setTotalPrice(cartItem.getQuantity() * cartItem.getPrice());
				cartItemsRepo.save(cartItem);
			} else {
				// Remove the item entirely
				cart.getCartItems().remove(cartItem);
				cartItemsRepo.delete(cartItem);
			}

			cartRepo.save(cart); // Save cart after modification
		} else {
			throw new RuntimeException("Item not found in cart for dish ID: " + dishId);
		}
	}

	@Override
	public Cart addItemToCartByVendor(Long vendorId, CartItemsDto itemData) {
		vendorRepo.findById(vendorId)
				.orElseThrow(() -> new ResourceNotFoundException("User with ID " + vendorId + " not found"));

// Fetch the dish details
		Dish dish = dishRepo.findById(itemData.getDishId()).orElseThrow(
				() -> new ResourceNotFoundException("Dish with ID " + itemData.getDishId() + " not found"));

// Fetch existing cart or create a new one
		Cart cart = cartRepo.findByVendorId(vendorId).orElseGet(() -> {
			Cart newCart = new Cart();
			newCart.setVendorId(vendorId);
			return cartRepo.save(newCart);
		});

// Check if the item already exists in the cart
		Optional<CartItems> existingItem = cart.getCartItems().stream()
				.filter(cartItem -> cartItem.getDishId().equals(dish.getDishId())).findFirst();

		if (existingItem.isPresent()) {
			// If item exists, update the quantity and total price
			CartItems cartItem = existingItem.get();
			int updatedQuantity = cartItem.getQuantity() + itemData.getQuantity();
			double updatedTotalPrice = updatedQuantity * itemData.getPrice();

			cartItem.setQuantity(updatedQuantity);
			cartItem.setTotalPrice(updatedTotalPrice);

			System.out.println("Updating Item - Dish: " + dish.getDishName() + ", Quantity: " + updatedQuantity
					+ ", Total Price: " + updatedTotalPrice);

			// Save the updated cart item explicitly
			cartItemsRepo.save(cartItem);
		} else {
			// Create a new CartItem and add it to the cart
			CartItems newItem = new CartItems();
			newItem.setCart(cart);
			newItem.setDishId(dish.getDishId());
			newItem.setDishName(dish.getDishName()); // Fetch from Dish table
			newItem.setDishImage(dish.getDishImage()); // Fetch from Dish table
			newItem.setQuantity(itemData.getQuantity());
			newItem.setPrice(itemData.getPrice()); // Set price externally
			newItem.setTotalPrice(itemData.getQuantity() * itemData.getPrice()); // Calculate total price

			System.out.println("Creating New Item - Dish: " + dish.getDishName() + ", Quantity: "
					+ newItem.getQuantity() + ", Total Price: " + newItem.getTotalPrice());

			cart.getCartItems().add(newItem);

			// Save the new cart item explicitly
			cartItemsRepo.save(newItem);
		}

// Save the cart to persist changes
		return cartRepo.save(cart);
	}

	@Override
	public Cart getCartByVendorId(Long vendorId) {
		return cartRepo.findByVendorId(vendorId)
				.orElseThrow(() -> new RuntimeException("Cart not found for vendor ID: " + vendorId));
	}

	@Override
	public void removeItemFromVendorCart(Long vendorId, Long itemId) {
		Cart cart = cartRepo.findByVendorId(vendorId)
				.orElseThrow(() -> new RuntimeException("Cart not found for vendor ID: " + vendorId));

		// Find the item in the cart
		Optional<CartItems> existingItem = cart.getCartItems().stream().filter(item -> item.getItemId().equals(itemId))
				.findFirst();

		if (existingItem.isPresent()) {
			CartItems cartItem = existingItem.get();

			// If quantity > 1, decrease it and update the total price
			if (cartItem.getQuantity() > 1) {
				cartItem.setQuantity(cartItem.getQuantity() - 1);
				cartItem.setTotalPrice(cartItem.getQuantity() * cartItem.getPrice());

				cartItemsRepo.save(cartItem); // Save the updated item
			} else {
				// If only 1 item remains, remove it from the cart
				cart.getCartItems().remove(cartItem);
				cartItemsRepo.delete(cartItem); // Delete the item from DB
			}

			cartRepo.save(cart); // Save the updated cart
		} else {
			throw new RuntimeException("Item not found in cart for item ID: " + itemId);
		}
	}

	@Override
	public void clearVendorCart(Long vendorId) {
		Cart cart = cartRepo.findByVendorId(vendorId)
				.orElseThrow(() -> new RuntimeException("Cart not found for vendor ID: " + vendorId));

		cart.getCartItems().clear();
		cartRepo.save(cart);
		
	}

	@Override
	public int countVendorItemsInCart(Long vendorId) {
		Cart cart = cartRepo.findByVendorId(vendorId)
				.orElseThrow(() -> new RuntimeException("Cart not found for vendor ID: " + vendorId));

		// Count the items in the cart
		return cartItemsRepo.countByCart(cart);
	}

	@Override
	public void itemRemoveFromvendorCart(Long vendorId, Long dishId) {
		Cart cart = cartRepo.findByVendorId(vendorId)
				.orElseThrow(() -> new RuntimeException("Cart not found for user ID: " + vendorId));

		// Find the item in the cart by dishId
		Optional<CartItems> existingItem = cart.getCartItems().stream().filter(item -> item.getDishId().equals(dishId))
				.findFirst();

		if (existingItem.isPresent()) {
			CartItems cartItem = existingItem.get();

			if (cartItem.getQuantity() > 1) {
				// Reduce quantity and update total price
				cartItem.setQuantity(cartItem.getQuantity() - 1);
				cartItem.setTotalPrice(cartItem.getQuantity() * cartItem.getPrice());
				cartItemsRepo.save(cartItem);
			} else {
				// Remove the item entirely
				cart.getCartItems().remove(cartItem);
				cartItemsRepo.delete(cartItem);
			}

			cartRepo.save(cart); // Save cart after modification
		} else {
			throw new RuntimeException("Item not found in cart for dish ID: " + dishId);
		}
		
	}

}
