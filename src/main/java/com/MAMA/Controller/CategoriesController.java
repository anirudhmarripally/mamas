//package com.MAMA.Controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.MAMA.Models.Categories;
//import com.MAMA.Models.Dish;
//import com.MAMA.Paylods.CategoryEditDto;
//import com.MAMA.Paylods.NewCategoryNewDish;
//import com.MAMA.Service.CategoriesService;
//import com.MAMA.Service.DishService;
//import com.Util.ResourceNotFoundException;
//
//@CrossOrigin(origins = "*")
//@RestController
//@RequestMapping("/categories")
//
//public class CategoriesController {
//	
//	@Autowired
//	CategoriesService categoriesService;
//	
//	@Autowired
//	DishService dishService;
//	
//	@PostMapping("/addcategory")
//	public ResponseEntity<Categories> addCategory(@RequestBody Categories categories) {
//		Categories newCategory = categoriesService.addCategory(categories);
//        return new ResponseEntity<>(newCategory, HttpStatus.CREATED);
//	}
//	 @PostMapping("/{categoryId}/addDish")
//	    public ResponseEntity<Dish> addDishToCategory(@PathVariable Long categoryId, @RequestBody Dish dish) {
//	        try {
//	            Dish newDish = categoriesService.addDishToCategories(categoryId, dish);
//	            return new ResponseEntity<>(newDish, HttpStatus.CREATED);
//	        } catch (Exception e) {
//	            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//	        }
//	    }
//	
//
//	 
////	  @PostMapping("/addCategoryAndDish")
////	    public ResponseEntity<Dish> addDishWithNewCategory(@RequestBody NewCategoryNewDish newCategoryNewDish) {
////	        try {
////	            Dish newDish = categoriesService.addDishWithNewCategory(newCategoryNewDish);
////	            return new ResponseEntity<>(newDish, HttpStatus.CREATED);
////	        } catch (RuntimeException e) {
//////	            logger.error("Error while adding category and dish", e);
////	            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
////	        }
////	    }
//	 
//	 
//	 @PostMapping("/addCategoryAndDish")
//	 public ResponseEntity<?> addDishWithNewCategory(@RequestBody NewCategoryNewDish newCategoryNewDish) {
//	     try {
//	         Dish newDish = categoriesService.addDishWithNewCategory(newCategoryNewDish);
//	         return new ResponseEntity<>(newDish, HttpStatus.CREATED);
//	     } catch (Exception e) {
//	         String errorMessage = "Failed to add dish with new category: " + e.getMessage();
//	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
//	     }
//	 }
//
//
//	    
//	    @GetMapping("/getall")
//	    public ResponseEntity<List<Categories>> getAll() {
//	    	List<Categories> categoryList = this.categoriesService.getAll();
//	    	return new ResponseEntity<>(categoryList, HttpStatus.OK);
//	    	
//	    }
//	    
//	    @DeleteMapping("/delete/{categoryId}")
//	    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId) {
//	        try {
//	            boolean isDeleted = this.categoriesService.deleteCategory(categoryId);
//	            if (isDeleted) {
//	                String message = "Category with Id: " + categoryId + " is Deleted Successfully";
//	                return new ResponseEntity<>(message, HttpStatus.OK);
//	            } else {
//	                String message = "Failed to delete category with Id: " + categoryId;
//	                return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
//	            }
//	        } catch (ResourceNotFoundException e) {
//	            String message = "Category with Id: " + categoryId + " not found";
//	            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
//	        } catch (Exception e) {
//	            String message = "An unexpected error occurred while deleting category with Id: " + categoryId;
//	            return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
//	        }
//	    }
//	    
//	    @PutMapping("/edit/{categoryId}")
//	    public ResponseEntity<String> editCategory(@RequestBody CategoryEditDto categoryEditDto, @PathVariable Long categoryId) {
//	    	try {
//	    	categoriesService.editCategory(categoryEditDto, categoryId);
//	    	String message = ("Category With Id: " + categoryId + " is Edited Succssfully");
//	    	return new ResponseEntity<> (message, HttpStatus.OK);
//	    	} catch (ResourceNotFoundException e) {
//	    		String message = ("Category With Id: " + categoryId + " is Not Found");
//	    		return new ResponseEntity<> (message, HttpStatus.NOT_FOUND);
//	    	} catch (Exception e) {
//	    		return new ResponseEntity<> (HttpStatus.INTERNAL_SERVER_ERROR);
//	    	}
//	    	
//	    }
//	    
//	    
//	    
//	    
//	    @GetMapping("/{categoryId}")
//	    public ResponseEntity<CategoryEditDto> getCategoryById(@PathVariable Long categoryId) {
//	        try {
//	            CategoryEditDto categoryDto = categoriesService.getById(categoryId);
//	            return ResponseEntity.ok(categoryDto);
//	        } catch (RuntimeException e) {
//	            // Handle the exception (e.g., category not found)
//	            return ResponseEntity.notFound().build();
//	        }
//	    }
//	    
////	    -------------To Delete The Category With All Sub-Categories Associated With It-----------------
//	    
////	    @DeleteMapping("/delete/{categoryId}")
////	    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId) {
////	        try {
////	            long associatedDishesCount = dishRepo.countByCategoryId(categoryId);
////	            if (associatedDishesCount > 0) {
////	                String message = "Category with Id: " + categoryId + " cannot be deleted as it is associated with existing dishes";
////	                return new ResponseEntity<>(message, HttpStatus.CONFLICT);
////	            }
////	            
////	            boolean isDeleted = this.categoriesService.deleteCategory(categoryId);
////	            if (isDeleted) {
////	                String message = "Category with Id: " + categoryId + " is Deleted Successfully";
////	                return new ResponseEntity<>(message, HttpStatus.OK);
////	            } else {
////	                String message = "Failed to delete category with Id: " + categoryId;
////	                return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
////	            }
////	        } catch (ResourceNotFoundException e) {
////	            String message = "Category with Id: " + categoryId + " not found";
////	            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
////	        } catch (Exception e) {
////	            String message = "An unexpected error occurred while deleting category with Id: " + categoryId;
////	            return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
////	        }
////	    }
//
//
//}
