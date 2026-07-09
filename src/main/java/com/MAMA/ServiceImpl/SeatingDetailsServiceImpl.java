package com.MAMA.ServiceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.SeatingStatus;
import com.MAMA.Models.Seating;
import com.MAMA.Models.SeatingDetails;
import com.MAMA.Repo.SeatingDetailsRepo;
import com.MAMA.Repo.SeatingRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.SeatingDetialsService;

@Service
public class SeatingDetailsServiceImpl implements SeatingDetialsService{
	
	@Autowired
	SeatingDetailsRepo seatingDetailsRepo;
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	SeatingRepo seatingRepo;
//	@Override
//	public SeatingDetails addSeatingByUser(Long userId) {
//		// TODO Auto-generated method stub
//		User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user not found with id "+userId));
//		if(user != null) {
//		
//		}
//		return null;
//	}
	@Override
	public SeatingDetails saveSeatingDetails(Long userId, SeatingDetails seatingDetails) {
		  if (!userRepo.existsById(userId)) {
		        throw new IllegalArgumentException("User with ID " + userId + " does not exist");
		    }
		    // Validate seating master data
		    Long seatingId = seatingDetails.getSeatingId();
		    Seating seating = seatingRepo.findById(seatingDetails.getSeatingId())
		    	    .orElseThrow(() -> new RuntimeException("Invalid seating ID"));
		    // Optional: check seating availability
		    if (seating.getSeatingStatus() == SeatingStatus.Reserved) {
		        throw new IllegalStateException("Selected seating is already occupied");
		    }
		    // Optional: update status (depends on business rule)
		    seating.setSeatingStatus(SeatingStatus.Reserved);
		    seatingRepo.save(seating);
		    // Save booking
		    seatingDetails.setUserId(userId);
		    seatingDetails.setBookingTime(LocalDateTime.now());
		    return seatingDetailsRepo.save(seatingDetails);
	}
	 @Override
	    public List<SeatingDetails> getAllSeatingDetails() {
	        return seatingDetailsRepo.findAll();
	    }
	    @Override
	    public SeatingDetails getSeatingDetailsById(Long id) {
	        return seatingDetailsRepo.findById(id).orElse(null);
	    }
	    @Override
	    public void deleteSeatingDetails(Long id) {
	    	 SeatingDetails details = seatingDetailsRepo.findById(id)
	    		        .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
	    		    // Free up the seating if needed
	    		    Seating seating = seatingRepo.findById(details.getSeatingId()).orElse(null);
	    		    if (seating != null) {
	    		        seating.setSeatingStatus(SeatingStatus.Vacant);
	    		        seatingRepo.save(seating);
	    		    }
	    		    seatingDetailsRepo.deleteById(id);
	    }
	    @Override
	    public List<SeatingDetails> getSeatingDetailsByUserId(Long userId) {
	        return seatingDetailsRepo.findByUserId(userId);
	    }
}
