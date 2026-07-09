//package com.MAMA.Controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.MAMA.Models.NewCart;
//import com.MAMA.Paylods.NewCartItemDto;
//import com.MAMA.Service.NewCartService;
//
////@CrossOrigin(origins = "*")
////@RestController
////@RequestMapping("/addcart")
//
//public class NewCartController {
//
//	@Autowired
//	NewCartService cartService;
//
//	@PostMapping("/add/{userId}")
//	public ResponseEntity<NewCart> addItemToCart(@PathVariable Long userId, @RequestBody NewCartItemDto itemDto) {
//		NewCart updatedCart = cartService.addItemToCart(userId, itemDto);
//		return ResponseEntity.ok(updatedCart);
//	}
//
//	@GetMapping("/{userId}")
//	public ResponseEntity<NewCart> getCartByUser(@PathVariable Long userId) {
//		NewCart cart = cartService.getCartByUser(userId);
//		return ResponseEntity.ok(cart);
//	}
//
//}
