package com.MAMA.ServiceImpl;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.MAMA.Models.AdminAboutUs;
import com.MAMA.Models.Vendor;
import com.MAMA.Repo.AdminAboutUsRepo;
import com.MAMA.Service.AdminAboutUsService;
import com.Util.ResourceNotFoundException;


@Service
public class AdminAboutUsServiceImpl implements AdminAboutUsService {
 
	@Autowired
	  private  AdminAboutUsRepo aboutUsRepo;
//	    private final VendorRepo vendorRepo;
//
//	    public AdminAboutUsServiceImpl(AdminAboutUsRepo aboutUsRepo,
//	                             VendorRepo vendorRepo) {
//	        this.aboutUsRepo = aboutUsRepo;
////	        this.userRepo = userRepo;
//	        this.vendorRepo = vendorRepo;
//	    }

//	@Override
//	public AdminAboutUs addAboutUs(AdminAboutUs adminAboutUs, Long userId) {
//		User user = this.userRepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
//		adminAboutUs.setUserId(userId);
//		return aboutUsRepo.save(adminAboutUs);
//	}
	
	
//
	@Override
	public Optional<AdminAboutUs> getById(Long aboutUsId) {
		Optional<AdminAboutUs> opt = this.aboutUsRepo.findById(aboutUsId);
		return opt;
	}
//
//	@Override
//	public AdminAboutUsDto editById(AdminAboutUsDto adminAboutUsDto, Long aboutUsId) {
//		AdminAboutUs entity = this.aboutUsRepo.findById(aboutUsId)
//				.orElseThrow(() -> new ResourceNotFoundException("Banner Not Found With The Id"));
//		if (adminAboutUsDto.getAboutUs() != null) {
//			entity.setAboutUs(adminAboutUsDto.getAboutUs());
//		}
//		if (adminAboutUsDto.getImage() != null) {
//			entity.setImage(adminAboutUsDto.getImage());
//		}
//
//		AdminAboutUs updatedEntity = this.aboutUsRepo.save(entity);
//		AdminAboutUsDto dto = new AdminAboutUsDto();
//
//		dto.setAboutUs(updatedEntity.getAboutUs());
//		dto.setImage(updatedEntity.getImage());
//		dto.setImage1(updatedEntity.getImage1());
//		dto.setImage2(updatedEntity.getImage2());
//		dto.setImage3(updatedEntity.getImage3());
//		dto.setImage4(updatedEntity.getImage4());
//		dto.setMission(updatedEntity.getMission());
//		dto.setVision(updatedEntity.getVision());
//		return dto;
//	}
//	
	  @Override
	    public List<AdminAboutUs> getAll() {
	        return aboutUsRepo.findAll();
	    }
//
	    @Override
	    public AdminAboutUs update(Long id, AdminAboutUs updated) {
	        AdminAboutUs existing = aboutUsRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("AdminAboutUs not found"));

			if (updated.getAboutUs() != null) {
				existing.setAboutUs(updated.getAboutUs());
			}
			if (updated.getImage() != null) {
				existing.setImage(updated.getImage());
			}
			if (updated.getImage1() != null) {
				existing.setImage1(updated.getImage1());
			}
			if (updated.getImage2() != null) {
				existing.setImage2(updated.getImage2());
			}
			if (updated.getImage3() != null) {
				existing.setImage3(updated.getImage3());
			}
			if (updated.getImage4() != null) {
				existing.setImage4(updated.getImage4());
			}
			if (updated.getMission() != null) {
				existing.setMission(updated.getMission());
			}
			if (updated.getVision() != null) {
				existing.setVision(updated.getVision());
			}
	       
	       

	        return aboutUsRepo.save(existing);
	    }
	    
	    @Override
	    public boolean deleteByAboutUsId(Long aboutUsId) {
	    	aboutUsRepo.findById(aboutUsId).orElseThrow(() -> new ResourceNotFoundException("invalid id"));
	    	aboutUsRepo.deleteById(aboutUsId);
	    	return true;
	    }

	    public AdminAboutUs registerAdminAboutUs(Long vendorId, AdminAboutUs adminAboutUs) {
	        // Check if this vendor already has an AboutUs (optional if needed)
	        Optional<AdminAboutUs> existing = aboutUsRepo.findByVendorVendorId(vendorId);
	        if (existing.isPresent()) {
	            throw new ResponseStatusException(HttpStatus.CONFLICT, "Vendor already has an AboutUs entry.");
	        }

	        // Save the AboutUs
	        return aboutUsRepo.save(adminAboutUs);
	    }
//		   @Override
//		    public AdminAboutUs getByUserId(Long userId) {
//		        // Optional: verify user exists (otherwise repo will just return empty)
//		        vendorRepo.findById(userId)
//		            .orElseThrow(() -> new RuntimeException("User not found"));
//
//		        return aboutUsRepo
//		            .findByUserUserId(userId)
//		            .orElseThrow(() -> new RuntimeException(
//		                "aboutUsRepo not found for userId " + userId));
//		    }
		@Override
		public AdminAboutUs getByVendorId(Long vendorId) {
			AdminAboutUs admin = aboutUsRepo.findByVendorVendorId(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
			return admin;
		}
		

}
