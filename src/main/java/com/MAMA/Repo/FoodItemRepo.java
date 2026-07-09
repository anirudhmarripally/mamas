package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.FoodItem;

public interface FoodItemRepo extends JpaRepository<FoodItem, Long>{

}
