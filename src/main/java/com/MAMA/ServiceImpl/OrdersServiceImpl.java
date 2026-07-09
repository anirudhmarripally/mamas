package com.MAMA.ServiceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.ChargeType;
import com.MAMA.Helper.EnumCollections.ChargesApply;
import com.MAMA.Helper.EnumCollections.PaymentMethod;
import com.MAMA.Helper.EnumCollections.Services;
import com.MAMA.Helper.EnumCollections.StockStatus;
import com.MAMA.Helper.EnumCollections.WalletTypes;
import com.MAMA.Helper.OrderStatusDto;
import com.MAMA.Models.BillingSetup;
import com.MAMA.Models.Dish;
import com.MAMA.Models.OrderListEntity;
import com.MAMA.Models.Orders;
import com.MAMA.Models.User;
import com.MAMA.Models.Vendor;
import com.MAMA.Models.Wallet;
import com.MAMA.Models.WalletTransaction;
import com.MAMA.Paylods.OrderListDto;
import com.MAMA.Paylods.OrdersDto;
import com.MAMA.Paylods.OrdersFeedbackDto;
import com.MAMA.Repo.BillingSetupRepo;
import com.MAMA.Repo.DishRepo;
import com.MAMA.Repo.OrdersRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Repo.WalletRepo;
import com.MAMA.Repo.WalletTransactionRepo;
import com.MAMA.Service.OrdersService;
import com.Util.ResourceNotFoundException;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class OrdersServiceImpl implements OrdersService {
	@Autowired
	OrdersRepo ordersRepo;

	@Autowired
	UserRepo userRepo;

	@Autowired
	ModelMapper modelMapper;

	@Autowired
	WalletRepo walletRepo;

	@Autowired
	WalletTransactionRepo walletTransactionRepo;

	@Autowired
	DishRepo dishRepo;

	@Autowired
	VendorRepo vendorRepo;
	@Autowired
	BillingSetupRepo billingRepo;

	////////////////////////// Method for calculate wallet cash while ordering
	////////////////////////// /////////////////////////

//	@Override
//	public OrdersDto createOrder(OrdersDto ordersDto, Long userId) {
//		// Check if the user exists
//		if (!userRepo.existsById(userId)) {
//			throw new ResourceNotFoundException("User not found with ID: " + userId);
//		}
//
//		// Fetch user's wallet (must exist)
//		Wallet wallet = walletRepo.findByUserId(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("Wallet not found for user ID: " + userId));
//
//		Double walletBalance = wallet.getBalance(); // Get wallet balance
//
//		// Convert DTO to Entity
//		Orders order = modelMapper.map(ordersDto, Orders.class);
//		order.setUserId(userId);
//		order.setOrderDateAndTime(LocalDateTime.now());
//
//		// Calculate payable amount
//		Double grandTotal = order.getGrandTotal();
//		Double payableAmount = grandTotal;
//
//		if (walletBalance > 0) {
//			if (walletBalance >= grandTotal) {
//				// Wallet covers full amount
//				payableAmount = 0.0;
//				wallet.setBalance(walletBalance - grandTotal);
//			} else {
//				// Partial payment using wallet
//				payableAmount = grandTotal - walletBalance;
//				wallet.setBalance(0.0); // Empty the wallet
//			}
//			walletRepo.save(wallet); // Update wallet balance
//		}
//
//		// Set payable amount in order
//		order.setGrandTotal(payableAmount);
//
//		// Save order
//		Orders savedOrder = ordersRepo.save(order);
//
//		// Convert back to DTO
//		OrdersDto responseDto = modelMapper.map(savedOrder, OrdersDto.class);
//		responseDto.setGrandTotal(payableAmount); // Ensure updated payable amount in response
//
//		return responseDto;
//	}

	/////////////// Method Without Conversion of Dto to entity and Vice Versa
	/////////////// //////////////////

//	@Override
//	public OrdersDto createOrder(OrdersDto ordersDto, Long userId) {
//		// Check if the user exists
//		if (!userRepo.existsById(userId)) {
//			throw new ResourceNotFoundException("User not found with ID: " + userId);
//		}
//
//		// Convert DTO to Entity
//		Orders order = modelMapper.map(ordersDto, Orders.class);
//		order.setUserId(userId);
//		order.setOrderDateAndTime(LocalDateTime.now());
//
//		// Save the order
//		Orders savedOrder = ordersRepo.save(order);
//
//		// Convert back to DTO and return
//		return modelMapper.map(savedOrder, OrdersDto.class);
//	}

	///////////////////////////// To Save the all details Without wallet
	///////////////////////////// Transaction/////////////////////
	///////////////////////////// ////////////////////

//	@Override
//	public OrdersDto createOrder(OrdersDto ordersDto, Long userId) {
//		// Fetch User
//		User user = this.userRepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("User Not Found With The Id: " + userId));
//
//		// Create a New Order entity
//		Orders entity = new Orders();
//		entity.setCgst(ordersDto.getCgst());
//		entity.setCouponCode(ordersDto.getCouponCode());
//		entity.setDate(ordersDto.getDate());
//		entity.setGrandTotal(ordersDto.getGrandTotal());
//		entity.setLocation(ordersDto.getLocation());
//		entity.setOrderDateAndTime(LocalDateTime.now()); // Set order time to current time
//		entity.setPincode(ordersDto.getPincode());
//		entity.setService(ordersDto.getService());
//		entity.setSgst(ordersDto.getSgst());
//		entity.setSubTotal(ordersDto.getSubTotal());
//		entity.setTime(ordersDto.getTime());
//		entity.setUserId(userId);
//
//		// Convert DTO List to Entity List
//		List<OrderListEntity> orderList = new ArrayList<>();
//		for (OrderListDto dto : ordersDto.getOrder()) {
//			OrderListEntity item = new OrderListEntity();
//			item.setDishName(dto.getDishName());
//			item.setDishImage(dto.getDishImage()); // Ensure it's properly set
//			item.setPrice(dto.getPrice());
//			item.setQuantity(dto.getQuantity());
//			item.setTotalPrice(dto.getTotalPrice());
//			item.setOrders(entity); // Associate with Orders entity
//
//			orderList.add(item);
//		}
//		entity.setOrder(orderList); // Set list in entity
//
//		// Save the order entity (cascades to order items)
//		Orders savedEntity = ordersRepo.save(entity);
//
//		// Convert back to DTO
//		OrdersDto savedDto = new OrdersDto();
//		savedDto.setOrderId(savedEntity.getOrderId());
//		savedDto.setCgst(savedEntity.getCgst());
//		savedDto.setCouponCode(savedEntity.getCouponCode());
//		savedDto.setDate(savedEntity.getDate());
//		savedDto.setGrandTotal(savedEntity.getGrandTotal());
//		savedDto.setLocation(savedEntity.getLocation());
//		savedDto.setOrderDateAndTime(savedEntity.getOrderDateAndTime());
//		savedDto.setPincode(savedEntity.getPincode());
//		savedDto.setService(savedEntity.getService());
//		savedDto.setSgst(savedEntity.getSgst());
//		savedDto.setSubTotal(savedEntity.getSubTotal());
//		savedDto.setTime(savedEntity.getTime());
//		savedDto.setUserId(savedEntity.getUserId());
//
//		// Convert saved entity list to DTO list
//		List<OrderListDto> savedOrderList = new ArrayList<>();
//		for (OrderListEntity savedItem : savedEntity.getOrder()) {
//			OrderListDto savedDtoItem = new OrderListDto();
//			savedDtoItem.setDishName(savedItem.getDishName());
//			savedDtoItem.setDishImage(savedItem.getDishImage());
//			savedDtoItem.setPrice(savedItem.getPrice());
//			savedDtoItem.setQuantity(savedItem.getQuantity());
//			savedDtoItem.setTotalPrice(savedItem.getTotalPrice());
//			savedOrderList.add(savedDtoItem);
//		}
//		savedDto.setOrder(savedOrderList);
//
//		return savedDto;
//	}

	@Override
	public List<OrdersDto> getAllByUserId(Long userId) {
		List<Orders> orders = ordersRepo.findAllByUserId(userId);

		if (orders.isEmpty()) {
			throw new ResourceNotFoundException("No orders found for userId: " + userId);
		}

		List<OrdersDto> orderDtos = new ArrayList<>();

		for (Orders order : orders) {
			OrdersDto dto = new OrdersDto();

			dto.setOrderId(order.getOrderId());
			dto.setUserId(order.getUserId());
			dto.setLocation(order.getLocation());
			dto.setService(order.getService());
			dto.setPincode(order.getPincode());
			dto.setDate(order.getDate());
			dto.setTime(order.getTime());
			dto.setOrderDateAndTime(order.getOrderDateAndTime());
			dto.setGrandTotal(order.getGrandTotal());
			dto.setCouponCode(order.getCouponCode());
			dto.setDiscountAmount(order.getDiscountAmount());
			dto.setSgst(order.getSgst());
			dto.setCgst(order.getCgst());
			dto.setSubTotal(order.getSubTotal());
			dto.setServiceCharge(order.getServiceCharge());
			dto.setTotalAmount(order.getTotalAmount());
			dto.setPaymentMethod(order.getPaymentMethod());
			dto.setPackingCharges(order.getPackingCharges());
			dto.setDeliveryCharges(order.getDeliveryCharges());
			dto.setPlatformCharges(order.getPlatformCharges());
			dto.setTransactionId(order.getTransactionId());
			dto.setPaymentStatus(order.getPaymentStatus());
			dto.setPeople(order.getPeople());
			dto.setAppType(order.getAppType());
//			dto.setService(order.getService());
			dto.setOrderService(order.getOrderService());
			dto.setStatus(order.getStatus());
//			dto.setUserName(order.getUserName());
			dto.setFeedback(order.getFeedback());
			dto.setRatedAt(order.getRatedAt());
			dto.setRatings(order.getRatings());

			// ✅ Correct usage of order.getUserId()
			User user = userRepo.findById(order.getUserId())
					.orElseThrow(() -> new ResourceNotFoundException("User Not Found with ID: " + order.getUserId()));
			dto.setUserName(user.getUserName()); // Or getUserName(), depending on your entity

			// ✅ Convert Order Items
			List<OrderListDto> itemDtos = new ArrayList<>();
			for (OrderListEntity item : order.getOrder()) {
				OrderListDto itemDto = new OrderListDto();
				itemDto.setDishName(item.getDishName());
				itemDto.setPrice(item.getPrice());
				itemDto.setQuantity(item.getQuantity());
				itemDto.setTotalPrice(item.getTotalPrice());
				itemDto.setDishImage(item.getDishImage());
				itemDtos.add(itemDto);
			}

			dto.setOrder(itemDtos);
			orderDtos.add(dto);
		}

		return orderDtos;
	}

	@Override
	public OrdersDto getOrderById(Long orderId) {
		Orders orders = ordersRepo.findById(orderId)
				.orElseThrow(() -> new ResourceNotFoundException(" No Order Found With The Id:" + orderId));
		OrdersDto ordersDto = new OrdersDto();
		ordersDto.setCgst(orders.getCgst());
		ordersDto.setCouponCode(orders.getCouponCode());
		ordersDto.setDate(orders.getDate());
		ordersDto.setDiscountAmount(orders.getDiscountAmount());
		ordersDto.setGrandTotal(orders.getGrandTotal());
		ordersDto.setLocation(orders.getLocation());
		ordersDto.setOrderDateAndTime(orders.getOrderDateAndTime());
		ordersDto.setOrderId(orders.getOrderId());
		ordersDto.setTotalAmount(orders.getTotalAmount());
		ordersDto.setServiceCharge(orders.getServiceCharge());
		ordersDto.setPincode(orders.getPincode());
		ordersDto.setService(orders.getService());
		ordersDto.setSgst(orders.getSgst());
		ordersDto.setSubTotal(orders.getSubTotal());
		ordersDto.setTime(orders.getTime());
		ordersDto.setVendorId(orders.getVendorId());
		ordersDto.setUserId(orders.getUserId());
		ordersDto.setPaymentMethod(orders.getPaymentMethod());
		ordersDto.setRemainingPaymentMethod(orders.getRemainingPaymentMethod());
		ordersDto.setPackingCharges(orders.getPackingCharges());
		ordersDto.setDeliveryCharges(orders.getDeliveryCharges());
		ordersDto.setPlatformCharges(orders.getPlatformCharges());
		ordersDto.setPeople(orders.getPeople());
		ordersDto.setAppType(orders.getAppType());
		ordersDto.setTransactionId(orders.getTransactionId());
		ordersDto.setPaymentStatus(orders.getPaymentStatus());
		ordersDto.setOrderService(orders.getOrderService());
		ordersDto.setStatus(orders.getStatus());
		ordersDto.setCashStatus(orders.getCashStatus());
		ordersDto.setRatings(orders.getRatings());
		ordersDto.setRatedAt(orders.getRatedAt());
		ordersDto.setFeedback(orders.getFeedback());
		
		if (ordersDto.getUserId() != null) {
			User user = userRepo.findById(orders.getUserId())
					.orElseThrow(() -> new ResourceNotFoundException("User Not Found with ID: " + orders.getUserId()));
			ordersDto.setUserName(user.getUserName()); // 🧑‍💼 Assuming 'getFullName()' is available
		} else {
			Vendor vendor = vendorRepo.findById(orders.getVendorId()).orElseThrow(
					() -> new ResourceNotFoundException("Vendor Not Found with ID: " + orders.getVendorId()));
			ordersDto.setUserName(vendor.getUserName());
		}
		// Convert item list

		List<OrderListDto> orderItems = orders.getOrder().stream().map(item -> {
			OrderListDto dto = new OrderListDto();
			dto.setDishName(item.getDishName());
			dto.setDishImage(item.getDishImage());
			dto.setPrice(item.getPrice());
			dto.setQuantity(item.getQuantity());
			dto.setTotalPrice(item.getTotalPrice());
			return dto;
		}).collect(Collectors.toList());

		ordersDto.setOrder(orderItems);
		return ordersDto;
	}

//	@Override
//	@Transactional
//	public OrdersDto createOrder(OrdersDto ordersDto, Long userId) {
//		User user = userRepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("User Not Found With The Id: " + userId));
//
//		Orders order = new Orders();
//		order.setCgst(ordersDto.getCgst());
//		order.setCouponCode(ordersDto.getCouponCode());
//		order.setDate(ordersDto.getDate());
//		order.setGrandTotal(ordersDto.getGrandTotal());
//		order.setLocation(ordersDto.getLocation());
//		order.setOrderDateAndTime(LocalDateTime.now());
//		order.setPincode(ordersDto.getPincode());
//		order.setService(ordersDto.getService());
//		order.setSgst(ordersDto.getSgst());
//		order.setSubTotal(ordersDto.getSubTotal());
//		order.setTime(ordersDto.getTime());
//		order.setUserId(userId);
//
//		double grandTotal = ordersDto.getGrandTotal();
//		double walletDeducted = 0.0;
//		String selectedPayment = ordersDto.getPaymentMethod(); // Ensure this field exists in OrdersDto
//
//		// 🔁 Wallet Logic
//		if ("Wallet".equalsIgnoreCase(selectedPayment)) {
//			Wallet wallet = walletRepo.findByUserId(userId)
//					.orElseThrow(() -> new ResourceNotFoundException("Wallet not found for user"));
//
//			double walletBalance = wallet.getBalance();
//
//			if (walletBalance >= grandTotal) {
//				walletDeducted = grandTotal;
//				wallet.setBalance(walletBalance - grandTotal);
//			} else {
//				walletDeducted = walletBalance;
//				wallet.setBalance(0.0);
//			}
//
//			walletRepo.save(wallet); // Save updated wallet
//
//			// Save wallet transaction
//			WalletTransaction transaction = new WalletTransaction();
//			transaction.setUserId(userId);
//			transaction.setAmount(walletDeducted);
//			transaction.setTransactionDate(LocalDateTime.now());
////	        transaction.setDescription("Used for Order");
//			walletTransactionRepo.save(transaction);
//		} else {
//			// ✅ Case: Not using wallet (Online / Cash)
//			walletDeducted = 0.0;
//			order.setWalletUsed(0.0);
//			order.setRemainingPaymentMethod(selectedPayment); // Set full payment method
//		}
//
//		double remainingAmount = grandTotal - walletDeducted;
//
//		order.setWalletUsed(walletDeducted);
//		order.setRemainingPaymentMethod(remainingAmount > 0 ? ordersDto.getRemainingPaymentMethod() : "Wallet");
//
//		// 🔁 Save Order Items
//		List<OrderListEntity> orderItems = new ArrayList<>();
//		for (OrderListDto dto : ordersDto.getOrder()) {
//			OrderListEntity item = new OrderListEntity();
//			item.setDishName(dto.getDishName());
//			item.setDishImage(dto.getDishImage());
//			item.setPrice(dto.getPrice());
//			item.setQuantity(dto.getQuantity());
//			item.setTotalPrice(dto.getTotalPrice());
//			item.setOrders(order);
//			orderItems.add(item);
//		}
//		order.setOrder(orderItems);
//
//		// 💾 Save order
//		Orders saved = ordersRepo.save(order);
//
//		// 🔁 Convert back to DTO
//		OrdersDto savedDto = new OrdersDto();
//		BeanUtils.copyProperties(saved, savedDto);
//
//		List<OrderListDto> savedOrderList = new ArrayList<>();
//		for (OrderListEntity savedItem : saved.getOrder()) {
//			OrderListDto dto = new OrderListDto();
//			dto.setDishName(savedItem.getDishName());
//			dto.setDishImage(savedItem.getDishImage());
//			dto.setPrice(savedItem.getPrice());
//			dto.setQuantity(savedItem.getQuantity());
//			dto.setTotalPrice(savedItem.getTotalPrice());
//			savedOrderList.add(dto);
//		}
//		savedDto.setOrder(savedOrderList);
//
//		return savedDto;
//	}

	@Override
	@Transactional
	public OrdersDto createOrder(OrdersDto ordersDto, Long userId) {
	    // Validate user
	    User user = userRepo.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("User Not Found With The Id: " + userId));

	    List<OrderListDto> items = ordersDto.getOrder();
	    if (items == null || items.isEmpty()) {
	        throw new IllegalArgumentException("Order must contain at least one item.");
	    }

	    // Validate all dishes belong to same vendor
	    Set<Long> vendorIds = items.stream()
	            .map(item -> {
	                Dish dish = dishRepo.findByDishNameAndVendor_VendorId(item.getDishName(), ordersDto.getVendorId())
	                        .orElseThrow(() -> new EntityNotFoundException("Dish not found: " + item.getDishName()));
	                return dish.getVendor().getVendorId();
	            }).collect(Collectors.toSet());

	    if (vendorIds.size() != 1) {
	        throw new IllegalArgumentException("All dishes must belong to the same vendor.");
	    }

	    Long vendorId = vendorIds.iterator().next();
	    BillingSetup billingSetup = billingRepo.findByVendor_VendorId(vendorId)
	            .orElseThrow(() -> new EntityNotFoundException("Billing setup not found for vendor " + vendorId));

	    Orders order = new Orders();
	    BeanUtils.copyProperties(ordersDto, order);
	    order.setUserId(userId);
	    order.setVendorId(vendorId);
	    order.setUserName(user.getUserName());
	    order.setOrderDateAndTime(LocalDateTime.now());

	    double subTotal = 0.0;
	    List<OrderListEntity> orderItems = new ArrayList<>();

	    for (OrderListDto dto : items) {
	        Dish dish = dishRepo.findByDishNameAndVendor_VendorId(dto.getDishName(), vendorId)
	                .orElseThrow(() -> new EntityNotFoundException("Dish not found: " + dto.getDishName()));

	        double price = dish.getPrice();
	        int quantity = dto.getQuantity();
	        double total = price * quantity;

	        dto.setPrice(price);
	        dto.setTotalPrice(total);
	        subTotal += total;

	        // Update stock quantities
	        Long stockQty = dish.getStockQuantity();
	        Long consumedQty = dish.getConsumedQuantity() != null ? dish.getConsumedQuantity() : 0L;
	        Long newConsumed = consumedQty + quantity;
	        dish.setConsumedQuantity(newConsumed);
	        dish.setBalanceQuantity(stockQty - newConsumed);
	        if (stockQty - newConsumed == 0) dish.setStock(StockStatus.Out_of_Stock);
	        dishRepo.save(dish);

	        OrderListEntity item = new OrderListEntity();
	        BeanUtils.copyProperties(dto, item);
	        item.setOrders(order);
	        orderItems.add(item);
	    }

	    order.setOrder(orderItems);
	    order.setSubTotal(subTotal);

	    // ---- Charge Calculations ----

//	    double discountAmt = applyCharge(subTotal, billingSetup.getDiscount(), billingSetup.getDiscountType(), billingSetup.getDiscountApply());
	 // 1) Only apply discount if “Apply == Applicable” AND “Type == CUSTOMER_PAYABLE”
	    double discountAmt = (billingSetup.getDiscountApply() == ChargesApply.Applicable
	            && billingSetup.getDiscountType() == ChargeType.CUSTOMER_PAYABLE)
	        ? applyCharge(
	              subTotal,
	              billingSetup.getDiscount(),
	              billingSetup.getDiscountType(),
	              billingSetup.getDiscountApply()
	          )
	        : 0.0;

	    // 2) Service charge (only for DINE_IN + CUSTOMER_PAYABLE)
	    double serviceCharge = (ordersDto.getOrderService() == Services.DINE_IN
	            && billingSetup.getServiceChargesApply() == ChargesApply.Applicable
	            && billingSetup.getServiceChargesType() == ChargeType.CUSTOMER_PAYABLE)
	        ? applyCharge(
	              subTotal,
	              billingSetup.getServiceCharges(),
	              billingSetup.getServiceChargesType(),
	              billingSetup.getServiceChargesApply()
	          )
	        : 0.0;

	    // 3) Packing charge
	    double packingCharge = 0.0;
	    if ((ordersDto.getOrderService() == Services.PICK_UP || ordersDto.getOrderService() == Services.DELIVERY)
	            && billingSetup.getPackingCharges() != null
	            && billingSetup.getPackingChargesType() == ChargeType.CUSTOMER_PAYABLE
	            && billingSetup.getPackingChargesApply() != ChargesApply.Not_Applicable) {
	        packingCharge = subTotal * (billingSetup.getPackingCharges() / 100.0);
	    }

	    //delivery charge
	    double deliveryCharge = 0.0;
	    if (ordersDto.getOrderService() == Services.DELIVERY
	            && billingSetup.getDeliveryCharges() != null
	            && billingSetup.getDeliveryChargesType() == ChargeType.CUSTOMER_PAYABLE
	            && billingSetup.getDeliveryChargesApply() != ChargesApply.Not_Applicable) {
	        deliveryCharge = subTotal * (billingSetup.getDeliveryCharges() / 100.0);
	    }

	    // 5) Platform fee
	    double platformFee = switch (ordersDto.getOrderService()) {
	        case PICK_UP -> (billingSetup.getPlatformFeePickUpApply() == ChargesApply.Applicable
	                && billingSetup.getPlatformFeePickUpType() == ChargeType.CUSTOMER_PAYABLE)
	            ? applyCharge(
	                  subTotal,
	                  billingSetup.getPlatformFeePickUp(),
	                  billingSetup.getPlatformFeePickUpType(),
	                  billingSetup.getPlatformFeePickUpApply()
	              )
	            : 0.0;

	        case DINE_IN -> (billingSetup.getPlatformFeeDineInApply() == ChargesApply.Applicable
	                && billingSetup.getPlatformFeeDineInType() == ChargeType.CUSTOMER_PAYABLE)
	            ? applyCharge(
	                  subTotal,
	                  billingSetup.getPlatformFeeDineIn(),
	                  billingSetup.getPlatformFeeDineInType(),
	                  billingSetup.getPlatformFeeDineInApply()
	              )
	            : 0.0;

	        case DELIVERY -> (billingSetup.getPlatformFeeDeliveryApply() == ChargesApply.Applicable
	                && billingSetup.getPlatformFeeDeliveryType() == ChargeType.CUSTOMER_PAYABLE)
	            ? applyCharge(
	                  subTotal,
	                  billingSetup.getPlatformFeeDelivery(),
	                  billingSetup.getPlatformFeeDeliveryType(),
	                  billingSetup.getPlatformFeeDeliveryApply()
	              )
	            : 0.0;

	        default -> 0.0;
	    };

	    // 6) CGST & SGST
	    double cgst = (billingSetup.getCgstApply() == ChargesApply.Applicable
	            && billingSetup.getCgstType() == ChargeType.CUSTOMER_PAYABLE)
	        ? applyCharge(
	              subTotal,
	              billingSetup.getCgst(),
	              billingSetup.getCgstType(),
	              billingSetup.getCgstApply()
	          )
	        : 0.0;

	    double sgst = (billingSetup.getSgstApply() == ChargesApply.Applicable
	            && billingSetup.getSgstType() == ChargeType.CUSTOMER_PAYABLE)
	        ? applyCharge(
	              subTotal,
	              billingSetup.getSgst(),
	              billingSetup.getSgstType(),
	              billingSetup.getSgstApply()
	          )
	        : 0.0;

	    // 7) Now the grand total is correct:
	    double grandTotal = subTotal
	        + serviceCharge
	        + packingCharge
	        + deliveryCharge
	        + platformFee
	        + cgst
	        + sgst
	        - discountAmt;

	    // 8) Assign to order
	    order.setServiceCharge(serviceCharge);
	    order.setPackingCharges(packingCharge);
	    order.setDeliveryCharges(deliveryCharge);
	    order.setPlatformCharges(platformFee);
	    order.setCgst(cgst);
	    order.setSgst(sgst);
	    order.setDiscountAmount(discountAmt);
	    order.setGrandTotal(grandTotal);
	    order.setTotalAmount(grandTotal);


	    // ---- Payment Handling ----

	    double walletDeducted = 0.0;
	    PaymentMethod selectedPayment = ordersDto.getPaymentMethod();
	    order.setPaymentMethod(selectedPayment);

	    if (selectedPayment == PaymentMethod.Maamaas_Wallet) {
	        Wallet wallet = walletRepo.findByUserId(userId)
	                .orElseThrow(() -> new ResourceNotFoundException("Wallet not found for user"));

	        WalletTypes walletType = ordersDto.getWalletTypes();
	        double available = switch (walletType) {
	            case Company_Credited_Amount -> wallet.getCompanyCreditedAmount();
	            case Self_Credited_Amount -> wallet.getSelfCreditedAmount();
	            case Earned_Amount -> wallet.getEarnedAmount();
	            case Cashbacks -> wallet.getCashbacks();
	            default -> throw new RuntimeException("Invalid Wallet Type Selected");
	        };

	        if (available < grandTotal) {
	            throw new RuntimeException("Insufficient balance in " + walletType);
	        }

	        // Deduct wallet amount
	        switch (walletType) {
	            case Company_Credited_Amount -> wallet.setCompanyCreditedAmount(available - grandTotal);
	            case Self_Credited_Amount -> wallet.setSelfCreditedAmount(available - grandTotal);
	            case Earned_Amount -> wallet.setEarnedAmount(available - grandTotal);
	            case Cashbacks -> wallet.setCashbacks(available - grandTotal);
	        }

	        // Update wallet balance
	        double newBalance = (wallet.getCompanyCreditedAmount() != null ? wallet.getCompanyCreditedAmount() : 0.0)
	                + (wallet.getSelfCreditedAmount() != null ? wallet.getSelfCreditedAmount() : 0.0)
	                + (wallet.getEarnedAmount() != null ? wallet.getEarnedAmount() : 0.0)
	                + (wallet.getCashbacks() != null ? wallet.getCashbacks() : 0.0);
	        wallet.setBalance(newBalance);
	        walletRepo.save(wallet);

	        // Save wallet transaction
	        WalletTransaction transaction = new WalletTransaction();
	        transaction.setUserId(userId);
	        transaction.setAmount(grandTotal);
	        transaction.setTransactionDate(LocalDateTime.now());
	        transaction.setWalletTypes(walletType);
	        transaction.setTransactionType("DEBIT");
	        walletTransactionRepo.save(transaction);

	        walletDeducted = grandTotal;
	        order.setWalletUsed(walletDeducted);
	    } else if (selectedPayment == PaymentMethod.Online_Payment || selectedPayment == PaymentMethod.Cash) {
	        order.setWalletUsed(0.0);
	        order.setRemainingPaymentMethod(selectedPayment);
	    } else {
	        throw new RuntimeException("Unsupported payment method: " + selectedPayment);
	    }

	    double remainingAmount = grandTotal - walletDeducted;
	    order.setRemainingPaymentMethod(remainingAmount > 0
	            ? (ordersDto.getRemainingPaymentMethod() != null ? ordersDto.getRemainingPaymentMethod() : selectedPayment)
	            : PaymentMethod.Maamaas_Wallet);

	    Orders saved = ordersRepo.save(order);
	    OrdersDto savedDto = new OrdersDto();
	    BeanUtils.copyProperties(saved, savedDto);

	    List<OrderListDto> savedOrderList = saved.getOrder().stream().map(item -> {
	        OrderListDto dto = new OrderListDto();
	        BeanUtils.copyProperties(item, dto);
	        return dto;
	    }).collect(Collectors.toList());

	    savedDto.setOrder(savedOrderList);
	    return savedDto;
	}

