package com.MAMA.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Helper.EnumCollections.AddressCategory;
import com.MAMA.Models.Addresses;
import com.MAMA.Paylods.AddressesViewDto;
import com.MAMA.Service.AddressesService;
import com.MAMA.Service.UserRegisterService;
import com.Util.ResourceNotFoundException.UserNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/addresses")

public class AddressesController {

	@Autowired
	AddressesService addressesService;

	@Autowired
	UserRegisterService userRegisterService;

	@PostMapping("/add/{userId}")
	public ResponseEntity<?> addAddressById(@RequestBody Addresses addresses, @PathVariable Long userId) {
		try {
			Addresses address = this.addressesService.addAddressById(addresses, userId);

			Map<String, Object> response = new HashMap<>();
			response.put("addressId", address.getAddressId());
			response.put("location", address.getLocation());
			response.put("addressLine", address.getAddressLine());
			response.put("landMark", address.getLandMark());
			response.put("city", address.getCity());
			response.put("state", address.getState());
			response.put("pincode", address.getPincode());
			response.put("userId", address.getUserId());
			response.put("categoree", address.getCategoree());
			return new ResponseEntity<>(response, HttpStatus.OK);
//	        return new ResponseEntity<>("Address Added For The User With Userid: " + userId, HttpStatus.OK);
		} catch (UserNotFoundException e) {
			return new ResponseEntity<>("User Not Found with User ID: " + userId, HttpStatus.NOT_FOUND);
		}
	}

//	@DeleteMapping("/delete/{userId}/{addressId}")
//	public ResponseEntity<String> deleteAddress(@PathVariable Long userId, @PathVariable Long addressId) {
//	    
//	    try {
//	        boolean isDeleted = addressesService.deleteAddress(addressId, userId);
//	        
//	        if (isDeleted) {
//	            return new ResponseEntity<>("Address deleted successfully", HttpStatus.OK);
//	        } else {
//	            return new ResponseEntity<>("Failed to delete address", HttpStatus.BAD_REQUEST);
//	        }
//	    } catch (RuntimeException ex) {
//	        return new ResponseEntity<>("Error: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
//	    } catch (Exception ex) {
//	        return new ResponseEntity<>("An unexpected error occurred: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//	    }
//	}

	@DeleteMapping("/delete/{addressId}")
	public ResponseEntity<?> deleteAddress(@PathVariable Long addressId) {
		boolean isDeleted = this.addressesService.deleteAddress(addressId);
		if (isDeleted) {
			return new ResponseEntity<>("Address deleted successfully", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Failed to delete address", HttpStatus.BAD_REQUEST);
		}
	}

//	@GetMapping("/all/{userId}")
//	public ResponseEntity<?> getAddressesForUser(@PathVariable Long userId) {
//		List<Addresses> list = this.addressesService.getAddressesForUser(userId);
//		
//		if (list.isEmpty()) {
//			return new ResponseEntity<> (new ArrayList<>(), HttpStatus.NOT_FOUND);
//		} else {
//			return new ResponseEntity<> (list, HttpStatus.OK);
//		}
//		
//	}

	@GetMapping("/all/{userId}")
	public ResponseEntity<?> getAddressByUserId(@PathVariable Long userId) {
		List<AddressesViewDto> list = this.addressesService.getAddressesByUserId(userId);

		if (list.isEmpty()) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
		} else {
			return new ResponseEntity<>(list, HttpStatus.OK);
		}
	}

//	@GetMapping("getbyaddressid/{addressId}/{userId}")
//	public ResponseEntity<?> getById(@PathVariable Long addressId, @PathVariable Long userId) {
//		Addresses address = this.addressesService.getAddressById(addressId, userId);
//		return new ResponseEntity<> (address, HttpStatus.OK);
//	}

	@GetMapping("getbyaddressid/{addressId}")
	public ResponseEntity<?> getById(@PathVariable Long addressId) {
		Optional<AddressesViewDto> opt = this.addressesService.getAddressById(addressId);
		if (opt.isPresent()) {
			return new ResponseEntity<>(opt, HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Address Not Present With The Given Id:" + addressId, HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping("/editbyid/{addressId}")
	public ResponseEntity<?> editById(@RequestBody AddressesViewDto addressDto, @PathVariable Long addressId) {
		AddressesViewDto dto = this.addressesService.editById(addressDto, addressId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@GetMapping("/addresscategory")
	public AddressCategory[] getAddressCategory() {
		return AddressCategory.values();
	}

}
