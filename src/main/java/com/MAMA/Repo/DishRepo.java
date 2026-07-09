package com.MAMA.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.Dish;
import com.MAMA.Models.Orders;
import com.MAMA.Models.User;
import com.MAMA.Paylods.NewCategoryNewDish;
import org.springframework.data.jpa.repository.Query;

public interface DishRepo extends JpaRepository<Dish, Long> {

	NewCategoryNewDish save(NewCategoryNewDish dish);

	List<Dish> findByParentId(Long parentId);

//	List<Dish> findAll();

	Optional<Dish> findFirstByOrderByDishIdDesc();

//	List<Dish> findByPage(Long page);

//	List<Dish> findAllByPage(Long page);

	Page<Dish> findAll(Pageable pageable);

//	 @Query(value = "SELECT * FROM dishes d WHERE d.dish_id IN (SELECT MIN(d2.dish_id) FROM dishes d2 GROUP BY d2.category_id)", nativeQuery = true)
//	 List<Dish> findOneDishPerCategory();

//	 @Query(value = "SELECT * FROM dishes d WHERE d.category_id NOT IN :categoryIds", nativeQuery = true)
//	 Page<Dish> findAllExcludingCategories(@Param("categoryIds") List<Long> categoryIds, Pageable pageable);

	@Query(value = "SELECT * FROM Dishes d WHERE d.category_id = :categoryId", nativeQuery = true)
	List<Dish> findAllByCategoryId(Long categoryId);

	Optional<Dish> findByDishName(String dishName);
	
	boolean existsByDishNameIgnoreCase(String dishName);

	List<Dish> findDishByVendorVendorId(Long vendorId);

	Optional<Dish> findByDishNameAndVendor_VendorId(String dishName, Long vendorId);

//	Dish findDishByVendorId(Long vendorId);


}
