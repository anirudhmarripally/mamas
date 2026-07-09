package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.Seating;
import com.MAMA.Paylods.SeatingCreationRequest;

public interface SeatingService {

	 Seating createSeating(Seating seating);
	   Seating getSeatingById(Long id);
	   List<Seating> getAllSeatings();
	   Seating updateSeating(Long id, Seating seating);
	   void deleteSeating(Long id);
	String createTables(Long vendorId, SeatingCreationRequest request);
	List<Seating> getAllByVendorId(Long vendorId);

}
