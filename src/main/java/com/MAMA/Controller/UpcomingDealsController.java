package com.MAMA.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.MAMA.Models.UpcomingDeals;
import com.MAMA.Paylods.UpcomingDealsGetDto;
import com.MAMA.Service.UpcomingDealsService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")

@RequestMapping("/upcoming")

public class UpcomingDealsController {

	@Autowired
	UpcomingDealsService upcomingDealsService;

	@PostMapping("/deals")
	public ResponseEntity<UpcomingDeals> addDeals(@RequestBody UpcomingDeals upcomingDeals) {
		UpcomingDeals deals = this.upcomingDealsService.addDeals(upcomingDeals);
		if (deals != null) {
			return new ResponseEntity<>(deals, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getall")
	public ResponseEntity<List<UpcomingDeals>> getAll() {
		List<UpcomingDeals> getDto = this.upcomingDealsService.getAll();
		return new ResponseEntity<>(getDto, HttpStatus.OK);
	}

	@PutMapping("/edit/{id}")
	public ResponseEntity<String> editEvent(@PathVariable Long id,
			@RequestBody UpcomingDealsGetDto upcomingDealsGetDto) {
		try {
			upcomingDealsService.editDeals(upcomingDealsGetDto, id);
			String message = "Deal edited Successfully With id:" + id;
			return new ResponseEntity<>(message, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			String message = "Deal not found with the id:" + id;
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteDeal(@PathVariable Long id) {
		try {
			upcomingDealsService.deleteDeal(id);
			String message = "Deal with id " + id + " has been deleted successfully.";
			return new ResponseEntity<>(message, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			String message = "Deal not found with id " + id;
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			String message = "An error occurred while deleting the Deal.";
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<?> getDealById(@PathVariable Long id) {
		try {
			Optional<UpcomingDealsGetDto> dealOptional = upcomingDealsService.getById(id);
			if (dealOptional.isPresent()) {
				return new ResponseEntity<>(dealOptional.get(), HttpStatus.OK);
			} else {
				return new ResponseEntity<>("Deal not found with id: " + id, HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while fetching the deal.", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
