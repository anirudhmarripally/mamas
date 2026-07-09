package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Addresses;
import com.MAMA.Models.User;
import com.MAMA.Paylods.AddressesViewDto;
import com.MAMA.Repo.AddressesRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.AddressesService;
import com.Util.ResourceNotFoundException;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AddressesServiceImpl implements AddressesService {

	@Autowired
	AddressesRepo adressesRepo;

	@Autowired
	UserRepo userRepo;

	@Override
	public Addresses addAddressById(Addresses addresses, Long userId) {
		User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		addresses.setUserId(userId);
		return adressesRepo.save(addresses);
	}

//	@Override
//	public List<Addresses> getAddressesForUser(Long userId) {
//	    try {
//	        List<Addresses> addresses = adressesRepo.findByUserId(userId);
//
//	        if (addresses.isEmpty()) {
//	            throw new ResourceNotFoundException("No addresses found for user with ID: " + userId);
//	        }
//
//	        return addresses;
//	    } catch (ResourceNotFoundException e) {
//	        System.err.println("Error occurred: " + e.getMessage());
//	        
//	        throw e;
//	    } catch (Exception e) {
//	        System.err.println("Unexpected error occurred: " + e.getMessage());
//	        throw new RuntimeException("An unexpected error occurred", e);
//	    }
//	}

//	@Override
//	public Addresses getAddressById(Long addressId, Long userId) {
//	    try {
//	        Addresses address = adressesRepo.findById(addressId)
//	                .orElseThrow(() -> new RuntimeException("Address not found with ID: " + addressId));
//
//	        if (!address.getUser().getUserId().equals(userId)) {
//	            throw new RuntimeException("User does not own this address");
//	        }
//
//	        return address;
//	    } catch (RuntimeException e) {
//	        System.err.println("Error occurred while retrieving address with ID: " + addressId + ". Error: " + e.getMessage());
//	        throw e;
//	    } catch (Exception e) {
//	        System.err.println("Unexpected error occurred while retrieving address with ID: " + addressId);
//	        throw new RuntimeException("An unexpected error occurred", e);
//	    }
//	}

//	@Override
//	public boolean deleteAddress(Long addressId, Long userId) {
//	    Addresses address = adressesRepo.findById(addressId)
//	        .orElseThrow(() -> new RuntimeException("Address not found"));
//
//	    if (!address.getUser().getUserId().equals(userId)) {
//	        throw new RuntimeException("User does not own this address");
//	    }
//
//	    adressesRepo.deleteById(addressId);
//	    return true;
//	}

	@Override
	public boolean deleteAddress(Long addressId) {
		adressesRepo.findById(addressId).orElseThrow(() -> new RuntimeException("Address not found"));
		adressesRepo.deleteById(addressId);
		return true;
	}

	@Override
	public Optional<AddressesViewDto> getAddressById(Long addressId) {
		Optional<Addresses> optional = this.adressesRepo.findById(addressId);
		return optional.map(this::convertToDto);
	}

	public AddressesViewDto convertToDto(Addresses addresses) {
		AddressesViewDto dto = new AddressesViewDto();

		dto.setAddressId(addresses.getAddressId());
		dto.setAddressLine(addresses.getAddressLine());
		dto.setCity(addresses.getCity());
		dto.setLandMark(addresses.getLandMark());
		dto.setLocation(addresses.getLocation());
		dto.setPincode(addresses.getPincode());
		dto.setState(addresses.getState());
		dto.setUserId(addresses.getUserId());
		dto.setCategoree(addresses.getCategoree());

		return dto;
	}

	@Override
	public List<AddressesViewDto> getAddressesByUserId(Long userId) {
		List<Addresses> list = this.adressesRepo.findByUserId(userId);

		// Convert each Addresses object to AddressesViewDto using map
		return list.stream().map(this::convertToDto).collect(Collectors.toList());
	}

	@Override
	public AddressesViewDto editById(AddressesViewDto addressDto, Long addressId) {
		Addresses adrs = this.adressesRepo.findById(addressId)
				.orElseThrow(() -> new ResourceNotFoundException("Address Not Found "));

		if (addressDto.getAddressLine() != null) {
			adrs.setAddressLine(addressDto.getAddressLine());
		}
		if (addressDto.getCity() != null) {
			adrs.setCity(addressDto.getCity());
		}
		if (addressDto.getLandMark() != null) {
			adrs.setLandMark(addressDto.getLandMark());
		}
		if (addressDto.getLocation() != null) {
			adrs.setLocation(addressDto.getLocation());
		}
		if (addressDto.getPincode() != null) {
			adrs.setPincode(addressDto.getPincode());
		}
		if (addressDto.getState() != null) {
			adrs.setState(addressDto.getState());
		}
		if (addressDto.getCategoree()!=null) {
			adrs.setCategoree(addressDto.getCategoree());
		}

		Addresses updatedEntity = this.adressesRepo.save(adrs);

		AddressesViewDto updatedDto = new AddressesViewDto();

		updatedDto.setAddressLine(updatedEntity.getAddressLine());
		updatedDto.setCity(updatedEntity.getCity());
		updatedDto.setLandMark(updatedEntity.getLandMark());
		updatedDto.setLocation(updatedEntity.getLocation());
		updatedDto.setPincode(updatedEntity.getPincode());
		updatedDto.setState(updatedEntity.getState());
		updatedDto.setAddressId(updatedEntity.getAddressId());
		updatedDto.setUserId(updatedEntity.getUserId());
		updatedDto.setCategoree(updatedEntity.getCategoree());

		return updatedDto;
	}

}
