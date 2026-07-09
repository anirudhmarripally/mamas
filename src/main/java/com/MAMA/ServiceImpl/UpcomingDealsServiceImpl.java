package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.UpcomingDeals;
import com.MAMA.Paylods.UpcomingDealsGetDto;
import com.MAMA.Repo.UpcomingDealsRepo;
import com.MAMA.Service.UpcomingDealsService;
import com.Util.ResourceNotFoundException;

@Service
public class UpcomingDealsServiceImpl implements UpcomingDealsService {
	@Autowired
	UpcomingDealsRepo upcomingDealsRepo;

	@Override
	public UpcomingDeals addDeals(UpcomingDeals upcomingDeals) {
		UpcomingDeals result = this.upcomingDealsRepo.save(upcomingDeals);
		return result;
	}

	@Override
	public List<UpcomingDeals> getAll() {
		try {
			List<UpcomingDeals> deals = this.upcomingDealsRepo.findAll();
			return deals;
		} catch (Exception e) {
			System.err.println("An error occurred while fetching all deals: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Unable to fetch deals at the moment, please try again later.");
		}
	}

//	@Override
//	public List<UpcomingDeals> getAll() {
//		List<UpcomingDeals> getDto = new ArrayList<>();
//		List<UpcomingDeals> deals = this.upcomingDealsRepo.findAll();
//		
//		    getDto = deals.stream()
//		    		      .map(this::convertToDto)
//		    		      .collect(Collectors.toList());
//		    return getDto;
//		
//	}
//
//	private UpcomingDeals convertToDto(UpcomingDeals upcomingDeals) {
//		UpcomingDeals dealsDto = new UpcomingDeals();
//		dealsDto.setTitle(upcomingDeals.getTitle());
//		dealsDto.setDescription(upcomingDeals.getDescription());
//		dealsDto.setPrice(upcomingDeals.getPrice());
//		dealsDto.setStartDate(upcomingDeals.getStartDate());
//		dealsDto.setEndDate(upcomingDeals.getEndDate());
//		dealsDto.setImage(upcomingDeals.getImage());
//		dealsDto.setDealId(upcomingDeals.getDealId());
//		
//		return dealsDto;
//	}

	@Override
	public UpcomingDealsGetDto editDeals(UpcomingDealsGetDto upcomingDealsGetDto, Long id) {
		Optional<UpcomingDeals> optionalEvent = upcomingDealsRepo.findById(id);

		if (optionalEvent.isPresent()) {
			UpcomingDeals deal = optionalEvent.get();

			if (upcomingDealsGetDto.getTitle() != null) {
				deal.setTitle(upcomingDealsGetDto.getTitle());
			}

			if (upcomingDealsGetDto.getDescription() != null) {
				deal.setDescription(upcomingDealsGetDto.getDescription());
			}
			if (upcomingDealsGetDto.getPrice() != null) {
				deal.setPrice(upcomingDealsGetDto.getPrice());
			}
			if (upcomingDealsGetDto.getStartDate() != null) {
				deal.setStartDate(upcomingDealsGetDto.getStartDate());
			}
			if (upcomingDealsGetDto.getEndDate() != null) {
				deal.setEndDate(upcomingDealsGetDto.getEndDate());
			}
			if (upcomingDealsGetDto.getImage() != null) {
				deal.setImage(upcomingDealsGetDto.getImage());
			}

			UpcomingDeals updatedDeal = upcomingDealsRepo.save(deal);

			return convertToDto(updatedDeal);
		} else {
			throw new ResourceNotFoundException("Deal not found with id " + id);
		}
	}

	private UpcomingDealsGetDto convertToDto(UpcomingDeals deal) {
		UpcomingDealsGetDto dto = new UpcomingDealsGetDto();
		dto.setTitle(deal.getTitle());
		dto.setDescription(deal.getDescription());
		dto.setPrice(deal.getPrice());
		dto.setStartDate(deal.getStartDate());
		dto.setEndDate(deal.getEndDate());
		dto.setImage(deal.getImage());
		return dto;

	}

	@Override
	public void deleteDeal(Long id) {
		Optional<UpcomingDeals> optionalDeal = upcomingDealsRepo.findById(id);
		if (optionalDeal.isPresent()) {
			upcomingDealsRepo.deleteById(id);
		} else {
			throw new ResourceNotFoundException("Deal not found with id " + id);
		}
	}

	@Override
	public Optional<UpcomingDealsGetDto> getById(Long id) {
		try {
			Optional<UpcomingDeals> dealOptional = upcomingDealsRepo.findById(id);
			if (dealOptional.isPresent()) {
				UpcomingDeals deal = dealOptional.get();
				UpcomingDealsGetDto dealDto = convertToDto1(deal);
				return Optional.of(dealDto);
			} else {
				System.err.println("Deal not found with id: " + id);
				return Optional.empty();
			}
		} catch (Exception e) {
			System.err.println("An error occurred while fetching the deal by id: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Unable to fetch the deal at the moment, please try again later.");
		}
	}

	private UpcomingDealsGetDto convertToDto1(UpcomingDeals deal) {
		UpcomingDealsGetDto dealDto = new UpcomingDealsGetDto();
		dealDto.setTitle(deal.getTitle());
		dealDto.setDescription(deal.getDescription());
		dealDto.setPrice(deal.getPrice());
		dealDto.setStartDate(deal.getStartDate());
		dealDto.setEndDate(deal.getEndDate());
		dealDto.setImage(deal.getImage());

		return dealDto;
	}

}
