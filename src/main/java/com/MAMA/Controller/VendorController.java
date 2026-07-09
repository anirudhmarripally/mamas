package com.MAMA.Controller;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Vendor;
import com.MAMA.Paylods.LoginDto;

import com.MAMA.Service.VendorService;


@RestController
@RequestMapping("/api/vendors")
public class VendorController {


	@Autowired
	VendorService vendorService;
	
	@PostMapping("/{id}")
	public ResponseEntity<?> createVendor(@PathVariable Long id,@RequestBody Vendor entity) {
		Vendor vendor = vendorService.createVendor(id,entity);
		
		return new ResponseEntity<>(vendor,HttpStatus.CREATED);
	}
	@GetMapping("/{vendorId}")
	public ResponseEntity<?> getVendorById(@PathVariable Long vendorId){
		Vendor vendor = vendorService.getVendorById(vendorId);
		return ResponseEntity.ok(vendor);
	}
	@GetMapping("/getall")
	public ResponseEntity<?> getAllVendors(){
		List<Vendor> vendor = vendorService.getAllVendors();
		return ResponseEntity.ok(vendor);
	}
	@PutMapping("/edit/{vendorId}")
	public ResponseEntity<?> editVendorById(@PathVariable Long vendorId, @RequestBody Vendor updatedVendor){
		Vendor vend = vendorService.editVendorById(vendorId,updatedVendor);
		return ResponseEntity.ok(vend);
	}
	@DeleteMapping("/delete/{vendorId}")
	public ResponseEntity<?> deleteVendorById(@PathVariable Long vendorId){
		vendorService.deleteVendorById(vendorId);
		return new ResponseEntity<>("vendor deleted successfully with id: "+vendorId,HttpStatus.OK);
	}


	 

//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody LoginDto request) {
//        Optional<Vendor> optionalVendor =
//            vendorService.login(request.getUserName(), request.getPassword());
//
//        if (optionalVendor.isPresent()) {
//            Vendor vendor = optionalVendor.get();
//            vendor.setPassword(null);  // hide password
//            return ResponseEntity.ok(vendor);
//        } else {
//            return ResponseEntity.status(401).body("Invalid username or password");
//        }
//    }
	
}
