package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Offer;

public interface OfferService {

	Offer addOffer(Offer offer);

	List<Offer> getAll();

	Optional<Offer> getById(Long id);

	void deleteById(Long id);

}
