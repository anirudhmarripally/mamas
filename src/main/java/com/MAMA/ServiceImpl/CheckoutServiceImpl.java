package com.MAMA.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.CartCheckOutListEntity;
import com.MAMA.Models.Checkout;
import com.MAMA.Models.Coupon;
import com.MAMA.Models.User;
import com.MAMA.Paylods.CartCheckOutListDto;
import com.MAMA.Paylods.CartCheckoutDto;
import com.MAMA.Repo.CheckoutRepo;
import com.MAMA.Repo.CouponRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.CheckoutService;
import com.Util.ResourceNotFoundException;
import com.Util.ResourceNotFoundException.InvalidCouponException;

import jakarta.transaction.Transactional;

@Service

public class CheckoutServiceImpl implements CheckoutService {

	@Autowired
	CheckoutRepo checkoutRepo;

	@Autowired
	UserRepo userRepo;
	
	@Autowired
	CouponRepo couponRepo;

	@Override
	public CartCheckOutListDto saveDto(CartCheckOutListDto cartCheckOutListDto, Long userId) {
		User user = userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

		// Create a new Checkout entity
		Checkout entity = new Checkout();
		entity.setDate(cartCheckOutListDto.getDate());
		entity.setLocation(cartCheckOutListDto.getLocation());
		entity.setPincode(cartCheckOutListDto.getPincode());
		entity.setService(cartCheckOutListDto.getService());
		entity.setTime(cartCheckOutListDto.getTime());
		
		entity.setUserId(userId); // Use the passed userId, not from DTO

		// Convert DTO List to Entity List
		List<CartCheckOutListEntity> checkoutList = new ArrayList<>();
		for (CartCheckoutDto dto : cartCheckOutListDto.getCheckout()) {
			CartCheckOutListEntity item = new CartCheckOutListEntity();
			item.setDishName(dto.getDishName());
			item.setPrice(dto.getPrice());
			item.setQuantity(dto.getQuantity());
			item.setTotalPrice(dto.getTotalPrice());
			item.setDishImage(dto.getDishImage()); // Ensure it's a valid byte array
			item.setCheckout(entity); // Associate with Checkout entity
			checkoutList.add(item);
		}
		entity.setCheckout(checkoutList); // Set the converted list to the entity

		// Save the checkout entity (this also saves CartCheckOutListEntity due to
		// cascade)
		Checkout savedEntity = checkoutRepo.save(entity);

		// Convert back to DTO
		CartCheckOutListDto savedDto = new CartCheckOutListDto();
		savedDto.setDate(savedEntity.getDate());
		savedDto.setLocation(savedEntity.getLocation());
		savedDto.setPincode(savedEntity.getPincode());
		savedDto.setService(savedEntity.getService());
		savedDto.setTime(savedEntity.getTime());
	    savedDto.setUserId(savedEntity.getUserId());
	    savedDto.setId(savedEntity.getId());

		// Convert saved entity list to DTO list
		List<CartCheckoutDto> savedCheckoutList = new ArrayList<>();
		for (CartCheckOutListEntity savedItem : savedEntity.getCheckout()) {
			CartCheckoutDto savedDtoItem = new CartCheckoutDto();
			savedDtoItem.setDishName(savedItem.getDishName());
			savedDtoItem.setPrice(savedItem.getPrice());
			savedDtoItem.setQuantity(savedItem.getQuantity());
			savedDtoItem.setTotalPrice(savedItem.getTotalPrice());
			savedDtoItem.setDishImage(savedItem.getDishImage());
			savedCheckoutList.add(savedDtoItem);
		}
		savedDto.setCheckout(savedCheckoutList);

		return savedDto;
	}
	
//	@Override
//	@Transactional
//	public CartCheckOutListDto saveDto(CartCheckOutListDto cartCheckOutListDto, Long userId) {
//	    User user = userRepo.findById(userId)
//	            .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
//
//	    // Create a new Checkout entity
//	    Checkout entity = new Checkout();
//	    entity.setDate(cartCheckOutListDto.getDate());
//	    entity.setLocation(cartCheckOutListDto.getLocation());
//	    entity.setPincode(cartCheckOutListDto.getPincode());
//	    entity.setService(cartCheckOutListDto.getService());
//	    entity.setTime(cartCheckOutListDto.getTime());
//	    entity.setUserId(userId); // Use the passed userId, not from DTO
//
//	    // Convert DTO List to Entity List
//	    List<CartCheckOutListEntity> checkoutList = new ArrayList<>();
//	    double subTotal = 0.0;
//
//	    for (CartCheckoutDto dto : cartCheckOutListDto.getCheckout()) {
//	        CartCheckOutListEntity item = new CartCheckOutListEntity();
//	        item.setDishName(dto.getDishName());
//	        item.setPrice(dto.getPrice());
//	        item.setQuantity(dto.getQuantity());
//	        item.setTotalPrice(dto.getTotalPrice());
//	        item.setDishImage(dto.getDishImage());
//	        item.setCheckout(entity);
//
//	        checkoutList.add(item);
//	        subTotal += dto.getTotalPrice();  // Calculate subtotal
//	    }
//
//	    entity.setCheckout(checkoutList);
//	    entity.setSubTotal(subTotal);
//
//	    // Platform fee (e.g., 2% of subtotal)
//	    double platformFee = subTotal * 0.02;
//	    entity.setPlatformFee(platformFee);
//
//	    // SGST and CGST Calculation (Assuming 9% each)
//	    double cgst = subTotal * 0.09;
//	    double sgst = subTotal * 0.09;
//	    entity.setCgst(cgst);
//	    entity.setSgst(sgst);
//
//	    // Discount Calculation (If applicable)
//	    double discountAmount = 0.0;
//	    if (cartCheckOutListDto.getCouponCode() != null && !cartCheckOutListDto.getCouponCode().isEmpty()) {
//	        Optional<Coupon> couponOpt = couponRepo.findByCouponCode(cartCheckOutListDto.getCouponCode());
//	        if (couponOpt.isPresent()) {
//	            Coupon coupon = couponOpt.get();
//	            discountAmount = subTotal * (coupon.getDiscount() / 100);
//	        } else {
//	            throw new ResourceNotFoundException("Coupon code is not valid.");
//	        }
//	    }
//	    entity.setDiscountAmount(discountAmount);
//	    // Grand Total Calculation
//	    double grandTotal = (subTotal + cgst + sgst + platformFee) - discountAmount;
//	    entity.setGrandTotal(grandTotal);
//
//	    // Save checkout entity
//	    Checkout savedEntity = checkoutRepo.save(entity);
//
//	    // Convert back to DTO
//	    CartCheckOutListDto savedDto = new CartCheckOutListDto();
//	    savedDto.setDate(savedEntity.getDate());
//	    savedDto.setLocation(savedEntity.getLocation());
//	    savedDto.setPincode(savedEntity.getPincode());
//	    savedDto.setService(savedEntity.getService());
//	    savedDto.setTime(savedEntity.getTime());
//
//	    // Convert saved entity list to DTO list
//	    List<CartCheckoutDto> savedCheckoutList = new ArrayList<>();
//	    for (CartCheckOutListEntity savedItem : savedEntity.getCheckout()) {
//	        CartCheckoutDto savedDtoItem = new CartCheckoutDto();
//	        savedDtoItem.setDishName(savedItem.getDishName());
//	        savedDtoItem.setPrice(savedItem.getPrice());
//	        savedDtoItem.setQuantity(savedItem.getQuantity());
//	        savedDtoItem.setTotalPrice(savedItem.getTotalPrice());
//	        savedDtoItem.setDishImage(savedItem.getDishImage());
//	        savedCheckoutList.add(savedDtoItem);
//	    }
//	    savedDto.setCheckout(savedCheckoutList);
//
//	    return savedDto;
//	}

	
	@Override
	public CartCheckOutListDto getCheckoutById(Long id) {
	    // Find the checkout entity for the given user
	    Checkout checkout = checkoutRepo.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("No checkout found for ID: " ));

	    // Convert entity to DTO
	    CartCheckOutListDto checkoutDto = new CartCheckOutListDto();
	    checkoutDto.setDate(checkout.getDate());
	    checkoutDto.setLocation(checkout.getLocation());
	    checkoutDto.setPincode(checkout.getPincode());
	    checkoutDto.setService(checkout.getService());
		checkoutDto.setTime(checkout.getTime());
	    checkoutDto.setUserId(checkout.getUserId());
	    checkoutDto.setId(checkout.getId());

	    // Convert item list
	    List<CartCheckoutDto> checkoutItems = checkout.getCheckout().stream().map(item -> {
	        CartCheckoutDto dto = new CartCheckoutDto();
	        dto.setDishName(item.getDishName());
	        dto.setPrice(item.getPrice());
	        dto.setQuantity(item.getQuantity());
	        dto.setTotalPrice(item.getTotalPrice());
	        dto.setDishImage(item.getDishImage());
	        return dto;
	    }).collect(Collectors.toList());

	    checkoutDto.setCheckout(checkoutItems);
	    return checkoutDto;
	}


}
