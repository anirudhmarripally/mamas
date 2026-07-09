package com.MAMA.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Dish;
import com.MAMA.Paylods.CategoryListAddingDto;
import com.MAMA.Paylods.DishGetIdDto;
import com.MAMA.Paylods.MenuDtoEdit;
import com.MAMA.Paylods.MenuFilterDto;
import com.MAMA.Paylods.MenuStatusDto;
import com.MAMA.Paylods.NewMenuDto;
import com.MAMA.Paylods.StockDto;
import com.MAMA.Service.DishService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/dish")

public class DishController {

	private static final String UPLOAD_DIR = "C:/uploads/dishes/";

	@Autowired
	DishService dishService;

	@PostMapping("/add/{vendorId}")
	public ResponseEntity<?> addDish(@PathVariable Long vendorId,@RequestBody Dish dish){
		try {
			Dish savedDish = dishService.addDish(vendorId,dish);
			return new ResponseEntity<>(savedDish, HttpStatus.CREATED);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>("An error occurred while saving the dish.", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping("/get/{dishId}")
	public ResponseEntity<?> getDishById(@PathVariable Long dishId) {
		Optional<Dish> optional = this.dishService.getDishById(dishId);
		if (optional.isPresent()) {
			return new ResponseEntity<>(optional.get(), HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Dish not found with the id" + dishId, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/{dishId}")
	public ResponseEntity<String> deleteDish(@PathVariable Long dishId) {
		try {
			boolean isDeleted = dishService.deleteDish(dishId);

			if (isDeleted) {
				String message = "Dish with id: " + dishId + " deleted successfully.";
				return new ResponseEntity<>(message, HttpStatus.OK);
			} else {
				String message = "Dish not found with id: " + dishId;
				return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
			}
		} catch (ResourceNotFoundException e) {
			String message = "Dish not found with id: " + dishId;
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			String message = "An error occurred while deleting the dish.";
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/getbyvendor/{vendorId}")
	public ResponseEntity<?> getDishesByVendorId(@PathVariable Long vendorId){
		List<Dish> dish = dishService.getDishesByVendorId(vendorId);
		return ResponseEntity.ok(dish);
	}

	@PutMapping("/edit/{dishId}")
	public ResponseEntity<String> editDish(@RequestBody MenuDtoEdit menuDtoEdit, @PathVariable Long dishId) {
		try {
			dishService.editDish(menuDtoEdit, dishId);
			String message = "Dish edited successfully with id: " + dishId;
			return new ResponseEntity<>(message, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			String message = "Dish not found with the id: " + dishId;
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
//
	@GetMapping("/latestid")
	public ResponseEntity<?> getLatestDishId() {
		Optional<DishGetIdDto> dishIdDtoOptional = dishService.getLatestdishId();
		if (dishIdDtoOptional.isPresent()) {
			return new ResponseEntity<>(dishIdDtoOptional.get(), HttpStatus.OK);
		} else {
			String Message = "No Dish Found In Database";
			return new ResponseEntity<>(Message, HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping("/stock/{dishId}")
	public ResponseEntity<StockDto> editStock(@RequestBody StockDto stockDto, @PathVariable Long dishId) {
		StockDto updatedStockDto = dishService.editStock(stockDto, dishId);
		return ResponseEntity.ok(updatedStockDto);
	}
	
    @GetMapping
    public ResponseEntity<List<Dish>> getAllDishes() {
        List<Dish> dishes = dishService.getAllDishes();
        return ResponseEntity.ok(dishes);
    }
//	 -------------------------------FOR MOBILE APPLICATION------------------------
//	 @GetMapping("/getbypage/{page}")
//	     public ResponseEntity<?> getByPage(@PathVariable Long page) {
//		 List<Dish> list = this.dishService.getByPage(page);
//		 
//		 if(list == null) {
//			 return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
//		 } else {
//			 return new ResponseEntity<>(list, HttpStatus.OK);
//		 }
//	 }

//	 -----------------TO GET ALL MENU LIST ONLY SELECTED FIELDS IN RESPONSE----------------

//	 @GetMapping("/alldishes/{page}")
//	 public ResponseEntity<?> getAllMenus(@PathVariable Long page) {
//	     try {
//	         List<NewMenuDto> menuList = dishService.getAllMenu(page);
//	         return ResponseEntity.ok(menuList);
//	     } catch (Exception e) {
//	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//	                              .body("An error occurred while fetching the menu list.");
//	     }
//	 }

	@GetMapping("/alldishes/{page}")
	public ResponseEntity<?> getMenu(@PathVariable("page") Long page) {
		try {
			List<NewMenuDto> menuItems = dishService.getMenu(page);
			return new ResponseEntity<>(menuItems, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();

			return new ResponseEntity<>("An error occurred while fetching the menu items.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/list/{categoryId}")
	public ResponseEntity<?> getAll(@PathVariable Long categoryId) {
		try {
			List<MenuFilterDto> menu = dishService.getAll(categoryId);

			return new ResponseEntity<>(menu, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();

			return new ResponseEntity<>("An Error Occured While Fetching The Menu Items.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getall")
	public ResponseEntity<List<Dish>> getAll() {
		try {
			List<Dish> menuDtos = dishService.getAll();
			if (menuDtos == null) {
				return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NO_CONTENT);

			} else {
				return new ResponseEntity<>(menuDtos, HttpStatus.OK); // Return 200 OK with the list of MenuDto
			}
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getbyparentId/{parentId}")
	public ResponseEntity<?> getByParentId(@PathVariable Long parentId) {
		try {
			List<Dish> list = this.dishService.getByParentId(parentId);

			if (list == null || list.isEmpty()) {
				throw new ResourceNotFoundException("No dishes found for parentId: " + parentId);
			}

			return new ResponseEntity<>(list, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>("An error occurred while fetching dishes.", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

//	@PostMapping("/save")
//	public ResponseEntity<?> createDish(@RequestBody Dish dish) {
//		try {
//			Dish savedDish = dishService.saveDish(dish);
//			return new ResponseEntity<>(savedDish, HttpStatus.CREATED);
//		} catch (Exception e) {
//			e.printStackTrace();
//			return new ResponseEntity<>("An error occurred while saving the dish.", HttpStatus.INTERNAL_SERVER_ERROR);
//		}
//	}
//
	@PutMapping("/editmenu/{dishId}")
	public ResponseEntity<?> edit(@RequestBody MenuStatusDto menuStatusDto, @PathVariable Long dishId) {
		MenuStatusDto dto = this.dishService.editStatus(menuStatusDto, dishId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@PostMapping("/addcategories")
	public ResponseEntity<List<CategoryListAddingDto>> addCategories(
			@RequestBody List<CategoryListAddingDto> categories) {
		List<CategoryListAddingDto> savedCategories = dishService.addCategories(categories);
		return new ResponseEntity<>(savedCategories, HttpStatus.CREATED);
	}


}
