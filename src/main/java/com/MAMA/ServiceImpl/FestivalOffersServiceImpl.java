package com.MAMA.ServiceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.FestivalOffers;
import com.MAMA.Paylods.FestivalOffersGetDto;
import com.MAMA.Repo.FestivalOffersRepo;
import com.MAMA.Service.FestivalOffersService;

@Service

public class FestivalOffersServiceImpl implements FestivalOffersService {
	@Autowired
	FestivalOffersRepo festivalOffersRepo;

	@Override
	public FestivalOffers addOffer(FestivalOffers offers) {
		try {
			FestivalOffers addedOffers = this.festivalOffersRepo.save(offers);
			if (addedOffers != null) {
				return addedOffers;
			} else {
				throw new RuntimeException("Failed to add offer");
			}
		} catch (Exception e) {
			throw new RuntimeException("Failed to add offer: " + e.getMessage());
		}
	}

	@Override
	public Optional<FestivalOffersGetDto> getLatest() {
		Optional<FestivalOffers> optionalOffers = this.festivalOffersRepo.findFirstByOrderByFestIdDesc();
		if (optionalOffers.isPresent()) {
			FestivalOffers latestOffers = optionalOffers.get();
			FestivalOffersGetDto dto = new FestivalOffersGetDto();
			dto.setProductTitle(latestOffers.getProductTitle());
			dto.setPrice(latestOffers.getPrice());
			dto.setOffer(latestOffers.getOffer());
			dto.setEventName(latestOffers.getEventName());
			dto.setDiscount(latestOffers.getDiscount());
			dto.setImage(latestOffers.getImage());

			return Optional.of(dto);

		} else {
			return Optional.empty();
		}

	}

}
