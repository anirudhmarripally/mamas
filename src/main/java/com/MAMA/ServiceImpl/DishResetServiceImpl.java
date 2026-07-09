package com.MAMA.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Dish;
import com.MAMA.Repo.DishRepo;

@Service

public class DishResetServiceImpl {

	@Autowired
	DishRepo dishRepo;

	@Scheduled(cron = "0 0 0 * * *") // Every midnight
	public void resetConsumedAndBalanceQuantities() {
		List<Dish> dishes = dishRepo.findAll();
		for (Dish dish : dishes) {
			dish.setConsumedQuantity(0L); // Reset consumed
			dish.setBalanceQuantity(dish.getStockQuantity()); // Reset balance = stock
			dishRepo.save(dish);
		}
	}

}

