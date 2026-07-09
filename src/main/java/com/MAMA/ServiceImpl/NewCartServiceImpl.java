//package com.MAMA.ServiceImpl;
//
//import java.util.ArrayList;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.MAMA.Models.Dish;
//import com.MAMA.Models.NewCart;
//import com.MAMA.Models.NewCartItem;
//import com.MAMA.Models.User;
//import com.MAMA.Paylods.DishQuantityDto;
//import com.MAMA.Paylods.NewCartItemDto;
//import com.MAMA.Repo.DishRepo;
//import com.MAMA.Repo.NewCartRepo;
//import com.MAMA.Repo.UserRepo;
//import com.MAMA.Service.NewCartService;
//
//@Service
//public class NewCartServiceImpl implements NewCartService {
//
//	@Autowired
//	UserRepo userRepo;
//
//	@Autowired
//	DishRepo dishRepo;
//
//	@Autowired
//	NewCartRepo cartRepo;
//
//	@Override
//	public NewCart addItemToCart(Long userId, NewCartItemDto itemDto) {
//
//		User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
//
//		// Fetch the user's existing cart or create a new one
//		NewCart cart = cartRepo.findByUserId(userId).orElseGet(() -> {
//			NewCart newCart = new NewCart();
//			newCart.setUserId(userId);
//			newCart.setCartItems(new ArrayList<>());
//			newCart.setMembers(itemDto.getMembers());
//			newCart.setService(itemDto.getService());
//			newCart.setServiceDate(itemDto.getServiceDate());
//			newCart.setServiceTime(itemDto.getServiceTime());
//			return newCart;
//		});
//
//		// Ensure cartItems is initialized
//		if (cart.getCartItems() == null) {
//			cart.setCartItems(new ArrayList<>());
//		}
//
//		// Process each dish from the list
//		for (DishQuantityDto dishItem : itemDto.getDishItems()) {
//			Dish dish = dishRepo.findById(dishItem.getDishId())
//					.orElseThrow(() -> new RuntimeException("Dish not found with ID: " + dishItem.getDishId()));
//
//			// Check if the item already exists in the cart
//			Optional<NewCartItem> existingItem = cart.getCartItems().stream()
//					.filter(cartItem -> cartItem.getDishId().equals(dish.getDishId())).findFirst();
//
//			if (existingItem.isPresent()) {
//				// Update quantity if item already exists
//				existingItem.get().setQuantity(existingItem.get().getQuantity() + dishItem.getQuantity());
//			} else {
//				// Add a new item to the cart
//				NewCartItem cartItem = new NewCartItem();
//				cartItem.setCart(cart);
//				cartItem.setDishId(dish.getDishId());
//				cartItem.setDishName(dish.getDishName());
//				cartItem.setPrice(dish.getPrice());
//				cartItem.setQuantity(dishItem.getQuantity());
//				cart.getCartItems().add(cartItem);
//			}
//		}
//
//		// Save and return the updated cart
//		return cartRepo.save(cart);
//	}
//
//	@Override
//	public NewCart getCartByUser(Long userId) {
//		return cartRepo.findByUserId(userId).orElseThrow(() -> new RuntimeException("No cart found for user"));
//	}
//
//}
