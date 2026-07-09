package com.MAMA.Service;

import java.util.List;

import com.MAMA.Helper.EnumCollections.Role;
import com.MAMA.Models.User;
import com.MAMA.Paylods.AddressDto;
import com.MAMA.Paylods.DeliveryPartnerDto;
import com.MAMA.Paylods.ImageDto;
import com.MAMA.Paylods.UserProfileEditDto;
import com.MAMA.Paylods.UserRegistrationDto;
import com.MAMA.Paylods.UsersGetAllDto;

public interface UserRegisterService {

	User RegisterNewUser(UserRegistrationDto registrationDto);

//    ImageDto editImage(ImageDto imageDto, Long userId);

//    AddressDto editAddress(AddressDto addressDto, Long userId);

//    ImageDto getImageById(ImageDto imageDto, Long userId);

//    AddressDto getAddressById(AddressDto addressDto, Long userId);

	UserProfileEditDto getUserProfileById(Long userId);

	UserProfileEditDto editProfile(UserProfileEditDto userProfileEditDto, Long userId);

	List<User> getAll();

	void deleteUser(Long userId);

	DeliveryPartnerDto editDeliveryPartner(DeliveryPartnerDto deliveryPartnerDto, Long userId);

//    User addBalance(Double amount, Long userId);

	List<UsersGetAllDto> getUsersByRole(Role role);

}
