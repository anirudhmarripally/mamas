package com.MAMA.Controller;

import java.util.ArrayList;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Favourite;
import com.MAMA.Service.FavouriteService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/favourite")

public class FavouriteController {

	@Autowired
	FavouriteService favouriteService;

	@PostMapping("/add/{userId}/{dishId}")
	public ResponseEntity<?> addFavourite(@PathVariable Long userId, @PathVariable Long dishId) {
		try {
			Favourite favourite = favouriteService.addFavorite(userId, dishId);
			return new ResponseEntity<>(favourite, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An unexpected error occurred.", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getallbyuserid/{userId}")
	public ResponseEntity<?> getAll(@PathVariable Long userId) {
		List<Favourite> list = this.favouriteService.getAll(userId);
		if (list.isEmpty() || list == null) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(list, HttpStatus.OK);
		}
	}

	@GetMapping("/getbyid/{favId}")
	public ResponseEntity<?> getById(@PathVariable Long favId) {
		Optional<Favourite> fav = this.favouriteService.getById(favId);
		return new ResponseEntity<>(fav, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{favId}")
	public ResponseEntity<?> deleteById(@PathVariable Long favId) {
		try {
			this.favouriteService.deleteById(favId);
			return new ResponseEntity<>("Favourite Item Deleted Successfully With Id: " + favId, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(
					"An error occurred while deleting WorkExperience for ID: " + favId + ". Error: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
