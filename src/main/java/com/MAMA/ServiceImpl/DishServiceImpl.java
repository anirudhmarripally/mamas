package com.MAMA.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Dish;
import com.MAMA.Models.Offer;
import com.MAMA.Models.Vendor;
import com.MAMA.Paylods.CategoryListAddingDto;
import com.MAMA.Paylods.DishGetIdDto;
import com.MAMA.Paylods.MenuDtoEdit;
import com.MAMA.Paylods.MenuFilterDto;
import com.MAMA.Paylods.MenuStatusDto;
import com.MAMA.Paylods.NewMenuDto;
import com.MAMA.Paylods.StockDto;
//import com.MAMA.Repo.CategoriesRepo;
import com.MAMA.Repo.DishRepo;
import com.MAMA.Repo.OfferRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.DishService;
import com.Util.ResourceNotFoundException;

import jakarta.transaction.Transactional;

@Service
public class DishServiceImpl implements DishService {
	@Autowired
	DishRepo dishRepo;

	@Autowired
	OfferRepo offerRepo;

	@Autowired
	VendorRepo vendorRepo;
//	@Autowired
//	CategoriesRepo categoriesRepo;

	@Override
	public Dish saveDish(Dish dish) {
		if (dish.getStockQuantity() == null) {
			throw new IllegalArgumentException("Stock Quantity must not be null");
		}

		// ✅ Set balanceQuantity = stockQuantity
		dish.setBalanceQuantity(dish.getStockQuantity());

		// ✅ Set consumedQuantity = 0
		dish.setConsumedQuantity(0L);

//	    // ✅ Optional: Set stock to "In Stock"
//	    dish.setStock("In Stock");

		return dishRepo.save(dish);
	}

	@Override
	public Optional<Dish> getDishById(Long dishId) {
		Optional<Dish> dish = this.dishRepo.findById(dishId);
		if (dish.isPresent()) {
			return dish;
		} else {
			return Optional.empty();
		}
	}

	@Override
	@Transactional
//	@CacheEvict(value = "menuCache", allEntries = true)
	public boolean deleteDish(Long dishId) {
		Optional<Dish> optional = this.dishRepo.findById(dishId);
		if (optional.isPresent()) {
			dishRepo.deleteById(dishId);
			return true;
		} else {
			throw new ResourceNotFoundException("Dish Not Found By Id " + dishId);
		}

	}

	@Override
	@Transactional
//	@CacheEvict(value = "menuCache", allEntries = true)
	public MenuDtoEdit editDish(MenuDtoEdit menuDtoEdit, Long dishId) {
		Optional<Dish> optional = dishRepo.findById(dishId);
		if (optional.isPresent()) {
			Dish dish = optional.get();

//            if (menuDtoEdit.getTitle() != null) {
//                dish.setTitle(menuDtoEdit.getTitle());
//            }
			if (menuDtoEdit.getDishName() != null) {
				dish.setDishName(menuDtoEdit.getDishName());
			}
//            if (menuDtoEdit.getDescription() != null) {
//                dish.setDescription(menuDtoEdit.getDescription());
//            }
			if (menuDtoEdit.getPrice() != null) {
				dish.setPrice(menuDtoEdit.getPrice());
			}
//            if (menuDtoEdit.getDiscount() != null) {
//                dish.setDiscount(menuDtoEdit.getDiscount());
//            }
//            if (menuDtoEdit.getPriceAfterDiscount() != null) {
//                dish.setPriceAfterDiscount(menuDtoEdit.getPriceAfterDiscount());
//            }
			if (menuDtoEdit.getTag() != null) {
				dish.setTag(menuDtoEdit.getTag());
			}
			if (menuDtoEdit.getImage() != null) {
				dish.setDishImage(menuDtoEdit.getImage());
			}
			if (menuDtoEdit.getStockQuantity() != null) {
				dish.setStockQuantity(menuDtoEdit.getStockQuantity());
			}

			Dish updatedDish = dishRepo.save(dish);
			return convertToDto(updatedDish);
		} else {
			throw new ResourceNotFoundException("Dish is not found with Id: " + dishId);
		}
	}

	private MenuDtoEdit convertToDto(Dish dish) {
		MenuDtoEdit dto = new MenuDtoEdit();
//      dto.setTitle(dish.getTitle());
//      dto.setDescription(dish.getDescription());
//      dto.setDiscount(dish.getDiscount());
		dto.setImage(dish.getDishImage());
		dto.setPrice(dish.getPrice());
//      dto.setPriceAfterDiscount(dish.getPriceAfterDiscount());
		dto.setDishName(dish.getDishName());
		dto.setTag(dish.getTag());
		dto.setStockQuantity(dish.getStockQuantity());

		return dto;
	}

