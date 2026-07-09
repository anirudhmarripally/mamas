package com.MAMA.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.MAMA.Models.FestivalOffers;
import com.MAMA.Paylods.FestivalOffersGetDto;
import com.MAMA.Service.FestivalOffersService;

@CrossOrigin(origins = "*")

@RequestMapping("/festival")

public class FestivalOffersController {
	@Autowired
	FestivalOffersService festivalOffersService;

	@PostMapping("/offers")
	public ResponseEntity<FestivalOffers> addOffer(@RequestBody FestivalOffers offer) {
		try {
			FestivalOffers addedOffer = festivalOffersService.addOffer(offer);
			return new ResponseEntity<>(addedOffer, HttpStatus.OK);
		} catch (RuntimeException e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/latest")
	public ResponseEntity<FestivalOffersGetDto> getLatestOffer() {
		Optional<FestivalOffersGetDto> latestDetails = this.festivalOffersService.getLatest();
		if (latestDetails != null) {
			return ResponseEntity.ok(latestDetails.get());
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
