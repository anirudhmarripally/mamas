package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Addresses;
import com.MAMA.Paylods.AddressesViewDto;

public interface AddressesService {

	Addresses addAddressById(Addresses addresses, Long userId);

//	List<Addresses> getAddressesForUser(Long userId);

	List<AddressesViewDto> getAddressesByUserId(Long UserId);

//	Addresses getAddressById(Long addressId,Long userId);

	Optional<AddressesViewDto> getAddressById(Long addressId);

//    boolean deleteAddress(Long addressId,Long userId);

	boolean deleteAddress(Long addressId);

	AddressesViewDto editById(AddressesViewDto addressDto, Long addressId);

}
