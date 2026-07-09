package com.MAMA.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Helper.EnumCollections.PaymentMethod;
import com.MAMA.Helper.OrderStatusDto;
import com.MAMA.Models.Orders;
import com.MAMA.Paylods.OrdersDto;
import com.MAMA.Paylods.OrdersFeedbackDto;
import com.MAMA.Service.OrdersService;
import com.Util.ResourceNotFoundException;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/orders")
public class OrdersController {
	@Autowired
	OrdersService orderService;

	@PostMapping
	public ResponseEntity<Orders> createOrder(@Valid @RequestBody OrdersDto dto) {
	    Orders saved = orderService.createOrder(dto);
	    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@PostMapping("/create/{vendorId}")
	public ResponseEntity<?> createOrderByVendor(@RequestBody OrdersDto ordersDto, @PathVariable Long vendorId) {
	    try {
	        // ✅ Basic Validations
	        if (ordersDto == null) {
	            return ResponseEntity.badRequest().body("Order details cannot be null.");
	        }
	        if (ordersDto.getOrder() == null || ordersDto.getOrder().isEmpty()) {
	            return ResponseEntity.badRequest().body("Order must contain at least one dish.");
	        }
	        if (ordersDto.getPaymentMethod() == null) {
	            return ResponseEntity.badRequest().body("Payment method is required.");
	        }
	        if (ordersDto.getGrandTotal() <= 0) {
	            return ResponseEntity.badRequest().body("Grand total must be greater than zero.");
	        }
//	        if (ordersDto.getWalletTypes() == null && ordersDto.getPaymentMethod() == PaymentMethod.Maamaas_Wallet) {
//	            return ResponseEntity.badRequest().body("Wallet type must be specified when using Maamaas Wallet.");
//	        }

	        OrdersDto createdOrder = orderService.createOrderByVendor(ordersDto, vendorId);
	        return new ResponseEntity<>(createdOrder, HttpStatus.OK);

	    } catch (ResourceNotFoundException ex) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	    } catch (RuntimeException ex) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	    } catch (Exception ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong while creating the order.");
	    }
	}
	
	@PostMapping("/new/create/{userId}")
	public ResponseEntity<?> createOrder(@RequestBody OrdersDto ordersDto, @PathVariable Long userId) {
	    try {
	        // ✅ Basic Validations
	        if (ordersDto == null) {
	            return ResponseEntity.badRequest().body("Order details cannot be null.");
	        }
	        if (ordersDto.getOrder() == null || ordersDto.getOrder().isEmpty()) {
	            return ResponseEntity.badRequest().body("Order must contain at least one dish.");
	        }
	        if (ordersDto.getPaymentMethod() == null) {
	            return ResponseEntity.badRequest().body("Payment method is required.");
	        }
	        if (ordersDto.getGrandTotal() <= 0) {
	            return ResponseEntity.badRequest().body("Grand total must be greater than zero.");
	        }
	        if (ordersDto.getWalletTypes() == null && ordersDto.getPaymentMethod() == PaymentMethod.Maamaas_Wallet) {
	            return ResponseEntity.badRequest().body("Wallet type must be specified when using Maamaas Wallet.");
	        }

	        OrdersDto createdOrder = orderService.createOrder(ordersDto, userId);
	        return new ResponseEntity<>(createdOrder, HttpStatus.OK);

	    } catch (ResourceNotFoundException ex) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	    } catch (RuntimeException ex) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	    } catch (Exception ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong while creating the order.");
	    }
	}


	@GetMapping("/getallorder/{vendorId}")
	public ResponseEntity<?> getAllOrdersVendor(@PathVariable Long vendorId) {
		List<OrdersDto> list = orderService.getAllByVendorId(vendorId);

		if (list.isEmpty() || list == null) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(list, HttpStatus.OK);
		}

	}
	
	@GetMapping("/getall/{userId}")
	public ResponseEntity<?> getAllOrders(@PathVariable Long userId) {
		List<OrdersDto> list = orderService.getAllByUserId(userId);

		if (list.isEmpty() || list == null) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(list, HttpStatus.OK);
		}

	}

	@GetMapping("/get/{orderId}")
	public ResponseEntity<?> getById(@PathVariable Long orderId) {
		OrdersDto dto = this.orderService.getOrderById(orderId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAll() {
		List<OrdersDto> list = this.orderService.getAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	
	@PutMapping("/editstatus/{orderId}")
	public ResponseEntity<OrderStatusDto> updateOrderStatus(@RequestBody OrderStatusDto orderStatusDto,
			@PathVariable Long orderId) {
		OrderStatusDto updatedStatus = orderService.editStatus(orderStatusDto, orderId);
		return new ResponseEntity<>(updatedStatus, HttpStatus.OK);
	}
	@GetMapping("/getallorders/vendor")
	public ResponseEntity<?> getAllOrdersFromAllVendors() {
	    List<OrdersDto> list = orderService.getAllOrdersFromAllVendors();

	    if (list == null || list.isEmpty()) {
	        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
	    } else {
	        return new ResponseEntity<>(list, HttpStatus.OK);
	    }
	}
	
	@GetMapping("/getallorders/user")
	public ResponseEntity<?> getAllOrdersFromAllUser() {
	    List<OrdersDto> list = orderService.getAllOrdersFromAllUser();

	    if (list == null || list.isEmpty()) {
	        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
	    } else {
	        return new ResponseEntity<>(list, HttpStatus.OK);
	    }
	}
	
	@PostMapping("/feedback/{orderId}")
	public ResponseEntity<?> submitFeedback(@PathVariable Long orderId,@RequestBody OrdersFeedbackDto feedback){
		OrdersFeedbackDto dto = orderService.submitFeedback(orderId,feedback);
		return ResponseEntity.ok(dto);
	}

}
