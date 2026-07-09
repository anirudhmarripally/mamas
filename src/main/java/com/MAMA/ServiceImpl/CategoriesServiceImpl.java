//package com.MAMA.ServiceImpl;
//
//import java.util.List;
//import java.util.Optional;
//
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.cache.annotation.CacheEvict;
//import org.springframework.stereotype.Service;
//
//import com.MAMA.Models.Categories;
//import com.MAMA.Models.Dish;
//import com.MAMA.Paylods.CategoryEditDto;
//import com.MAMA.Paylods.NewCategoryNewDish;
//import com.MAMA.Repo.CategoriesRepo;
//import com.MAMA.Repo.DishRepo;
//import com.MAMA.Service.CategoriesService;
//import com.Util.ResourceNotFoundException;
//
//import jakarta.transaction.Transactional;
//
//@Service
//
//public class CategoriesServiceImpl implements CategoriesService {
//	
//	
//	private static final Logger logger = LoggerFactory.getLogger(DishServiceImpl.class);
//	@Autowired
//	CategoriesRepo categoriesRepo;
//	
//	@Autowired
//	DishRepo dishRepo;
//	
//	@Override
//	public Categories addCategory(Categories categories) {
//	return categoriesRepo.save(categories);
//
//  }
//	
////	@Override
////	@Transactional
////	@CacheEvict(value = "menuCache", allEntries = true)
////	public Dish addDishToCategories(Long categoryId, Dish dish) {
////	    Categories category = categoriesRepo.findById(categoryId)
////	            .orElseThrow(() -> new RuntimeException("Category not found"));
////
////	    dish.setCategories(category);
////	    
////	    Dish savedDish = dishRepo.save(dish);
////	    
//////	    Long page = (savedDish.getDishId() - 1) / 6 + 1;
//////	   
//////	    savedDish.setPage(page);
////	   
////	    
////	    // Explicitly save the updated dish
////	    dishRepo.save(savedDish);
////	    return savedDish;
////	}
////	
//
//
//	
////	---------------------------TO CHANGE JPEG IMAGE TO WEBP IMAGE---------------------
//	
////	@Override
////    @Transactional
////    public Dish addDishToCategories(Long categoryId, Dish dish) {
////        logger.info("Attempting to add dish to category with ID: {}", categoryId);
////
////        // Retrieve the category by ID
////        Categories category = categoriesRepo.findById(categoryId)
////                .orElseThrow(() -> new RuntimeException("Category not found"));
////
////        // Associate the category with the dish
////        dish.setCategories(category);
////
////        // Decode the Base64 string to byte array
////        byte[] jpegData;
////        try {
////            jpegData = Base64.getDecoder().decode(dish.getImageBase64());
////        } catch (IllegalArgumentException e) {
////            logger.error("Failed to decode Base64 image string", e);
////            throw new RuntimeException("Failed to decode Base64 image string", e);
////        }
////
////        try {
////            // Convert the JPEG image to WebP format
////            byte[] webpImage = convertJpegToWebP(jpegData);
////            // Set the WebP image on the dish entity
////            dish.setImage(webpImage);
////        } catch (IOException e) {
////            logger.error("Failed to convert image to WebP format", e);
////            throw new RuntimeException("Failed to convert image to WebP format", e);
////        }
////
////        // Save and return the dish
////        Dish savedDish = dishRepo.save(dish);
////        logger.info("Dish successfully added to category with ID: {}", categoryId);
////        return savedDish;
////    }
////
////    private byte[] convertJpegToWebP(byte[] jpegData) throws IOException {
////        logger.debug("Starting JPEG to WebP conversion");
////        try (ByteArrayInputStream inputStream = new ByteArrayInputStream(jpegData);
////             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
////
////            // Read the input JPEG image
////            BufferedImage bufferedImage = ImageIO.read(inputStream);
////            if (bufferedImage == null) {
////                throw new IOException("Failed to read image from input stream.");
////            }
////
////            // Find WebP image writer
////            Iterator<ImageWriter> writers = ImageIO.getImageWritersByFormatName("webp");
////            if (!writers.hasNext()) {
////                throw new IOException("No WebP ImageWriter available.");
////            }
////
////            ImageWriter writer = writers.next();
////            try (ImageOutputStream imageOutputStream = ImageIO.createImageOutputStream(outputStream)) {
////                writer.setOutput(imageOutputStream);
////
////                // Set WebP compression parameters
////                ImageWriteParam params = writer.getDefaultWriteParam();
////                params.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
////                params.setCompressionQuality(0.8f); // Adjust the compression quality as needed
////
////                // Write the WebP image
////                writer.write(null, new IIOImage(bufferedImage, null, null), params);
////
////                // Return the WebP image as a byte array
////                logger.debug("JPEG to WebP conversion completed successfully");
////                return outputStream.toByteArray();
////            } finally {
////                writer.dispose(); // Clean up the writer resources
////            }
////        } catch (IOException e) {
////            logger.error("Error occurred during JPEG to WebP conversion", e);
////            throw e;
////        }
////    }
//
//
//
//	
//	 @Override
//	    @Transactional
//	    public Dish addDishWithNewCategory(NewCategoryNewDish newCategoryNewDish) {
//	        try {
//	            // Check if the category already exists
//	            Categories existingCategory = categoriesRepo.findByCategoryName(newCategoryNewDish.getCategoryName());
//	            Categories category;
//
//	            if (existingCategory != null) {
//	                category = existingCategory;
////	                logger.info("Using existing category: {}", existingCategory.getCategoryName());
//	            } else {
//	                // Create and save the new category
//	                category = new Categories();
//	                category.setCategoryName(newCategoryNewDish.getCategoryName());
//	                category = categoriesRepo.save(category);
////	                logger.info("Created new category: {}", category.getCategoryName());
//	            }
//
//	            // Create the new dish and set its properties
//	            Dish dish = new Dish();
//	            dish.setTitle(newCategoryNewDish.getTitle());
//	            dish.setDescription(newCategoryNewDish.getDescription());
//	            dish.setPrice(newCategoryNewDish.getPrice());
//	            dish.setDiscount(newCategoryNewDish.getDiscount());
//	            dish.setPriceAfterDiscount(newCategoryNewDish.getPriceAfterDiscount());
//	            dish.setSubCategory(newCategoryNewDish.getSubCategory());
//	            dish.setImage(newCategoryNewDish.getImage());
//	            dish.setUnit(newCategoryNewDish.getUnit());
//
//	            dish.setCategories(category);
//
//	            Dish savedDish = dishRepo.save(dish);
////	            logger.info("Saved new dish with title: {}", savedDish.getTitle());
//
//	            return savedDish;
//	        } catch (Exception e) {
////	            logger.error("Error occurred while adding dish with new category", e);
//	            throw new RuntimeException("Error occurred while adding dish with new category", e);
//	        }
//	    }
//
//	
//
////	@Override
////	@Transactional
////	public Dish addDishWithNewCategory(NewCategoryNewDish newCategoryNewDish) {
////		// Create and save the new category
////		Categories category = new Categories();
////		category.setCategoryName(newCategoryNewDish.getCategoryName());
////		Categories savedCategory = categoriesRepo.save(category);
////
////		// Create the new dish and set its properties
////		Dish dish = new Dish();
//////	        dish.setTitle(newCategoryNewDish.getTitle());
//////	        dish.setDescription(newCategoryNewDish.getDescription());
////		dish.setPrice(newCategoryNewDish.getPrice());
//////	        dish.setDiscount(newCategoryNewDish.getDiscount());
//////	        dish.setPriceAfterDiscount(newCategoryNewDish.getPriceAfterDiscount());
////		dish.setSubCategory(newCategoryNewDish.getSubCategory());
////		dish.setImage(newCategoryNewDish.getImage());
//////	        dish.setUnit(newCategoryNewDish.getUnit());
////
////		dish.setCategories(savedCategory);
////
////		return dishRepo.save(dish);
////	}
//
//	@Override
//	public List<Categories> getAll() {
//		return categoriesRepo.findAll();
//	}
//
//	@Override
//	public boolean deleteCategory(Long categoryId) {
//		Optional<Categories> categories = this.categoriesRepo.findById(categoryId);
//		if (categories.isPresent()) {
//		categoriesRepo.deleteById(categoryId);
//		return true;
//		}
//		else {
//			throw new ResourceNotFoundException("Category Not Found By Id " + categoryId);
//		}
//
//	}
//
//	@Override
//	public CategoryEditDto editCategory(CategoryEditDto categoryEditDto, Long categoryId) {
//		Optional<Categories> categories = this.categoriesRepo.findById(categoryId);
//		if (categories.isPresent()) {
//			Categories category = categories.get();
//			
//			 if (categoryEditDto.getCategoryName() != null) {
//				 category.setCategoryName(categoryEditDto.getCategoryName());
//	            }
//			 if (categoryEditDto.getTag() != null) {
//				 category.setTag(categoryEditDto.getTag());
//			 }
//			 
//			 if (categoryEditDto.getImage() != null) {
//				 category.setImage(categoryEditDto.getImage());
//			 }
//			 
//			 Categories updatedCategories = categoriesRepo.save(category);
//			 return convertToDto(updatedCategories);
//		}
//		else {
//			throw new ResourceNotFoundException ("Category Is Not Found With Id: " + categoryId);
//		}
//	}
//
//	private CategoryEditDto convertToDto(Categories updatedCategories) {
//		CategoryEditDto dto = new CategoryEditDto();
//		
//		dto.setCategoryName(updatedCategories.getCategoryName());
//		dto.setImage(updatedCategories.getImage());
//		dto.setTag(updatedCategories.getTag());
//		return dto;
//	}
//
//		 @Override
//		    public CategoryEditDto getById(Long categoryId) {
//		        Categories category = categoriesRepo.findById(categoryId)
//		                .orElseThrow(() -> new RuntimeException("Category not found with ID: " + categoryId));
//		        return convertToDto(category);
//		    }
//}
