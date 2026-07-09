package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.Catering;

public interface CateringService {

	Catering createCatering(Catering catering);

	List<Catering> getAllCaterings();

	Catering getCateringById(Long id);

	Catering updateCatering(Long id, Catering updatedCatering);

	void deleteCatering(Long id);

	Catering approveCatering(Long id);
	
	
	
	void deleteFoodItemById(Long id);

}
