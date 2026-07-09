//package com.MAMA.Controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.MAMA.Models.Order;
//import com.MAMA.Service.NewOrderService;
//
////@RestController
////@RequestMapping("/orders")
//public class NewOrderController {
//
//	@Autowired
//	private NewOrderService newOrderService;
//
//	@PostMapping("/create/{userId}")
//	public Order createOrder(@PathVariable Long userId) {
//		return newOrderService.createOrder(userId);
//	}
//
//	@GetMapping("/user/{userId}")
//	public List<Order> getOrdersByUser(@PathVariable Long userId) {
//		return newOrderService.getOrdersByUserId(userId);
//	}
//
//	@GetMapping("/{orderId}")
//	public Order getOrderById(@PathVariable Long orderId) {
//		return newOrderService.getOrderById(orderId);
//	}
//
//	@PutMapping("/cancel/{orderId}")
//	public String cancelOrder(@PathVariable Long orderId) {
//		newOrderService.cancelOrder(orderId);
//		return "Order cancelled successfully";
//	}
//}
