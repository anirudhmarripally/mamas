//package com.MAMA.ServiceImpl;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.MAMA.Helper.EnumCollections.OrderStatus;
//import com.MAMA.Models.NewCart;
//import com.MAMA.Models.Order;
//import com.MAMA.Models.OrderItem;
//import com.MAMA.Repo.NewCartRepo;
//import com.MAMA.Repo.NewOrderRepo;
//import com.MAMA.Service.NewOrderService;
//
//import jakarta.transaction.Transactional;
//
//@Service
//public class NewOrderServiceImpl implements NewOrderService {
//
//	@Autowired
//	private NewOrderRepo newOrderRepo;
//
//	@Autowired
//	private NewCartRepo newCartRepo;
//
//	@Transactional
//	@Override
//	public Order createOrder(Long userId) {
//		NewCart cart = newCartRepo.findByUserId(userId)
//				.orElseThrow(() -> new RuntimeException("Active cart not found for user"));
//
//		if (cart.getCartItems().isEmpty()) {
//			throw new RuntimeException("Cart is empty. Cannot place order.");
//		}
//
//		Order order = new Order();
//		order.setUserId(userId);
//		order.setOrderDate(LocalDateTime.now());
//		order.setStatus(OrderStatus.PENDING);
//
//		List<OrderItem> orderItems = cart.getCartItems().stream().map(cartItem -> {
//			OrderItem orderItem = new OrderItem();
//			orderItem.setOrder(order);
//			orderItem.setDishDishName(cartItem.getDishName());
//			orderItem.setQuantity(cartItem.getQuantity());
//			orderItem.setPrice(cartItem.getPrice() * cartItem.getQuantity());
//			return orderItem;
//		}).collect(Collectors.toList());
//
//		order.setItems(orderItems);
//		order.setTotalPrice(orderItems.stream().mapToDouble(OrderItem::getPrice).sum());
////        order.setCgst(order.getTotalPrice()*0.09);
////        order.setSgst(order.getTotalPrice()*0.09);
//
//		Order savedOrder = newOrderRepo.save(order);
//
//		cart.setActive(false);
//		newCartRepo.save(cart);
//
//		return savedOrder;
//	}
//
//	@Override
//	public List<Order> getOrdersByUserId(Long userId) {
//		return newOrderRepo.findAll().stream().filter(order -> order.getUserId().equals(userId))
//				.collect(Collectors.toList());
//	}
//
//	@Override
//	public Order getOrderById(Long orderId) {
//		return newOrderRepo.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
//	}
//
//	@Transactional
//	@Override
//	public void cancelOrder(Long orderId) {
//		Order order = getOrderById(orderId);
//		if (order.getStatus() == OrderStatus.CANCELLED) {
//			throw new RuntimeException("Order is already cancelled.");
//		}
//		order.setStatus(OrderStatus.CANCELLED);
//		newOrderRepo.save(order);
//	}
//}