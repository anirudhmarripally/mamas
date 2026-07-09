package com.MAMA.Service;

import java.util.Optional;

import com.MAMA.Models.FestivalOffers;
import com.MAMA.Paylods.FestivalOffersGetDto;

public interface FestivalOffersService {

	FestivalOffers addOffer(FestivalOffers offers);

	Optional<FestivalOffersGetDto> getLatest();

}
