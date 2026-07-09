package com.MAMA.Service;

import java.util.List;

import com.MAMA.Helper.OrderStatusDto;
import com.MAMA.Models.Orders;
import com.MAMA.Paylods.OrdersDto;
import com.MAMA.Paylods.OrdersFeedbackDto;

import jakarta.validation.Valid;

public interface OrdersService {
	OrdersDto createOrder(OrdersDto ordersDto, Long userId);

	List<OrdersDto> getAllByUserId(Long UserId);

	OrdersDto getOrderById(Long orderId);

	List<OrdersDto> getAll();

	OrderStatusDto editStatus(OrderStatusDto orderStatusDto, Long orderId);

	OrdersDto createOrderByVendor(OrdersDto ordersDto, Long vendorId);

	List<OrdersDto> getAllByVendorId(Long vendorId);

	List<OrdersDto> getAllOrdersFromAllVendors();

	Orders createOrder(@Valid OrdersDto request);

	List<OrdersDto> getAllOrdersFromAllUser();

	OrdersFeedbackDto submitFeedback(Long orderId, OrdersFeedbackDto feedback);
	

}