//	public OrdersDto createOrder(OrdersDto ordersDto, Long userId) {
//		User user = userRepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("User Not Found With The Id: " + userId));
//
//		Orders order = new Orders();
//		order.setCgst(ordersDto.getCgst());
//		order.setCouponCode(ordersDto.getCouponCode());
//		order.setDate(ordersDto.getDate());
//		order.setGrandTotal(ordersDto.getGrandTotal());
//		order.setLocation(ordersDto.getLocation());
//		order.setOrderDateAndTime(LocalDateTime.now());
//		order.setPincode(ordersDto.getPincode());
//		order.setService(ordersDto.getService());
//		order.setSgst(ordersDto.getSgst());
//		order.setSubTotal(ordersDto.getSubTotal());
//		order.setTime(ordersDto.getTime());
//		order.setServiceCharge(ordersDto.getServiceCharge());
//		order.setTotalAmount(ordersDto.getTotalAmount());
//		order.setUserId(userId);
//		order.setTransactionId(ordersDto.getTransactionId());
//		order.setPaymentStatus(ordersDto.getPaymentStatus());
//		order.setWalletTypes(ordersDto.getWalletTypes());
//		order.setDiscountAmount(ordersDto.getDiscountAmount());
//		order.setPackingCharges(ordersDto.getPackingCharges());
//		order.setDeliveryCharges(ordersDto.getDeliveryCharges());
//		order.setPlatformCharges(ordersDto.getPlatformCharges());
//		order.setPeople(ordersDto.getPeople());
//		order.setUserName(user.getUserName());
//		order.setAppType(ordersDto.getAppType());
//		order.setStatus(ordersDto.getStatus());
//		order.setOrderService(ordersDto.getOrderService());
//
//		double grandTotal = ordersDto.getGrandTotal();
//		double walletDeducted = 0.0;
//		PaymentMethod selectedPayment = ordersDto.getPaymentMethod();
//		order.setPaymentMethod(selectedPayment);
//
//		if (selectedPayment == PaymentMethod.Maamaas_Wallet) {
//			Wallet wallet = walletRepo.findByUserId(userId)
//					.orElseThrow(() -> new ResourceNotFoundException("Wallet not found for user"));
//
//			WalletTypes walletType = ordersDto.getWalletTypes();
//			double available = 0.0;
//
//			switch (walletType) {
//			case Company_Credited_Amount:
//				available = wallet.getCompanyCreditedAmount();
//				if (available >= grandTotal) {
//					wallet.setCompanyCreditedAmount(available - grandTotal);
//				} else {
//					throw new RuntimeException("Insufficient Company Credited Balance");
//				}
//				break;
//
//			case Self_Credited_Amount:
//				available = wallet.getSelfCreditedAmount();
//				if (available >= grandTotal) {
//					wallet.setSelfCreditedAmount(available - grandTotal);
//				} else {
//					throw new RuntimeException("Insufficient Self Credited Balance");
//				}
//				break;
//
//			case Earned_Amount:
//				available = wallet.getEarnedAmount();
//				if (available >= grandTotal) {
//					wallet.setEarnedAmount(available - grandTotal);
//				} else {
//					throw new RuntimeException("Insufficient Earned Amount");
//				}
//				break;
//
//			case Cashbacks:
//				available = wallet.getCashbacks();
//				if (available >= grandTotal) {
//					wallet.setCashbacks(available - grandTotal);
//				} else {
//					throw new RuntimeException("Insufficient Cashback Balance");
//				}
//				break;
//
//			default:
//				throw new RuntimeException("Invalid Wallet Type Selected");
//			}
//
//			// 🧮 Recalculate total balance after deduction
//			double company = wallet.getCompanyCreditedAmount() != null ? wallet.getCompanyCreditedAmount() : 0.0;
//			double self = wallet.getSelfCreditedAmount() != null ? wallet.getSelfCreditedAmount() : 0.0;
//			double earned = wallet.getEarnedAmount() != null ? wallet.getEarnedAmount() : 0.0;
//			double cashback = wallet.getCashbacks() != null ? wallet.getCashbacks() : 0.0;
//
//			double newBalance = company + self + earned + cashback;
//			wallet.setBalance(newBalance);
//
//			walletDeducted = grandTotal;
//			walletRepo.save(wallet);
//
//			// Save transaction
//			WalletTransaction transaction = new WalletTransaction();
//			transaction.setUserId(userId);
//			transaction.setAmount(walletDeducted);
//			transaction.setTransactionDate(LocalDateTime.now());
//			transaction.setWalletTypes(walletType);
//			transaction.setTransactionType("DEBIT");
//			walletTransactionRepo.save(transaction);
//
//			order.setWalletUsed(walletDeducted);
//		} else if (selectedPayment == PaymentMethod.Online_Payment || selectedPayment == PaymentMethod.Cash) {
//			order.setWalletUsed(0.0);
//			order.setRemainingPaymentMethod(selectedPayment);
//		} else {
//			throw new RuntimeException("Unsupported payment method: " + selectedPayment);
//		}
//
//		// 🔢 Remaining amount (if wallet partially used)
//		double remainingAmount = grandTotal - walletDeducted;
//
//		if (remainingAmount > 0) {
//			order.setRemainingPaymentMethod(
//					ordersDto.getRemainingPaymentMethod() != null ? ordersDto.getRemainingPaymentMethod()
//							: selectedPayment);
//		} else {
//			order.setRemainingPaymentMethod(PaymentMethod.Maamaas_Wallet);
//		}
//
//		// 🍽 Handle order items & stock update
//		List<OrderListEntity> orderItems = new ArrayList<>();
//
//		for (OrderListDto dto : ordersDto.getOrder()) {
//			Dish dish = dishRepo.findByDishName(dto.getDishName())
//					.orElseThrow(() -> new ResourceNotFoundException("Dish not found with name: " + dto.getDishName()));
//
//			Long stockQty = dish.getStockQuantity(); // Always fixed value
//			Long consumedQty = dish.getConsumedQuantity() != null ? dish.getConsumedQuantity() : 0L;
//			Long balanceQty = dish.getBalanceQuantity() != null ? dish.getBalanceQuantity() : stockQty;
//
//			// Check if enough balance is available
//			if (balanceQty < dto.getQuantity()) {
//				throw new RuntimeException("Not enough stock available for dish: " + dto.getDishName());
//			}
//
//			// ➡ Update consumed quantity
//			Long newConsumedQty = consumedQty + dto.getQuantity();
//			dish.setConsumedQuantity(newConsumedQty);
//
//			// ➡ Update balance quantity (Balance = Stock - Consumed)
//			Long newBalanceQty = stockQty - newConsumedQty;
//			dish.setBalanceQuantity(newBalanceQty);
//
//			// ➡ If balance becomes 0, set as Out of Stock
//			if (newBalanceQty == 0) {
//				dish.setStock(StockStatus.Out_of_Stock);
//			}
//
//			dishRepo.save(dish);
//
//			OrderListEntity item = new OrderListEntity();
//			item.setDishName(dto.getDishName());
//			item.setDishImage(dto.getDishImage());
//			item.setPrice(dto.getPrice());
//			item.setQuantity(dto.getQuantity());
//			item.setTotalPrice(dto.getTotalPrice());
//			item.setOrders(order);
//
//			orderItems.add(item);
//		}
//
//		order.setOrder(orderItems);
//
//		// 💾 Save order and return DTO
//		Orders saved = ordersRepo.save(order);
//
//		OrdersDto savedDto = new OrdersDto();
//		BeanUtils.copyProperties(saved, savedDto);
//
//		List<OrderListDto> savedOrderList = new ArrayList<>();
//		for (OrderListEntity savedItem : saved.getOrder()) {
//			OrderListDto dto = new OrderListDto();
//			dto.setDishName(savedItem.getDishName());
//			dto.setDishImage(savedItem.getDishImage());
//			dto.setPrice(savedItem.getPrice());
//			dto.setQuantity(savedItem.getQuantity());
//			dto.setTotalPrice(savedItem.getTotalPrice());
//			savedOrderList.add(dto);
//		}
//		savedDto.setOrder(savedOrderList);
//
//		return savedDto;
//	}

	@Override
	public List<OrdersDto> getAll() {
		List<Orders> ordersList = ordersRepo.findAll();

		List<OrdersDto> dtoList = new ArrayList<>();

		for (Orders order : ordersList) {
			OrdersDto dto = new OrdersDto();
			dto.setOrderId(order.getOrderId());
			dto.setUserId(order.getUserId());
			dto.setVendorId(order.getVendorId());
			dto.setOrderDateAndTime(order.getOrderDateAndTime());
			dto.setGrandTotal(order.getGrandTotal());
			dto.setSubTotal(order.getSubTotal());
			dto.setCgst(order.getCgst());
			dto.setSgst(order.getSgst());
			dto.setCouponCode(order.getCouponCode());
			dto.setDiscountAmount(order.getDiscountAmount());
			dto.setTotalAmount(order.getTotalAmount());
			dto.setServiceCharge(order.getServiceCharge());
			dto.setLocation(order.getLocation());
			dto.setPincode(order.getPincode());
			dto.setService(order.getService());
			dto.setTime(order.getTime());
			dto.setPaymentMethod(order.getPaymentMethod());
			dto.setRemainingPaymentMethod(order.getRemainingPaymentMethod());
			dto.setWalletTypes(order.getWalletTypes());
			dto.setPackingCharges(order.getPackingCharges());
			dto.setDeliveryCharges(order.getDeliveryCharges());
			dto.setPlatformCharges(order.getPlatformCharges());
			dto.setPeople(order.getPeople());
			dto.setAppType(order.getAppType());
			dto.setStatus(order.getStatus());
			dto.setOrderService(order.getOrderService());
			dto.setTransactionId(order.getTransactionId());
			dto.setPaymentStatus(order.getPaymentStatus());
//			dto.setUserName(order.getUserName());
			dto.setCashStatus(order.getCashStatus());
			dto.setRatings(order.getRatings());
			dto.setFeedback(order.getFeedback());
			dto.setRatedAt(order.getRatedAt());

			if (dto.getUserId() != null) {
				// 🔁 Get user name from userId
				User user = userRepo.findById(order.getUserId()).orElseThrow(
						() -> new ResourceNotFoundException("User Not Found With Id: " + order.getUserId()));
				dto.setUserName(user.getUserName());
			} else {
				Vendor user = vendorRepo.findById(order.getVendorId()).orElseThrow(
						() -> new ResourceNotFoundException("User Not Found With Id: " + order.getVendorId()));
				dto.setUserName(user.getUserName());
			}

			// 🔁 Convert Order Items
			List<OrderListDto> itemList = order.getOrder().stream().map(item -> {
				OrderListDto itemDto = new OrderListDto();
				itemDto.setDishName(item.getDishName());
				itemDto.setDishImage(item.getDishImage());
				itemDto.setPrice(item.getPrice());
				itemDto.setQuantity(item.getQuantity());
				itemDto.setTotalPrice(item.getTotalPrice());
				return itemDto;
			}).collect(Collectors.toList());

			dto.setOrder(itemList);

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public OrderStatusDto editStatus(OrderStatusDto OrderStatusDto, Long orderId) {
		Optional<Orders> opt = this.ordersRepo.findById(orderId);
		if (opt.isPresent()) {
			Orders orders = opt.get();
			if (OrderStatusDto.getOrderStatus() != null) {
				orders.setStatus(OrderStatusDto.getOrderStatus());
			}
			if(OrderStatusDto.getCashStatus()!=null) {
				orders.setCashStatus(OrderStatusDto.getCashStatus());
			}
			Orders updatedOrders = this.ordersRepo.save(orders);
			return convertToDto1(updatedOrders);
		} else {
			throw new ResourceNotFoundException("Order Is Not Found With Id: " + orderId);
		}
	}

	private OrderStatusDto convertToDto1(Orders entity) {
		OrderStatusDto dto = new OrderStatusDto();
		dto.setOrderStatus(entity.getStatus());
		dto.setCashStatus(entity.getCashStatus());
		return dto;
	}

	@Override
//	public OrdersDto createOrderByVendor(OrdersDto ordersDto, Long vendorId) {
//		Vendor vendor = vendorRepo.findById(vendorId)
//				.orElseThrow(() -> new ResourceNotFoundException("User Not Found With The Id: " + vendorId));
//
//		Orders order = new Orders();
//		order.setCgst(ordersDto.getCgst());
//		order.setCouponCode(ordersDto.getCouponCode());
//		order.setDate(ordersDto.getDate());
//		order.setGrandTotal(ordersDto.getGrandTotal());
//		order.setLocation(ordersDto.getLocation());
//		order.setOrderDateAndTime(LocalDateTime.now());
//		order.setPincode(ordersDto.getPincode());
//		order.setService(ordersDto.getService());
//		order.setSgst(ordersDto.getSgst());
//		order.setSubTotal(ordersDto.getSubTotal());
//		order.setTime(ordersDto.getTime());
//		order.setServiceCharge(ordersDto.getServiceCharge());
//		order.setTotalAmount(ordersDto.getTotalAmount());
////		order.setUserId(userId);
//		order.setVendorId(vendorId);
//		order.setTransactionId(ordersDto.getTransactionId());
//		order.setPaymentStatus(ordersDto.getPaymentStatus());
//		order.setWalletTypes(ordersDto.getWalletTypes());
//		order.setDiscountAmount(ordersDto.getDiscountAmount());
//		order.setPackingCharges(ordersDto.getPackingCharges());
//		order.setDeliveryCharges(ordersDto.getDeliveryCharges());
//		order.setPlatformCharges(ordersDto.getPlatformCharges());
//		order.setPeople(ordersDto.getPeople());
//		order.setUserName(vendor.getUserName());
//		order.setAppType(ordersDto.getAppType());
//		order.setStatus(ordersDto.getStatus());
//		order.setOrderService(ordersDto.getOrderService());
//
//		double grandTotal = ordersDto.getGrandTotal();
//		double walletDeducted = 0.0;
//		PaymentMethod selectedPayment = ordersDto.getPaymentMethod();
//		order.setPaymentMethod(selectedPayment);
//
////		if (selectedPayment == PaymentMethod.Maamaas_Wallet) {
////			Wallet wallet = walletRepo.findByUserId(userId)
////					.orElseThrow(() -> new ResourceNotFoundException("Wallet not found for user"));
////
////			WalletTypes walletType = ordersDto.getWalletTypes();
////			double available = 0.0;
////
////			switch (walletType) {
////			case Company_Credited_Amount:
////				available = wallet.getCompanyCreditedAmount();
////				if (available >= grandTotal) {
////					wallet.setCompanyCreditedAmount(available - grandTotal);
////				} else {
////					throw new RuntimeException("Insufficient Company Credited Balance");
////				}
////				break;
////
////			case Self_Credited_Amount:
////				available = wallet.getSelfCreditedAmount();
////				if (available >= grandTotal) {
////					wallet.setSelfCreditedAmount(available - grandTotal);
////				} else {
////					throw new RuntimeException("Insufficient Self Credited Balance");
////				}
////				break;
////
////			case Earned_Amount:
////				available = wallet.getEarnedAmount();
////				if (available >= grandTotal) {
////					wallet.setEarnedAmount(available - grandTotal);
////				} else {
////					throw new RuntimeException("Insufficient Earned Amount");
////				}
////				break;
////
////			case Cashbacks:
////				available = wallet.getCashbacks();
////				if (available >= grandTotal) {
////					wallet.setCashbacks(available - grandTotal);
////				} else {
////					throw new RuntimeException("Insufficient Cashback Balance");
////				}
////				break;
////
////			default:
////				throw new RuntimeException("Invalid Wallet Type Selected");
////			}
////
////			// 🧮 Recalculate total balance after deduction
////			double company = wallet.getCompanyCreditedAmount() != null ? wallet.getCompanyCreditedAmount() : 0.0;
////			double self = wallet.getSelfCreditedAmount() != null ? wallet.getSelfCreditedAmount() : 0.0;
////			double earned = wallet.getEarnedAmount() != null ? wallet.getEarnedAmount() : 0.0;
////			double cashback = wallet.getCashbacks() != null ? wallet.getCashbacks() : 0.0;
////
////			double newBalance = company + self + earned + cashback;
////			wallet.setBalance(newBalance);
////
////
////			walletDeducted = grandTotal;
////			walletRepo.save(wallet);
////
////			// Save transaction
////			WalletTransaction transaction = new WalletTransaction();
////			transaction.setUserId(userId);
////			transaction.setAmount(walletDeducted);
////			transaction.setTransactionDate(LocalDateTime.now());
////			transaction.setWalletTypes(walletType);
////			transaction.setTransactionType("DEBIT");
////			walletTransactionRepo.save(transaction);
////
////			order.setWalletUsed(walletDeducted);
////		} else if (selectedPayment == PaymentMethod.Online_Payment || selectedPayment == PaymentMethod.Cash) {
////			order.setWalletUsed(0.0);
////			order.setRemainingPaymentMethod(selectedPayment);
////		} else {
////			throw new RuntimeException("Unsupported payment method: " + selectedPayment);
////		}
////
////		// 🔢 Remaining amount (if wallet partially used)
////		double remainingAmount = grandTotal - walletDeducted;
////
////		if (remainingAmount > 0) {
////			order.setRemainingPaymentMethod(
////					ordersDto.getRemainingPaymentMethod() != null ? ordersDto.getRemainingPaymentMethod()
////							: selectedPayment);
////		} else {
////			order.setRemainingPaymentMethod(PaymentMethod.Maamaas_Wallet);
////		}
//
//		// 🍽 Handle order items & stock update
//		List<OrderListEntity> orderItems = new ArrayList<>();
//
//		for (OrderListDto dto : ordersDto.getOrder()) {
//			Dish dish = dishRepo.findByDishName(dto.getDishName())
//					.orElseThrow(() -> new ResourceNotFoundException("Dish not found with name: " + dto.getDishName()));
//
//			Long stockQty = dish.getStockQuantity(); // Always fixed value
//			Long consumedQty = dish.getConsumedQuantity() != null ? dish.getConsumedQuantity() : 0L;
//			Long balanceQty = dish.getBalanceQuantity() != null ? dish.getBalanceQuantity() : stockQty;
//
//			// Check if enough balance is available
////		    if (balanceQty < dto.getQuantity()) {
////		        throw new RuntimeException("Not enough stock available for dish: " + dto.getDishName());
////		    }//for basic requirement
//
//			// ➡ Update consumed quantity
//			Long newConsumedQty = consumedQty + dto.getQuantity();
//			dish.setConsumedQuantity(newConsumedQty);
//
//			// ➡ Update balance quantity (Balance = Stock - Consumed)
//			Long newBalanceQty = stockQty - newConsumedQty;
//			dish.setBalanceQuantity(newBalanceQty);
//
//			// ➡ If balance becomes 0, set as Out of Stock
////		    if (newBalanceQty == 0) {
////		        dish.setStock(StockStatus.Out_of_Stock);
////		    }//for basic requirement
//
//			dishRepo.save(dish);
//
//			OrderListEntity item = new OrderListEntity();
//			item.setDishName(dto.getDishName());
//			item.setDishImage(dto.getDishImage());
//			item.setPrice(dto.getPrice());
//			item.setQuantity(dto.getQuantity());
//			item.setTotalPrice(dto.getTotalPrice());
//			item.setOrders(order);
//
//			orderItems.add(item);
//		}
//
//		order.setOrder(orderItems);
//
//		// 💾 Save order and return DTO
//		Orders saved = ordersRepo.save(order);
//
//		OrdersDto savedDto = new OrdersDto();
//		BeanUtils.copyProperties(saved, savedDto);
//
//		List<OrderListDto> savedOrderList = new ArrayList<>();
//		for (OrderListEntity savedItem : saved.getOrder()) {
//			OrderListDto dto = new OrderListDto();
//			dto.setDishName(savedItem.getDishName());
//			dto.setDishImage(savedItem.getDishImage());
//			dto.setPrice(savedItem.getPrice());
//			dto.setQuantity(savedItem.getQuantity());
//			dto.setTotalPrice(savedItem.getTotalPrice());
//			savedOrderList.add(dto);
//		}
//		savedDto.setOrder(savedOrderList);
//
//		return savedDto;
//	}
	public OrdersDto createOrderByVendor(OrdersDto dto, Long vendorId) {
	    Vendor vendor = vendorRepo.findById(vendorId)
	            .orElseThrow(() -> new ResourceNotFoundException("Vendor Not Found With Id: " + vendorId));

	    List<OrderListDto> items = dto.getOrder();
	    if (items == null || items.isEmpty()) {
	        throw new IllegalArgumentException("Order must contain at least one item.");
	    }

	    // Ensure all dishes belong to the same vendor
	    Set<Long> vendorIds = items.stream()
	            .map(item -> dishRepo.findByDishNameAndVendor_VendorId(item.getDishName(), vendorId)
	                    .orElseThrow(() -> new EntityNotFoundException("Dish not found: " + item.getDishName()))
	                    .getVendor().getVendorId())
	            .collect(Collectors.toSet());
	    if (vendorIds.size() != 1) {
	        throw new IllegalArgumentException("All dishes must belong to the same vendor.");
	    }

	    BillingSetup bs = billingRepo.findByVendor_VendorId(vendorId)
	            .orElseThrow(() -> new EntityNotFoundException("Billing setup not found for vendor " + vendorId));

	    // 1) Calculate subTotal
	    double subTotal = 0.0;
	    for (OrderListDto item : items) {
	        Dish dish = dishRepo.findByDishNameAndVendor_VendorId(item.getDishName(), vendorId)
	                .orElseThrow(() -> new EntityNotFoundException("Dish not found: " + item.getDishName()));
	        double itemTotal = dish.getPrice() * item.getQuantity();
	        item.setPrice(dish.getPrice());
	        item.setTotalPrice(itemTotal);
	        subTotal += itemTotal;
	    }

	    // 2) Discount (only if Applicable and CUSTOMER_PAYABLE)
	    double discountAmt = (bs.getDiscount() != null
	            && bs.getDiscountType() == ChargeType.CUSTOMER_PAYABLE
	            && bs.getDiscountApply() == ChargesApply.Applicable)
	        ? subTotal * (bs.getDiscount() / 100.0)
	        : 0.0;

	    // 3) Service Charge (only for DINE_IN, Applicable, CUSTOMER_PAYABLE)
	    double serviceCharge = (dto.getOrderService() == Services.DINE_IN
	            && bs.getServiceCharges() != null
	            && bs.getServiceChargesType() == ChargeType.CUSTOMER_PAYABLE
	            && bs.getServiceChargesApply() == ChargesApply.Applicable)
	        ? subTotal * (bs.getServiceCharges() / 100.0)
	        : 0.0;

	    // 4) Packing Charge (Applicable, CUSTOMER_PAYABLE)
	    double packingCharge = 0.0;
	    if ((dto.getOrderService() == Services.PICK_UP || dto.getOrderService() == Services.DELIVERY)
	            && bs.getPackingCharges() != null
	            && bs.getPackingChargesType() == ChargeType.CUSTOMER_PAYABLE
	            && bs.getPackingChargesApply() != ChargesApply.Not_Applicable) {
	        packingCharge = subTotal * (bs.getPackingCharges() / 100.0);
	    }

	    // 4) Delivery Charge:
//	        – FOR DINE_IN: apply if CUSTOMER_PAYABLE + not Not_Applicable
//	        – FOR DELIVERY: apply if CUSTOMER_PAYABLE + not Not_Applicable
//	        – FOR PICK_UP: always 0
	    double deliveryCharge = 0.0;
	    if (dto.getOrderService() == Services.DELIVERY
	            && bs.getDeliveryCharges() != null
	            && bs.getDeliveryChargesType() == ChargeType.CUSTOMER_PAYABLE
	            && bs.getDeliveryChargesApply() != ChargesApply.Not_Applicable) {
	        deliveryCharge = subTotal * (bs.getDeliveryCharges() / 100.0);
	    }

	    // 6) Platform Fee (based on OrderService, Applicable, CUSTOMER_PAYABLE)
	    double platformFee = switch (dto.getOrderService()) {
	        case PICK_UP -> (bs.getPlatformFeePickUp() != null
	                && bs.getPlatformFeePickUpType() == ChargeType.CUSTOMER_PAYABLE
	                && bs.getPlatformFeePickUpApply() == ChargesApply.Applicable)
	            ? subTotal * (bs.getPlatformFeePickUp() / 100.0)
	            : 0.0;

	        case DINE_IN -> (bs.getPlatformFeeDineIn() != null
	                && bs.getPlatformFeeDineInType() == ChargeType.CUSTOMER_PAYABLE
	                && bs.getPlatformFeeDineInApply() == ChargesApply.Applicable)
	            ? subTotal * (bs.getPlatformFeeDineIn() / 100.0)
	            : 0.0;

	        case DELIVERY -> (bs.getPlatformFeeDelivery() != null
	                && bs.getPlatformFeeDeliveryType() == ChargeType.CUSTOMER_PAYABLE
	                && bs.getPlatformFeeDeliveryApply() == ChargesApply.Applicable)
	            ? subTotal * (bs.getPlatformFeeDelivery() / 100.0)
	            : 0.0;

	        default -> 0.0;
	    };

	    // 7) CGST (Applicable, CUSTOMER_PAYABLE)
	    double cgst = (bs.getCgst() != null
	            && bs.getCgstType() == ChargeType.CUSTOMER_PAYABLE
	            && bs.getCgstApply() == ChargesApply.Applicable)
	        ? subTotal * (bs.getCgst() / 100.0)
	        : 0.0;

	    // 8) SGST (Applicable, CUSTOMER_PAYABLE)
	    double sgst = (bs.getSgst() != null
	            && bs.getSgstType() == ChargeType.CUSTOMER_PAYABLE
	            && bs.getSgstApply() == ChargesApply.Applicable)
	        ? subTotal * (bs.getSgst() / 100.0)
	        : 0.0;

	    // 9) Compute grandTotal
	    double grandTotal = subTotal
	            + serviceCharge
	            + packingCharge
	            + deliveryCharge
	            + platformFee
	            + cgst
	            + sgst
	            - discountAmt;

	    // 10) Build Orders entity and set charge fields
	    Orders order = new Orders();
	    order.setVendorId(vendorId);
	    order.setDate(dto.getDate());
	    order.setOrderDateAndTime(LocalDateTime.now());
	    order.setSubTotal(subTotal);
	    order.setServiceCharge(serviceCharge);
	    order.setPackingCharges(packingCharge);
	    order.setDeliveryCharges(deliveryCharge);
	    order.setPlatformCharges(platformFee);
	    order.setCgst(cgst);
	    order.setSgst(sgst);
	    order.setGrandTotal(grandTotal);
	    order.setDiscountAmount(discountAmt);
	    order.setStatus(dto.getStatus());
	    order.setTime(dto.getTime());
	    order.setLocation(dto.getLocation());
	    order.setPincode(dto.getPincode());
	    order.setAppType(dto.getAppType());
	    order.setPeople(dto.getPeople());
	    order.setPaymentMethod(dto.getPaymentMethod());
	    order.setPaymentStatus(dto.getPaymentStatus());
	    order.setTransactionId(dto.getTransactionId());
	    order.setCouponCode(dto.getCouponCode());
	    order.setUserName(vendor.getUserName());
	    order.setOrderService(dto.getOrderService());
	    order.setCashStatus(dto.getCashStatus());

	    // 11) Save order items and update stock
	    List<OrderListEntity> orderItems = new ArrayList<>();
	    for (OrderListDto item : items) {
	        Dish dish = dishRepo.findByDishNameAndVendor_VendorId(item.getDishName(), vendorId)
	                .orElseThrow(() -> new EntityNotFoundException("Dish not found: " + item.getDishName()));

	        dish.setConsumedQuantity(dish.getConsumedQuantity() + item.getQuantity());
	        dish.setBalanceQuantity(dish.getStockQuantity() - dish.getConsumedQuantity());
	        dishRepo.save(dish);

	        OrderListEntity entity = new OrderListEntity();
	        entity.setDishName(item.getDishName());
	        entity.setDishImage(item.getDishImage());
	        entity.setPrice(item.getPrice());
	        entity.setQuantity(item.getQuantity());
	        entity.setTotalPrice(item.getTotalPrice());
	        entity.setOrders(order);
	        orderItems.add(entity);
	    }
	    order.setOrder(orderItems);

	    // 12) Save and return DTO
	    Orders savedOrder = ordersRepo.save(order);
	    OrdersDto responseDto = new OrdersDto();
	    BeanUtils.copyProperties(savedOrder, responseDto);
	    List<OrderListDto> responseItems = orderItems.stream().map(entity -> {
	        OrderListDto res = new OrderListDto();
	        res.setDishName(entity.getDishName());
	        res.setDishImage(entity.getDishImage());
	        res.setPrice(entity.getPrice());
	        res.setQuantity(entity.getQuantity());
	        res.setTotalPrice(entity.getTotalPrice());
	        return res;
	    }).collect(Collectors.toList());
	    responseDto.setOrder(responseItems);

	    return responseDto;
	}




	@Override
	public List<OrdersDto> getAllByVendorId(Long vendorId) {
		List<Orders> orders = ordersRepo.findAllByVendorId(vendorId);

		if (orders.isEmpty()) {
			throw new ResourceNotFoundException("No orders found for vendorId: " + vendorId);
		}

		List<OrdersDto> orderDtos = new ArrayList<>();

		for (Orders order : orders) {
			OrdersDto dto = new OrdersDto();

			dto.setOrderId(order.getOrderId());
			dto.setVendorId(order.getVendorId());
			dto.setLocation(order.getLocation());
			dto.setService(order.getService());
			dto.setPincode(order.getPincode());
			dto.setDate(order.getDate());
			dto.setTime(order.getTime());
			dto.setOrderDateAndTime(order.getOrderDateAndTime());
			dto.setGrandTotal(order.getGrandTotal());
			dto.setCouponCode(order.getCouponCode());
			dto.setDiscountAmount(order.getDiscountAmount());
			dto.setSgst(order.getSgst());
			dto.setCgst(order.getCgst());
			dto.setSubTotal(order.getSubTotal());
			dto.setServiceCharge(order.getServiceCharge());
			dto.setTotalAmount(order.getTotalAmount());
			dto.setPaymentMethod(order.getPaymentMethod());
			dto.setPackingCharges(order.getPackingCharges());
			dto.setDeliveryCharges(order.getDeliveryCharges());
			dto.setPlatformCharges(order.getPlatformCharges());
			dto.setTransactionId(order.getTransactionId());
			dto.setPaymentStatus(order.getPaymentStatus());
			dto.setPeople(order.getPeople());
			dto.setAppType(order.getAppType());
//			dto.setService(order.getService());
			dto.setOrderService(order.getOrderService());
			dto.setStatus(order.getStatus());
//			dto.setUserName(order.getUserName());
			dto.setCashStatus(order.getCashStatus());
			dto.setRatings(order.getRatings());
			dto.setFeedback(order.getFeedback());
			dto.setRatedAt(order.getRatedAt());

			// ✅ Correct usage of order.getUserId()
			Vendor vendor = vendorRepo.findById(order.getVendorId()).orElseThrow(
					() -> new ResourceNotFoundException("Vendor Not Found with ID: " + order.getVendorId()));
			dto.setUserName(vendor.getUserName()); // Or getUserName(), depending on your entity

			// ✅ Convert Order Items
			List<OrderListDto> itemDtos = new ArrayList<>();
			for (OrderListEntity item : order.getOrder()) {
				OrderListDto itemDto = new OrderListDto();
				itemDto.setDishName(item.getDishName());
				itemDto.setPrice(item.getPrice());
				itemDto.setQuantity(item.getQuantity());
				itemDto.setTotalPrice(item.getTotalPrice());
				itemDto.setDishImage(item.getDishImage());
				itemDtos.add(itemDto);
			}

			dto.setOrder(itemDtos);
			orderDtos.add(dto);
		}

		return orderDtos;
	}

	private OrdersDto convertToDto(Orders order) {
		OrdersDto dto = new OrdersDto();
		dto.setOrderId(order.getOrderId());
		dto.setVendorId(order.getVendorId());
		dto.setCashStatus(order.getCashStatus());
		dto.setStatus(order.getStatus());
		dto.setLocation(order.getLocation());
		dto.setService(order.getService());
		dto.setPincode(order.getPincode());
		dto.setDate(order.getDate());
		dto.setTime(order.getTime());
		dto.setOrderDateAndTime(order.getOrderDateAndTime());
		dto.setGrandTotal(order.getGrandTotal());
		dto.setCouponCode(order.getCouponCode());
		dto.setDiscountAmount(order.getDiscountAmount());
		dto.setSgst(order.getSgst());
		dto.setCgst(order.getCgst());
		dto.setSubTotal(order.getSubTotal());
		dto.setServiceCharge(order.getServiceCharge());
		dto.setTotalAmount(order.getTotalAmount());
		dto.setPaymentMethod(order.getPaymentMethod());
		dto.setPackingCharges(order.getPackingCharges());
		dto.setDeliveryCharges(order.getDeliveryCharges());
		dto.setPlatformCharges(order.getPlatformCharges());
		dto.setTransactionId(order.getTransactionId());
		dto.setPaymentStatus(order.getPaymentStatus());
		dto.setPeople(order.getPeople());
		dto.setAppType(order.getAppType());
		dto.setCashStatus(order.getCashStatus());
		dto.setOrderService(order.getOrderService());
		dto.setRatedAt(order.getRatedAt());
		dto.setFeedback(order.getFeedback());
		dto.setRatings(order.getRatings());
		dto.setStatus(order.getStatus());

		return dto;
	}

	public List<OrdersDto> getAllOrdersFromAllVendors() {
		List<Orders> orders = ordersRepo.findAll();

		return orders.stream().filter(order -> order.getVendorId() != null) // ensures vendor is assigned
				.map(this::convertToDto).collect(Collectors.toList());
	}

	@Override
	public Orders createOrder(OrdersDto dto) {
	    if (dto.getOrder().isEmpty()) {
	        throw new IllegalArgumentException("Order must contain at least one item.");
	    }

	    List<OrderListDto> items = dto.getOrder();

	    // Validate all dishes belong to same vendor
	    Set<Long> vendorIds = items.stream()
	        .map(item -> {
	            Dish dish = dishRepo.findByDishNameAndVendor_VendorId(item.getDishName(), dto.getVendorId())
	                .orElseThrow(() -> new EntityNotFoundException("Dish not found: " + item.getDishName()));
	            return dish.getVendor().getVendorId();
	        })
	        .collect(Collectors.toSet());

	    if (vendorIds.size() != 1) {
	        throw new IllegalArgumentException("All dishes must belong to the same vendor.");
	    }

	    Long vendorId = vendorIds.iterator().next();

	    BillingSetup bs = billingRepo.findByVendor_VendorId(vendorId)
	        .orElseThrow(() -> new EntityNotFoundException("Billing setup not found for vendor " + vendorId));

	    double subTotal = 0.0;

	    for (OrderListDto item : items) {
	        Dish dish = dishRepo.findByDishNameAndVendor_VendorId(item.getDishName(), vendorId)
	            .orElseThrow(() -> new EntityNotFoundException("Dish not found: " + item.getDishName()));
	        double itemTotal = dish.getPrice() * item.getQuantity();
	        item.setPrice(dish.getPrice());
	        item.setTotalPrice(itemTotal);
	        subTotal += itemTotal;
	    }

	    // Apply charges based on responsibility
	    double discountAmt = applyCharge(subTotal, bs.getDiscount(), bs.getDiscountType(),bs.getDiscountApply());
	    double serviceCharge = applyCharge(subTotal, bs.getServiceCharges(), bs.getServiceChargesType(),bs.getServiceChargesApply());
	    double packing = applyCharge(subTotal, bs.getPackingCharges(), bs.getPackingChargesType(),bs.getPackingChargesApply());
	    double delivery = applyCharge(subTotal, bs.getDeliveryCharges(), bs.getDeliveryChargesType(),bs.getDeliveryChargesApply());

	    if(dto.getOrderService() == Services.DINE_IN) {
	    	 bs.setServiceChargesApply(ChargesApply.Applicable);
	    }
	    double platformFee = switch (dto.getOrderService()) {
	        case PICK_UP -> applyCharge(subTotal, bs.getPlatformFeePickUp(), bs.getPlatformFeePickUpType(),bs.getPlatformFeePickUpApply());
	        case DINE_IN -> applyCharge(subTotal, bs.getPlatformFeeDineIn(), bs.getPlatformFeeDineInType(),bs.getPlatformFeeDineInApply());
	        case DELIVERY -> applyCharge(subTotal, bs.getPlatformFeeDelivery(), bs.getPlatformFeeDeliveryType(),bs.getPlatformFeeDeliveryApply());
	        default -> 0.0;
	    };

	    double taxable = subTotal - discountAmt + serviceCharge + packing + delivery + platformFee;

	    double cgst = applyCharge(taxable, bs.getCgst(), bs.getCgstType(),bs.getCgstApply());
	    double sgst = applyCharge(taxable, bs.getSgst(), bs.getSgstType(),bs.getSgstApply());

	    double totalAmount = taxable + cgst + sgst;

	    double grandTotal = subTotal
	        + (bs.getServiceChargesType() == ChargeType.CUSTOMER_PAYABLE ? serviceCharge : 0)
	        + (bs.getPackingChargesType() == ChargeType.CUSTOMER_PAYABLE ? packing : 0)
	        + (bs.getDeliveryChargesType() == ChargeType.CUSTOMER_PAYABLE ? delivery : 0)
	        + (platformFee)
	        + (bs.getCgstType() == ChargeType.CUSTOMER_PAYABLE ? cgst : 0)
	        + (bs.getSgstType() == ChargeType.CUSTOMER_PAYABLE ? sgst : 0)
	        - discountAmt;
	    
	    

	    Orders order = new Orders();
	    order.setVendorId(vendorId);
	    order.setUserId(dto.getUserId());
	    order.setLocation(dto.getLocation());
	    order.setPincode(dto.getPincode());
	    order.setDate(dto.getDate());
	    order.setOrderDateAndTime(dto.getOrderDateAndTime());
	    order.setCouponCode(dto.getCouponCode());
	    order.setPaymentMethod(dto.getPaymentMethod());
	    order.setRemainingPaymentMethod(dto.getRemainingPaymentMethod());
	    order.setWalletUsed(dto.getWalletUsed());
	    order.setUserName(dto.getUserName());
	    order.setWalletTypes(dto.getWalletTypes());
	    order.setPeople(dto.getPeople());
	    order.setStatus(dto.getStatus());
	    order.setOrderService(dto.getOrderService());
	    order.setAppType(dto.getAppType());
	    order.setTransactionId(dto.getTransactionId());
	    order.setPaymentStatus(dto.getPaymentStatus());
	    order.setService(dto.getService());

	    order.setSubTotal(subTotal);
	    order.setDiscountAmount(discountAmt);
	    order.setServiceCharge(serviceCharge);
	    order.setPackingCharges(packing);
	    order.setDeliveryCharges(delivery);
	    order.setPlatformCharges(platformFee);
	    order.setCgst(cgst);
	    order.setSgst(sgst);
	    order.setTotalAmount(totalAmount);
	    order.setGrandTotal(grandTotal);

	    return ordersRepo.save(order);
	}

	private double applyCharge(double base, Double percent, ChargeType chargeType, ChargesApply chargesApply) {
	    if (percent == null) {
	        System.out.println("Charge skipped due to null percent");
	        return 0.0;
	    }
	    if (chargeType == ChargeType.BUSINESS_BORNE && chargesApply == ChargesApply.Not_Applicable) {
	        System.out.println("Charge skipped due to BUSINESS_BORNE + Not_Applicable");
	        return 0.0;
	    }
	    double result = base * (percent / 100.0);
	    System.out.println("Charge applied: " + result);
	    return result;
	}


	@Override
	public List<OrdersDto> getAllOrdersFromAllUser() {
	    List<Orders> orders = ordersRepo.findAll();

	    return orders.stream()
	            .filter(order -> order.getUserId() != null) // ensures user is assigned
	            .map(this::convertToDto)
	            .collect(Collectors.toList());
	}

	@Override
	public OrdersFeedbackDto submitFeedback(Long orderId, OrdersFeedbackDto feedback) {
		Orders order= ordersRepo.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("orderId not found: "+orderId));
		if (feedback.getRatings() != null) {
	        if (feedback.getRatings() < 1 || feedback.getRatings() > 5) {
	            throw new IllegalArgumentException("Rating must be between 1 and 5");
	        }
		}
		order.setRatings(feedback.getRatings());
		order.setFeedback(feedback.getFeedback());
		order.setRatedAt(LocalDateTime.now());
		ordersRepo.save(order);
		return feedback;
	}
}
