package com.MAMA.Service;

import java.util.List;

import com.MAMA.Models.SeatingDetails;

public interface SeatingDetialsService {

	 SeatingDetails saveSeatingDetails(Long userId, SeatingDetails seatingDetails);
	    List<SeatingDetails> getAllSeatingDetails();
	    SeatingDetails getSeatingDetailsById(Long id);
	    void deleteSeatingDetails(Long id);
	    List<SeatingDetails> getSeatingDetailsByUserId(Long userId);

}
