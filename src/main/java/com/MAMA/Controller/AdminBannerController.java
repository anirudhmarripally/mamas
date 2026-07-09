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

import com.MAMA.Models.AdminBannerEntity;
import com.MAMA.Models.User;
import com.MAMA.Models.Vendor;
import com.MAMA.Paylods.AdminBannerDto;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Service.AdminBannerService;
import com.MAMA.Service.VendorService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/banner")

public class AdminBannerController {

	
	
	private final AdminBannerService adminBannerService;
	   public AdminBannerController(AdminBannerService adminBannerService) {
	        this.adminBannerService = adminBannerService;
	    }
	
	   @Autowired
	    private UserRepo userRepository;
	   
	   @PostMapping("/add/{vendorId}")
	   public ResponseEntity<?> addBanner(@PathVariable Long vendorId, @RequestBody AdminBannerEntity adminBanner){
		   AdminBannerEntity admin = adminBannerService.addBanner(vendorId,adminBanner);
		   return new ResponseEntity<>(admin,HttpStatus.CREATED);
	   }
	   
//	   @PostMapping("/add/{userId}")
//	    public ResponseEntity<AdminBannerEntity> addAdminBannerEntityForUser(
//	            @PathVariable Long userId,
//	            @RequestBody AdminBannerEntity adminBannerEntityRequest
//	    ) {
//	        // 1. Fetch the User or fail
//	        User user = userRepository.findById(userId)
//	            .orElseThrow(() -> new ResponseStatusException(
//	                HttpStatus.NOT_FOUND,
//	                "User with ID " + userId + " not found"
//	            ));
//
//	        // 2. Associate and save
//	        adminBannerEntityRequest.setUser(user);
//	        AdminBannerEntity saved = adminBannerService.registerAdminBannerEntity(userId, adminBannerEntityRequest);
//
//	        // 3. Return 201 CREATED with the saved vendor
//	        return ResponseEntity
//	                .status(HttpStatus.CREATED)
//	                .body(saved);
//	    }
//	   

//	@PostMapping("/add/{userId}")
//	public ResponseEntity<?> addBanner(@RequestBody AdminBannerEntity adminBannerEntity, @PathVariable Long userId) {
//
//		AdminBannerEntity entity = this.adminBannerService.addBanner(adminBannerEntity, userId);
//		return new ResponseEntity<>(entity, HttpStatus.OK);
//	}

	@GetMapping("/getbyid/{bannerId}")
	public ResponseEntity<?> getById(@PathVariable Long bannerId) {
		Optional<AdminBannerEntity> admin = this.adminBannerService.getById(bannerId);
		return new ResponseEntity<>(admin, HttpStatus.OK);

	}

	@PutMapping("/edit/{bannerId}")
	public ResponseEntity<?> editById(@RequestBody AdminBannerDto adminBannerDto, @PathVariable Long bannerId) {
		AdminBannerDto dto = this.adminBannerService.editById(adminBannerDto, bannerId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@GetMapping("/getall")
	public ResponseEntity<?> getAll() {
		List<AdminBannerEntity> list = this.adminBannerService.getAll();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
	@DeleteMapping("/delete/{bannerId}")
	public ResponseEntity<?> deleteByBannerId(@PathVariable Long bannerId){
	   	boolean isDeleted = adminBannerService.deleteByBannerId(bannerId);
	   	if(isDeleted) {
	   		return new ResponseEntity<>("Deleted successfully with id: "+bannerId,HttpStatus.OK);
	   	}else {
	   		return new ResponseEntity<>("failed to delete",HttpStatus.BAD_REQUEST);
	   	}
	 }

//	  @GetMapping("/user/{userId}")
//	    public ResponseEntity<AdminBannerEntity> getByUserId(@PathVariable Long userId) {
//		  AdminBannerEntity adminBannerEntity = adminBannerService.getByUserId(userId);
//	        return ResponseEntity.ok(adminBannerEntity);
//	    }
	@GetMapping("/vendor/{vendorId}")
	public ResponseEntity<AdminBannerEntity> getBannerByVendorId(@PathVariable Long vendorId){
		AdminBannerEntity admin = adminBannerService.getBannerByVendorId(vendorId);
		return ResponseEntity.ok(admin);
	}
}
