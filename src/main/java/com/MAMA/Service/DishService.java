package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Dish;
import com.MAMA.Paylods.CategoryListAddingDto;
import com.MAMA.Paylods.DishGetIdDto;
import com.MAMA.Paylods.MenuDtoEdit;
import com.MAMA.Paylods.MenuFilterDto;
import com.MAMA.Paylods.MenuStatusDto;
import com.MAMA.Paylods.NewMenuDto;
import com.MAMA.Paylods.StockDto;

public interface DishService {

//	Dish addDishToCategories(Long catyegoryId, Dish dish);

//	NewCategoryNewDish addDishWithNewCategory(NewCategoryNewDish newCategoryNewDish);

//	List<MenuDto> getAll();

	Dish saveDish(Dish dish);

	Optional<Dish> getDishById(Long dishId);

	boolean deleteDish(Long dishId);

	MenuDtoEdit editDish(MenuDtoEdit menuDtoEdit, Long dishId);

	Optional<DishGetIdDto> getLatestdishId();

	StockDto editStock(StockDto stockDto, Long dishId);

//	List<Dish> getByPage(Long page);
//	
//	List<NewMenuDto> getAllMenu(Long page);

	List<NewMenuDto> getMenu(Long page);

	List<MenuFilterDto> getAll(Long categoryId);

	////////// New Services////////

	List<Dish> getByParentId(Long parentId);

	List<Dish> getAll();

	MenuStatusDto editStatus(MenuStatusDto menuStatusDto, Long dishId);
	
	 List<CategoryListAddingDto> addCategories(List<CategoryListAddingDto> categoriesDtoList);

	Dish addDish(Long vendorId, Dish dish);

	List<Dish> getDishesByVendorId(Long vendorId);

	List<Dish> getAllDishes();

}
