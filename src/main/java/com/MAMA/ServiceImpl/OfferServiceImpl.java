package com.MAMA.ServiceImpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Dish;
import com.MAMA.Models.Offer;
import com.MAMA.Repo.DishRepo;
import com.MAMA.Repo.OfferRepo;
import com.MAMA.Service.OfferService;
import com.Util.ResourceNotFoundException;

@Service
public class OfferServiceImpl implements OfferService {

	@Autowired
	OfferRepo offerRepo;

	@Autowired
	DishRepo dishRepo;

	@Override
	public Offer addOffer(Offer offer) {
		Optional<Dish> dishOpt = dishRepo.findById(offer.getDishId());

		if (dishOpt.isPresent()) {
			Dish dish = dishOpt.get();
			Optional<Offer> existingOfferOpt = offerRepo.findByDishId(offer.getDishId());

			Offer offerToSave = existingOfferOpt.orElse(new Offer()); // Use existing offer or create new

			offerToSave.setDishId(dish.getDishId());
			offerToSave.setPrice(dish.getPrice());
			offerToSave.setImage(dish.getDishImage());
			offerToSave.setDescription(offer.getDescription());
			offerToSave.setEndDate(offer.getEndDate());
			offerToSave.setStartTime(offer.getStartTime());
			offerToSave.setTitle(offer.getTitle());

			// Ensure discount is not null
			double discountPercentage = offer.getDiscount() != null ? offer.getDiscount() : 0.0;

			// Validate discount range (0-100%)
			if (discountPercentage < 0 || discountPercentage > 100) {
				throw new RuntimeException("Discount percentage must be between 0 and 100.");
			}

			// Calculate the final price after discount
			double finalPrice = dish.getPrice() * (1 - (discountPercentage / 100));

			// Round to the nearest whole number
			int roundedPrice = (int) Math.round(finalPrice);

			offerToSave.setFinalPrice((double) roundedPrice); // Store as double but without decimals
			offerToSave.setDiscount(discountPercentage); // Save discount value

			return offerRepo.save(offerToSave);
		}

		throw new RuntimeException("Dish with ID " + offer.getDishId() + " not found.");
	}

	@Override
	public List<Offer> getAll() {
		List<Offer> list = this.offerRepo.findAll();
		return list;
	}

	@Override
	public Optional<Offer> getById(Long id) {
		Optional<Offer> opt = this.offerRepo.findById(id);
		return opt;
	}

	@Override
	public void deleteById(Long id) {
		Optional<Offer> opt = this.offerRepo.findById(id);
		if (opt.isPresent()) {
			this.offerRepo.deleteById(id);
		} else {
			throw new ResourceNotFoundException("Offer Didnot Present In The Database");
		}

	}
	
	//////////////////////////// OR //////////////////////////////
	
//	@Override
//	public void deleteById(Long id) {
//	    if (!offerRepo.existsById(id)) {
//	        throw new ResourceNotFoundException("Offer did not exist in the database");
//	    }
//	    offerRepo.deleteById(id);
//	}


}