	@Override
	public Optional<DishGetIdDto> getLatestdishId() {
		Optional<Dish> latestDishOptional = dishRepo.findFirstByOrderByDishIdDesc();
		if (latestDishOptional.isPresent()) {
			Dish latestDish = latestDishOptional.get();
			DishGetIdDto dishIdDTO = new DishGetIdDto();
			dishIdDTO.setDishId(latestDish.getDishId());
			return Optional.of(dishIdDTO);
		} else {
			return Optional.empty();
		}
	}

	@Override
	public StockDto editStock(StockDto stockDto, Long dishId) {
		// Fetch the Dish entity by dishId
		Dish dish = dishRepo.findById(dishId).orElseThrow(() -> new RuntimeException("Dish not found"));

		// Update the stock field with the value from StockDto
		dish.setStock(stockDto.getStock());

		// Save the updated Dish entity
		Dish updatedDish = dishRepo.save(dish);

		// Prepare and return the updated StockDto
		StockDto updatedStockDto = new StockDto();
		updatedStockDto.setStock(updatedDish.getStock());

		return updatedStockDto;
	}
    public List<Dish> getAllDishes() {
        return dishRepo.findAll();
    }
//	-----------------------------FOR MOBILE APPLICATION-------------------------------
//	@Override
//	 @Cacheable("dishes")
//	public List<Dish> getByPage(Long page) {
//		List<Dish> list = this.dishRepo.findByPage(page);
//		return list;
//	}
//
//	@Override
//	public List<NewMenuDto> getAllMenu(Long page) {
//	    List<Dish> menus = dishRepo.findAllByPage(page);
//	    return menus.stream()
//	                .map(this::convertToDto1)
//	                .collect(Collectors.toList());
//	}
//
//	private NewMenuDto convertToDto1(Dish dish) {
//	    NewMenuDto menuDto = new NewMenuDto();
//
//	    // Manually map fields from Dish to NewMenuDto
//	    menuDto.setDishId(dish.getDishId());
////	    menuDto.setPage(dish.getPage());
//	    menuDto.setPrice(dish.getPrice());
//	    menuDto.setSubCategory(dish.getSubCategory());
//	    menuDto.setTag(dish.getTag());
//	    menuDto.setStock(dish.getStock());
//	    menuDto.setImage(dish.getImage());
//	    menuDto.setCategoryId(dish.getCategories().getCategoryId());
//	    menuDto.setCategoryName(dish.getCategories().getCategoryName());
//
//	    return menuDto;
//	}

	@Override
	@Transactional
//	@Cacheable(value = "menuCache", key = "#page")
	public List<NewMenuDto> getMenu(Long page) {
		int pageSize = 20; // Number of items per page
		Pageable pageable = PageRequest.of(page.intValue() - 1, pageSize);

		Page<Dish> menuPage = dishRepo.findAll(pageable);

		return menuPage.getContent().stream().map(this::convertToNewMenuDto).collect(Collectors.toList());
	}

	private NewMenuDto convertToNewMenuDto(Dish dish) {
		NewMenuDto menuDto = new NewMenuDto();
		menuDto.setDishId(dish.getDishId());
		menuDto.setPrice(dish.getPrice());
		menuDto.setSubCategory(dish.getDishName());
		menuDto.setTag(dish.getTag());
		menuDto.setStock(dish.getStock());
		menuDto.setImage(dish.getDishImage());

//	        // Lazy load image
//	        if (dish.getImage() != null) {
//	            menuDto.setImage(dish.getImage()); 
//	        }

//	        menuDto.setCategoryId(dish.getCategories().getCategoryId());
//	        menuDto.setCategoryName(dish.getCategories().getCategoryName());

		return menuDto;
	}

	@Override
	public List<MenuFilterDto> getAll(Long categoryId) {
		List<Dish> filteredmenu = this.dishRepo.findAllByCategoryId(categoryId);

		return filteredmenu.stream().map(this::convertToMenuFilterDto).collect(Collectors.toList());

	}

	private MenuFilterDto convertToMenuFilterDto(Dish dish) {
		MenuFilterDto filterDto = new MenuFilterDto();

		// Manually map fields from Dish to NewMenuDto
		filterDto.setDishId(dish.getDishId());
		filterDto.setPrice(dish.getPrice());
		filterDto.setSubCategory(dish.getDishName());
		filterDto.setTag(dish.getTag());
		filterDto.setStock(dish.getStock());
		filterDto.setImage(dish.getDishImage());

		return filterDto;
	}

	@Override
	public List<Dish> getByParentId(Long parentId) {
		List<Dish> list = this.dishRepo.findByParentId(parentId);

		if (list == null || list.isEmpty()) {
			throw new ResourceNotFoundException("No dishes found for parentId: " + parentId);
		}

		return list;
	}

