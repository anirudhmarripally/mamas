package com.MAMA.ServiceImpl;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Dish;
import com.MAMA.Models.Favourite;
import com.MAMA.Models.Offer;
import com.MAMA.Models.User;
import com.MAMA.Repo.DishRepo;
import com.MAMA.Repo.FavouriteRepo;
import com.MAMA.Repo.OfferRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.FavouriteService;
import com.Util.ResourceNotFoundException;

@Service
public class FavouriteServiceImpl implements FavouriteService {

	@Autowired
	UserRepo userRepo;

	@Autowired
	FavouriteRepo favoriteRepo;

	@Autowired
	DishRepo dishRepo;

	@Autowired
	OfferRepo offerRepo;

	@Override
	public Favourite addFavorite(Long userId, Long dishId) {
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User Not Found With The UserId: " + userId));

		Dish dish = this.dishRepo.findById(dishId)
				.orElseThrow(() -> new ResourceNotFoundException("Dish not Found By The Id: " + dishId));

		if (favoriteRepo.findByUserIdAndDishId(userId, dishId).isPresent()) {
			throw new IllegalArgumentException("Dish is already in favorites!");
		}

		Favourite favoriteItem = new Favourite();
		favoriteItem.setUserId(userId);
		favoriteItem.setDishId(dishId);
		favoriteItem.setDishName(dish.getDishName());
		favoriteItem.setDescription(dish.getDescription());
		favoriteItem.setDishImage(dish.getDishImage());
		favoriteItem.setPrice(dish.getPrice());

		favoriteRepo.save(favoriteItem);

		return favoriteItem;

	}

	/////////////// To Add The Final Price If There Any ////////////
//	@Override
//	public Favourite addFavorite(Long userId, Long dishId) {
//	    User user = userRepo.findById(userId)
//	            .orElseThrow(() -> new ResourceNotFoundException("User Not Found With The UserId: " + userId));
//
//	    Dish dish = dishRepo.findById(dishId)
//	            .orElseThrow(() -> new ResourceNotFoundException("Dish not Found By The Id: " + dishId));
//
//	    if (favoriteRepo.findByUserIdAndDishId(userId, dishId).isPresent()) {
//	        throw new IllegalArgumentException("Dish is already in favorites!");
//	    }
//
//	    // Fetch the offer for the dish if available
//	    Offer offer = offerRepo.findByDishId(dishId)
//	            .filter(o -> o.getEndDate().isAfter(LocalDateTime.now())) // Ensure the offer is valid
//	            .orElse(null);
//
//	    // Determine the final price (use finalPrice from Offer if available, else dish price)
//	    Double finalPrice = (offer != null && offer.getFinalPrice() != null) ? offer.getFinalPrice() : dish.getPrice();
//
//	    Favourite favoriteItem = new Favourite();
//	    favoriteItem.setUserId(userId);
//	    favoriteItem.setDishId(dishId);
//	    favoriteItem.setDishName(dish.getDishName());
//	    favoriteItem.setDescription(dish.getDescription());
//	    favoriteItem.setDishImage(dish.getDishImage());
//	    favoriteItem.setPrice(finalPrice); // Set final price (offer price or dish price)
//
//	    return favoriteRepo.save(favoriteItem);
//	}

//	@Override
//	public List<Favourite> getAll(Long userId) {
//		List<Favourite> list = this.favoriteRepo.findByUserId(userId);
//		return list;
//	}

	//////////////// To Get The Offer Price If There is Any ////////////
	@Override
	public List<Favourite> getAll(Long userId) {
		List<Favourite> list = favoriteRepo.findByUserId(userId);

		for (Favourite fav : list) {
			// Fetch the latest active offer for the dish
			Optional<Offer> optionalOffer = offerRepo.findByDishId(fav.getDishId()).stream()
					.filter(o -> o.getEndDate() == null || o.getEndDate().isAfter(LocalDateTime.now())) // Allow null
																										// endDate
					.max(Comparator.comparing(Offer::getEndDate, Comparator.nullsLast(Comparator.naturalOrder()))); // Get
																													// latest
																													// offer

			// If an active offer exists, update the price dynamically
			if (optionalOffer.isPresent()) {
				Offer offer = optionalOffer.get();
				if (offer.getFinalPrice() != null) {
					fav.setPrice(offer.getFinalPrice()); // Set final price from offer
				}
			}
		}

		return list;
	}

	@Override
	public Optional<Favourite> getById(Long favId) {
		Optional<Favourite> fav = this.favoriteRepo.findById(favId);
		return fav;
	}

	@Override
	public void deleteById(Long favId) {
		Optional<Favourite> fav = this.favoriteRepo.findById(favId);

		if (fav.isPresent()) {
			this.favoriteRepo.deleteById(favId);
		} else {
			throw new ResourceNotFoundException("Favourite Item Not Found With The Id: " + favId);
		}

	}

}
