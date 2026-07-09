package com.MAMA.Controller;

import java.util.List;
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
import org.springframework.web.server.ResponseStatusException;

import com.MAMA.Models.AdminAboutUs;
import com.MAMA.Models.Vendor;
import com.MAMA.Paylods.AdminAboutUsDto;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.AdminAboutUsService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/aboutus")

public class AdminAboutUsController {

//
//	private final AdminAboutUsService adminService;
//	   public AdminAboutUsController(AdminAboutUsService adminService) {
//	        this.adminService = adminService;
//	    }
//	
//	
//	   
//	   @Autowired 
//	   VendorRepo vendorRepo;

//	@PostMapping("/add/{userId}")
//	public ResponseEntity<?> addAbouUs(@RequestBody AdminAboutUs adminAboutUs, @PathVariable Long userId) {
//		AdminAboutUs about = this.adminService.addAboutUs(adminAboutUs, userId);
//		return new ResponseEntity<>(about, HttpStatus.OK);
//	}

//	   @PostMapping("/add/{vendorId}")
//	    public ResponseEntity<AdminAboutUs> addAdminAboutUsForUser(
//	            @PathVariable Long vendorId,
//	            @RequestBody AdminAboutUs adminAboutUsRequest
//	    ) {
//	        // 1. Fetch the User or fail
////	       
//		   Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Vendor with Id" + vendorId + " not found"));
//
//	        // 2. Associate and save
//	        adminAboutUsRequest.setVendor(vendor);
//	        AdminAboutUs saved = adminService.registerAdminAboutUs(vendorId, adminAboutUsRequest);
//
//	        // 3. Return 201 CREATED with the saved vendor
//	        return ResponseEntity
//	                .status(HttpStatus.CREATED)
//	                .body(saved);
//	    }   

//	@PutMapping("/edit/{aboutUsId}")
//	public ResponseEntity<?> editById(@RequestBody AdminAboutUsDto adminAboutUsDto, @PathVariable Long aboutUsId) {
//		AdminAboutUsDto dto = this.adminService.editById(adminAboutUsDto, aboutUsId);
//		return new ResponseEntity<>(dto, HttpStatus.OK);
//	}
//	
//
//    @GetMapping("/getAll")
//    public ResponseEntity<List<AdminAboutUs>> getAll() {
//        return ResponseEntity.ok(adminService.getAll());
//    }
//
//    
//    
//    
//    @GetMapping("/user/{userId}")
//    public ResponseEntity<AdminAboutUs> getByUserId(@PathVariable Long userId) {
//    	AdminAboutUs aboutUs = adminService.getByUserId(userId);
//        return ResponseEntity.ok(aboutUs);
//    }

	@Autowired
	private VendorRepo vendorRepo;

	@Autowired
	private AdminAboutUsService adminService;

	@PostMapping("/add/{vendorId}")
	public ResponseEntity<AdminAboutUs> addAdminAboutUsForUser(@PathVariable Long vendorId,
			@RequestBody AdminAboutUs adminAboutUsRequest) {
		// 1. Fetch the vendor or throw exception if not found
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vendor with ID " + vendorId + " not found"));

		// 2. Associate vendor with AboutUs
		adminAboutUsRequest.setVendor(vendor);

		// 3. Save the AdminAboutUs
		AdminAboutUs saved = adminService.registerAdminAboutUs(vendorId, adminAboutUsRequest);

		// 4. Return CREATED response with saved data
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@GetMapping("/get/{aboutUsId}")
	public ResponseEntity<?> getById(@PathVariable Long aboutUsId) {
		Optional<AdminAboutUs> optional = this.adminService.getById(aboutUsId);
		return new ResponseEntity<>(optional, HttpStatus.OK);
	}
	@DeleteMapping("/delete/{aboutUsId}")
    public ResponseEntity<?> deleteByAboutUsId(@PathVariable Long aboutUsId){
    	boolean isDeleted = adminService.deleteByAboutUsId(aboutUsId);
    	if(isDeleted) {
    		return new ResponseEntity<>("Deleted successfully with id: "+aboutUsId,HttpStatus.OK);
    	}else {
    		return new ResponseEntity<>("failed to delete",HttpStatus.BAD_REQUEST);
    	}
    }
	@PutMapping("gopi/{id}")
    public ResponseEntity<AdminAboutUs> update(@PathVariable Long id, @RequestBody AdminAboutUs aboutUs) {
        return ResponseEntity.ok(adminService.update(id, aboutUs));
    }
	@GetMapping("/{vendorId}")
	public ResponseEntity<?> getByVendorId(@PathVariable Long vendorId){
		AdminAboutUs aboutUs = adminService.getByVendorId(vendorId);
		return ResponseEntity.ok(aboutUs);
	}
}
