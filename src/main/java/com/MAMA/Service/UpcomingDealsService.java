package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.UpcomingDeals;
import com.MAMA.Paylods.UpcomingDealsGetDto;

public interface UpcomingDealsService {

	UpcomingDeals addDeals(UpcomingDeals upcomingDeals);

	List<UpcomingDeals> getAll();

	UpcomingDealsGetDto editDeals(UpcomingDealsGetDto upcomingDealsGetDto, Long id);

	void deleteDeal(Long id);

	Optional<UpcomingDealsGetDto> getById(Long id);

}
