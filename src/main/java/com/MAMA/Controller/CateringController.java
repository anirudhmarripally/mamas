package com.MAMA.Controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Catering;
import com.MAMA.Service.CateringService;
import com.MAMA.Service.FoodItemService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/caterings")
public class CateringController {

	@Autowired
	CateringService cateringService;

	// Create a new Catering
	@PostMapping("/create")
	public ResponseEntity<?> createCatering(@RequestBody Catering catering) {
		try {
			Catering created = cateringService.createCatering(catering);
			return new ResponseEntity<>(created, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// Get all Caterings
	@GetMapping("/getall")
	public ResponseEntity<?> getAllCaterings() {
		try {
			List<Catering> caterings = cateringService.getAllCaterings();
			return new ResponseEntity<>(caterings, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("Error fetching caterings: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// Get a single Catering by id
	@GetMapping("/getbyid/{id}")
	public ResponseEntity<?> getCateringById(@PathVariable Long id) {
		try {
			Catering catering = cateringService.getCateringById(id);
			return ResponseEntity.ok(catering);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("Catering not found with ID: " + id, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Error fetching catering: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// Update a Catering
	@PutMapping("/editbyid/{id}")
	public ResponseEntity<?> updateCatering(@PathVariable Long id, @RequestBody Catering catering) {
		try {
			Catering updated = cateringService.updateCatering(id, catering);
			return ResponseEntity.ok(updated);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("Catering not found with ID: " + id, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Error updating catering: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// Delete a Catering
	@DeleteMapping("/deletebyid/{id}")
	public ResponseEntity<?> deleteCatering(@PathVariable Long id) {
		try {
			cateringService.deleteCatering(id);
			return new ResponseEntity<>("Catering Item Deleted Successfully With The Id: " + id, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("Catering not found with ID: " + id, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Error deleting catering: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// New endpoint: Approve a catering request
	@PutMapping("/approve/{id}")
	public ResponseEntity<?> approveCatering(@PathVariable Long id) {
		try {
			Catering approvedCatering = cateringService.approveCatering(id);
			return ResponseEntity.ok(approvedCatering);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("Catering not found with ID: " + id, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Error approving catering: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/deletefooditem/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id) {
		try {
			cateringService.deleteFoodItemById(id);
			return new ResponseEntity<>("Item Deleted Successfully", HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("Item Not Found with ID: " + id, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while deleting the item", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
