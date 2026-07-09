package com.MAMA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.SeatingDetails;
import com.MAMA.Service.SeatingDetialsService;

@RestController
@RequestMapping("/seatingdetails")
public class SeatingDetailsController {
	@Autowired
	private SeatingDetialsService seatingDetailsService;
	
	 @PostMapping("/user/{userId}")
	    public SeatingDetails createSeatingDetailsForUser(@PathVariable Long userId, @RequestBody SeatingDetails seatingDetails) {
	        return seatingDetailsService.saveSeatingDetails(userId, seatingDetails);
	    }
	    @GetMapping("/edit/user/{userId}")
	    public List<SeatingDetails> getSeatingDetailsByUserId(@PathVariable Long userId) {
	        return seatingDetailsService.getSeatingDetailsByUserId(userId);
	    }
	    @GetMapping("/getall")
	    public List<SeatingDetails> getAllSeatingDetails() {
	        return seatingDetailsService.getAllSeatingDetails();
	    }
	    @GetMapping("/get/{id}")
	    public SeatingDetails getSeatingDetailsById(@PathVariable Long id) {
	        return seatingDetailsService.getSeatingDetailsById(id);
	    }
	    @DeleteMapping("/delete/{id}")
	    public void deleteSeatingDetails(@PathVariable Long id) {
	        seatingDetailsService.deleteSeatingDetails(id);
	    }
}
