package com.MAMA.ServiceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Orders;
import com.MAMA.Models.RazorPayEntity;
import com.MAMA.Repo.OrdersRepo;
import com.MAMA.Repo.RazorPayRepo;
import com.MAMA.Service.RazorPayService;

@Service
public class RazorPayServiceImpl implements RazorPayService {
	@Autowired
	RazorPayRepo razorPayRepo;
	@Autowired
	OrdersRepo orderRepo;
	@Override
	public RazorPayEntity saveEntity(RazorPayEntity razorPayEntity) {
		Optional<Orders> order = orderRepo.findById(razorPayEntity.getOrderId());
		if (order.isPresent()) {
			return razorPayRepo.save(razorPayEntity);
		} else {
			throw new IllegalArgumentException("Order ID not found in Orders table");
		}
	}
}

