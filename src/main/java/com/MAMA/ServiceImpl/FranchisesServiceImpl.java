package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Franchises;
import com.MAMA.Paylods.FranchiseEditDto;
import com.MAMA.Paylods.FranchiseGetIdDto;
import com.MAMA.Repo.FranchisesRepo;
import com.MAMA.Service.FranchisesService;
import com.Util.ResourceNotFoundException;

@Service
public class FranchisesServiceImpl implements FranchisesService {

	@Autowired
	FranchisesRepo franchisesRepo;

	@Override
	public Franchises addFranchise(Franchises franchises) {
		return franchisesRepo.save(franchises);
	}

	@Override
	public Optional<FranchiseGetIdDto> getLatestId() {
		Optional<Franchises> latestFranchiseOptional = this.franchisesRepo.findFirstByOrderByFranchiseIdDesc();
		if (latestFranchiseOptional.isPresent()) {
			Franchises latestFranchise = latestFranchiseOptional.get();
			FranchiseGetIdDto dto = new FranchiseGetIdDto();
			dto.setFranchiseId(latestFranchise.getFranchiseId());
			return Optional.of(dto);
		} else {

			return Optional.empty();
		}

	}

	@Override
	public List<Franchises> getAll() {
		return franchisesRepo.findAll();
	}

	@Override
	public boolean deleteFranchise(Long franchiseId) {
		Optional<Franchises> franchise = this.franchisesRepo.findById(franchiseId);
		if (franchise.isPresent()) {
			franchisesRepo.deleteById(franchiseId);
			return true;
		} else {
			throw new ResourceNotFoundException("Franchise with Franchise Id:" + franchiseId + "Not Found");
		}
	}

	@Override
	public FranchiseEditDto getById(Long franchiseId) {
		Franchises franchise = this.franchisesRepo.findById(franchiseId)
				.orElseThrow(() -> new RuntimeException("Franchise not found with ID: " + franchiseId));
		return convertToDto(franchise);
	}

	@Override
	public FranchiseEditDto editById(FranchiseEditDto franchiseEditDto, Long franchiseId) {
		Optional<Franchises> optionalFranchise = this.franchisesRepo.findById(franchiseId);
		if (optionalFranchise.isPresent()) {
			Franchises franchise = optionalFranchise.get();

			if (franchiseEditDto.getCity() != null) {
				franchise.setCity(franchiseEditDto.getCity());
			}
			if (franchiseEditDto.getPersonName() != null) {
				franchise.setPersonName(franchiseEditDto.getPersonName());
			}
			if (franchiseEditDto.getEmailId() != null) {
				franchise.setEmailId(franchiseEditDto.getEmailId());
			}
			if (franchiseEditDto.getLocation() != null) {
				franchise.setLocation(franchiseEditDto.getLocation());
			}
			if (franchiseEditDto.getState() != null) {
				franchise.setState(franchiseEditDto.getState());
			}
			if (franchiseEditDto.getPincode() != null) {
				franchise.setPincode(franchiseEditDto.getPincode());
			}
			if (franchiseEditDto.getContactNumber() != null) {
				franchise.setContactNumber(franchiseEditDto.getContactNumber());
			}

			Franchises updatedFranchise = franchisesRepo.save(franchise);
			return convertToDto(updatedFranchise);
		} else {
			throw new ResourceNotFoundException("Franchise Not Found With Id: " + franchiseId);
		}
	}

	private FranchiseEditDto convertToDto(Franchises updatedFranchise) {
		FranchiseEditDto dto = new FranchiseEditDto();
		dto.setCity(updatedFranchise.getCity());
		dto.setContactNumber(updatedFranchise.getContactNumber());
		dto.setEmailId(updatedFranchise.getEmailId());
		dto.setLocation(updatedFranchise.getLocation());
		dto.setPersonName(updatedFranchise.getPersonName());
		dto.setPincode(updatedFranchise.getPincode());
		dto.setState(updatedFranchise.getState());
		return dto;
	}

}