	//////// Without Offer Price////////
//		@Override
//		public List<Dish> getAll() {
//			try {
//		    List<Dish> dish = this.dishRepo.findAll();
//		    if (dish == null) {
//	            return new ArrayList<>();
//		    }
//		    return dish;
//			 } catch (Exception e) {
//			        System.err.println("An error occurred while fetching all Dishes: " + e.getMessage());
//			        e.printStackTrace();
//			        throw new RuntimeException("Unable to fetch dishess at the moment, please try again later.");
//			    }
//			
//		}

	@Override
	public List<Dish> getAll() {
		List<Dish> dishes = dishRepo.findAll();

		for (Dish dish : dishes) {
			Optional<Offer> offerOpt = offerRepo.findByDishId(dish.getDishId());

			if (offerOpt.isPresent()) {
				Offer offer = offerOpt.get();
				dish.setEffectivePrice(offer.getFinalPrice()); // Set final price from offer
			} else {
				dish.setEffectivePrice(dish.getPrice()); // Use original price
			}
		}
		return dishes;
	}

	@Override
	public MenuStatusDto editStatus(MenuStatusDto menuStatusDto, Long dishId) {
		Optional<Dish> opt = this.dishRepo.findById(dishId);
		if (opt.isPresent()) {
			Dish dish = opt.get();

			if (menuStatusDto.getMenuStatus() != null) {
				dish.setMenuStatus(menuStatusDto.getMenuStatus());
			}
			Dish updatedDish = dishRepo.save(dish);
			return convertToDto2(updatedDish);
		} else {
			throw new ResourceNotFoundException("Dish is not found with Id: " + dishId);
		}

	}

	private MenuStatusDto convertToDto2(Dish updatedDish) {
		MenuStatusDto dto = new MenuStatusDto();

		dto.setMenuStatus(updatedDish.getMenuStatus());

		return dto;
	}

	@Override
	public List<CategoryListAddingDto> addCategories(List<CategoryListAddingDto> categoriesDtoList) {
		List<Dish> categoriesToSave = new ArrayList<>();

		for (CategoryListAddingDto dto : categoriesDtoList) {
			// Check if dish with the same name already exists
			boolean exists = dishRepo.existsByDishNameIgnoreCase(dto.getDishName());
			if (!exists) {
				categoriesToSave.add(mapToEntity(dto));
			}
		}

		List<Dish> savedCategories = dishRepo.saveAll(categoriesToSave);

		return savedCategories.stream().map(this::mapToDto).collect(Collectors.toList());
	}

	private Dish mapToEntity(CategoryListAddingDto dto) {
		Dish category = new Dish();
		category.setDishName(dto.getDishName());
		category.setDishId(dto.getDishId());
		category.setParentId(dto.getParentId());
		return category;
	}

	private CategoryListAddingDto mapToDto(Dish category) {
		CategoryListAddingDto dto = new CategoryListAddingDto();
		dto.setDishId(category.getDishId());
		dto.setDishName(category.getDishName());
		dto.setParentId(category.getParentId());
		return dto;
	}

	@Override
	public Dish addDish(Long vendorId,Dish dish) {
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
		
		if (dish.getStockQuantity() == null) {
			throw new IllegalArgumentException("Stock Quantity must not be null");
		}

		// ✅ Set balanceQuantity = stockQuantity
		dish.setBalanceQuantity(dish.getStockQuantity());

		// ✅ Set consumedQuantity = 0
		dish.setConsumedQuantity(0L);

//	    // ✅ Optional: Set stock to "In Stock"
//	    dish.setStock("In Stock");

		dish.setVendor(vendor);
		return dishRepo.save(dish);
	}

	@Override
	public List<Dish> getDishesByVendorId(Long vendorId) {
//		Dish dish = new Dish();
//		dish.getVendor();
        return dishRepo.findDishByVendorVendorId(vendorId);
    }
}

//@Override
//public List<MenuDto> getAll() {
//    List<MenuDto> menuDtos = new ArrayList<>();
//    try {
//        List<Dish> dishes = dishRepo.findAll();
//        System.out.println("Dishes fetched from database: " + dishes.size());
//
//        menuDtos = dishes.stream()
//                         .map(this::convertToDto)
//                         .collect(Collectors.toList());
//    } catch (Exception e) {
//        // Log the exception for debugging purposes
//        System.err.println("Error fetching dishes from database: " + e.getMessage());
//        e.printStackTrace();
//    }
//    return menuDtos;
//}
//
//private MenuDto convertToDto(Dish dish) {
//    MenuDto menuDto = new MenuDto();
//    menuDto.setTitle(dish.getTitle());
//    menuDto.setDescription(dish.getDescription());
//    menuDto.setPrice(dish.getPrice());
//    menuDto.setDiscount(dish.getDiscount());
//    menuDto.setPriceAfterDiscount(dish.getPriceAfterDiscount());
//    menuDto.setSubCategory(dish.getSubCategory());
//    menuDto.setUnit(dish.getUnit());
//    menuDto.setImage(dish.getImage());
//    menuDto.setCategories(dish.getCategories());
//    return menuDto;
//}
