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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Offer;
import com.MAMA.Service.OfferService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/offer")
public class OfferController {

	@Autowired
	OfferService offerService;

	@PostMapping("/create/{dishId}")
	public ResponseEntity<?> createOffer(@RequestBody Offer offer) {
		Offer off = this.offerService.addOffer(offer);
		return new ResponseEntity<>(off, HttpStatus.CREATED);
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAll() {
		List<Offer> list = this.offerService.getAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	@GetMapping("/getbyid/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) {
		Optional<Offer> opt = this.offerService.getById(id);
		return new ResponseEntity<>(opt, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteOffer(@PathVariable Long id) {
		try {
			offerService.deleteById(id);
			return new ResponseEntity<>("Offer Deleted Successfully", HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND); // Corrected Response
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while deleting the offer.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
