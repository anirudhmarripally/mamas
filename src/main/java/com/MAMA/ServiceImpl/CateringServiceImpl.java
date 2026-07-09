package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Catering;
import com.MAMA.Models.FoodItem;
import com.MAMA.Repo.CateringRepository;
import com.MAMA.Repo.FoodItemRepo;
import com.MAMA.Service.CateringService;
import com.Util.ResourceNotFoundException;

@Service
public class CateringServiceImpl implements CateringService {

	@Autowired
	CateringRepository cateringRepo;
	
	@Autowired
	FoodItemRepo foodItemRepo;


	@Override
	public Catering createCatering(Catering catering) {
		if (catering.getFoodItems() != null) {
			for (FoodItem foodItem : catering.getFoodItems()) {
				foodItem.setCatering(catering);
			}
		}
		return cateringRepo.save(catering);
	}

	@Override
	public List<Catering> getAllCaterings() {
		return cateringRepo.findAll();
	}

	@Override
	public Catering getCateringById(Long id) {
		return cateringRepo.findById(id).orElseThrow(() -> new RuntimeException("Catering not found with id " + id));
	}

	@Override
	public Catering updateCatering(Long cateringId, Catering updatedCatering) {
		Catering existing = getCateringById(cateringId);
		existing.setDate(updatedCatering.getDate());
		existing.setTime(updatedCatering.getTime());
		existing.setMobileNumber(updatedCatering.getMobileNumber());
		existing.setAddressLine(updatedCatering.getAddressLine());
		existing.setCity(updatedCatering.getCity());
		existing.setState(updatedCatering.getState());
		existing.setPincode(updatedCatering.getPincode());
		existing.setUserId(updatedCatering.getUserId());

		// Update food items: clear existing and add new ones
		existing.getFoodItems().clear();
		if (updatedCatering.getFoodItems() != null) {
			updatedCatering.getFoodItems().forEach(existing::addFoodItem);
		}

		// Optionally, preserve the approved status or update it based on requirements.
		return cateringRepo.save(existing);
	}

	@Override
	public void deleteCatering(Long id) {
		Optional<Catering> catering = cateringRepo.findById(id);
		if (!catering.isPresent()) {
			throw new ResourceNotFoundException("Catering not found with ID: " + id);
		}
		cateringRepo.deleteById(id);
	}

	@Override
	public Catering approveCatering(Long id) {
		Catering catering = getCateringById(id);
		catering.setApproved(true);
		return cateringRepo.save(catering);
	}
	
	@Override
	public void deleteFoodItemById(Long id) {
		Optional<FoodItem> optional = this.foodItemRepo.findById(id);
		if (optional.isEmpty()) {
			throw new ResourceNotFoundException("Item Is Not Found With The Id: " + id);
		} else {
			this.foodItemRepo.deleteById(id);
		}

	}


}
