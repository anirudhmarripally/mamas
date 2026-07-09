package com.MAMA.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Helper.EnumCollections.Role;
import com.MAMA.Models.User;
import com.MAMA.Paylods.AddressDto;
import com.MAMA.Paylods.DeliveryPartnerDto;
import com.MAMA.Paylods.ImageDto;
import com.MAMA.Paylods.UserProfileEditDto;
import com.MAMA.Paylods.UserRegistrationDto;
import com.MAMA.Paylods.UsersGetAllDto;
import com.MAMA.Service.UserRegisterService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")

public class UserRegisterController {

	@Autowired
	UserRegisterService userService;

	@PostMapping("/registration")
	public ResponseEntity<?> registerUser(@RequestBody UserRegistrationDto registrationDto) {
		try {
			this.userService.RegisterNewUser(registrationDto);
			return new ResponseEntity<>("User Registered Successfully", HttpStatus.OK);
		} catch (IllegalArgumentException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred during registration. Please try again.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

//	@PutMapping("/add/{userId}")
//
//	public ResponseEntity<String> editImage(@RequestBody ImageDto imageDto, @PathVariable Long userId) {
//		try {
//			this.userService.editImage(imageDto, userId);
//			String Message = " Image Updated Successfully";
//			return new ResponseEntity<>(Message, HttpStatus.OK);
//		} catch (RuntimeException e) {
//			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//					.body("An error occurred while updating the image");
//		}
//	}

//	@PutMapping("/address/{userId}")
//	public ResponseEntity<String> editAddress(@RequestBody AddressDto addressDto, @PathVariable Long userId) {
//		try {
//			this.userService.editAddress(addressDto, userId);
//			String Message = "Address Updated Successfully";
//			return new ResponseEntity<> (Message, HttpStatus.OK);
//		} catch(RuntimeException e) {
//			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not Found");
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An Error Occured While Updating the address");
//		}
//	}

//	@GetMapping("/get/{userId}")
//	public ResponseEntity<?> getImageById(@PathVariable Long userId) {
//		try {
//			ImageDto imageDto = new ImageDto();
//			ImageDto dto = this.userService.getImageById(imageDto, userId);
//			return new ResponseEntity<>(dto, HttpStatus.OK);
//		} catch (RuntimeException e) {
//			String Message = "Id Not Found";
//			return new ResponseEntity<>(Message, HttpStatus.NOT_FOUND);
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//					.body("An Error Occured While Getting the Image");
//		}
//	}

//	@GetMapping("/getaddress/{userId}")
//	public ResponseEntity<?> getAddressById(@PathVariable Long userId) {
//	    try {
//	        // Fetch the address DTO from the service
//	        AddressDto addressDto = new AddressDto();
//	        AddressDto dto = this.userService.getAddressById(addressDto, userId);
//
//	        // Check if the DTO contains valid data
//	        if (isAddressDtoEmpty(dto)) {
//	            return new ResponseEntity<>("Address details not available", HttpStatus.OK);
//	        }
//
//	        return new ResponseEntity<>(dto, HttpStatus.OK);
//	    } catch (RuntimeException e) {
//	        // Handle specific runtime exceptions, such as not found
//	        return new ResponseEntity<>("ID Not Found", HttpStatus.NOT_FOUND);
//	    } catch (Exception e) {
//	        // Handle any other exceptions
//	        return new ResponseEntity<>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
//	    }
//	}
//
//	// Helper method to check if the AddressDto is empty
//	private boolean isAddressDtoEmpty(AddressDto dto) {
//	    return dto.getAddressLine() == null && dto.getCity() == null &&
//	           dto.getPincode() == null && dto.getState() == null;
//	}

	@GetMapping("/getprofile/{userId}")
	public ResponseEntity<?> getUserProfile(@PathVariable Long userId) {
		try {
			UserProfileEditDto userProfileDto = userService.getUserProfileById(userId);
			return new ResponseEntity<>(userProfileDto, HttpStatus.OK);
		} catch (RuntimeException e) {
			return new ResponseEntity<>("Profile Not Found The User For User Id :" + userId, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/editprofile/{userId}")
	public ResponseEntity<?> editProfile(@RequestBody UserProfileEditDto userProfileEditDto,
			@PathVariable Long userId) {
		try {
			this.userService.editProfile(userProfileEditDto, userId);
			String message = "Details Are Updated Successfully For The User Id:";
			return new ResponseEntity<>(message + userId, HttpStatus.OK);
		} catch (RuntimeException e) {
			return new ResponseEntity<>("Profile Not Found For The User With The Id:" + userId, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("Internal Server error", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getallusers")
	public ResponseEntity<?> getAll() {
		try {
			List<User> list = this.userService.getAll();

			if (list == null || list.isEmpty()) {
				return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
			} else {
				return new ResponseEntity<>(list, HttpStatus.OK);
			}
		} catch (Exception e) {
			return new ResponseEntity<>("Error fetching users: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

//	@PutMapping("/add/amount/{userId}")
//	public ResponseEntity<?> addAmount(@RequestParam Double amount, @PathVariable Long userId) {
//		try {
//			this.userService.addBalance(amount, userId);
//			return new ResponseEntity<>("Amount Added Successfully Added To the User Wallet With User Id: " + userId,
//					HttpStatus.OK);
//		} catch (NoSuchElementException e) {
//			return new ResponseEntity<>("Error: User not found with ID: " + userId, HttpStatus.NOT_FOUND);
//		} catch (Exception e) {
//			return new ResponseEntity<>("An unexpected error occurred: " + e.getMessage(),
//					HttpStatus.INTERNAL_SERVER_ERROR);
//		}
//	}

	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<?> deleteUser(@PathVariable Long userId) {
		try {
			userService.deleteUser(userId);
			return new ResponseEntity<>("User Deleted Successfully", HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("User Not Found with ID: " + userId, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while deleting the user", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/adddeliverypartner/{userId}")
	public ResponseEntity<?> addDeliveryPartner(@RequestBody DeliveryPartnerDto deliveryPartnerDto,
			@PathVariable Long userId) {
		DeliveryPartnerDto dto = this.userService.editDeliveryPartner(deliveryPartnerDto, userId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@GetMapping("/getallusers/{role}")
	public ResponseEntity<?> getAllUsersByRole(@PathVariable Role role) {
		List<UsersGetAllDto> dto = this.userService.getUsersByRole(role);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

}
