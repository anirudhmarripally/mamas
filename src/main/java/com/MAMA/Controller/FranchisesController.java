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
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Franchises;
import com.MAMA.Paylods.FranchiseEditDto;
import com.MAMA.Paylods.FranchiseGetIdDto;
import com.MAMA.Service.FranchisesService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Frnachise")

public class FranchisesController {
	@Autowired
	FranchisesService franchiseService;

	@PostMapping("/addfranchise")
	public ResponseEntity<Franchises> addfranchise(@RequestBody Franchises franchise) {
		Franchises addedfranchise = this.franchiseService.addFranchise(franchise);
		if (addedfranchise != null) {
			return new ResponseEntity<>(addedfranchise, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/latestid")
	public ResponseEntity<?> getLatestFranchise() {
		Optional<FranchiseGetIdDto> latestfranchiseOptional = this.franchiseService.getLatestId();

		if (latestfranchiseOptional.isPresent()) {
			return new ResponseEntity<>(latestfranchiseOptional.get(), HttpStatus.OK);
		} else {
			String Message = "No Franchise Found In Database";
			return new ResponseEntity<>(Message, HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAllFranchises() {
		List<Franchises> franchises = franchiseService.getAll();
		if (franchises == null) {
			return new ResponseEntity<>("franchise list Not Fond in the Database", HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(franchises, HttpStatus.OK);
		}
	}

	@DeleteMapping("/delete/{franchiseId}")
	public ResponseEntity<String> deleteFranchise(@PathVariable Long franchiseId) {
		try {
			boolean isDeleted = this.franchiseService.deleteFranchise(franchiseId);
			if (isDeleted) {
				String message = "Franchise with Id: " + franchiseId + " is Deleted Successfully";
				return new ResponseEntity<>(message, HttpStatus.OK);
			} else {
				String message = "Failed to delete franchise with Id: " + franchiseId;
				return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (ResourceNotFoundException e) {
			String message = "Franchise with Id: " + franchiseId + " not found";
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			String message = "An unexpected error occurred while deleting franchise with Id: " + franchiseId;
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/edit/{franchiseId}")
	public ResponseEntity<?> editById(@RequestBody FranchiseEditDto franchiseEditDto, @PathVariable Long franchiseId) {
		try {
			franchiseService.editById(franchiseEditDto, franchiseId);
			return new ResponseEntity<>("Franchise Edited Successfully with Id: " + franchiseId, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			String message = "Franchise Id Not Found";
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while editing the franchise.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getbyid/{franchiseId}")
	public ResponseEntity<?> getById(@PathVariable Long franchiseId) {
		try {
			FranchiseEditDto franchise = this.franchiseService.getById(franchiseId);
			if (franchise == null) {
				return new ResponseEntity<>("No Franchise Found With The Id: " + franchiseId, HttpStatus.NOT_FOUND);
			} else {
				return new ResponseEntity<>(franchise, HttpStatus.OK);
			}
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while retrieving the franchise.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
