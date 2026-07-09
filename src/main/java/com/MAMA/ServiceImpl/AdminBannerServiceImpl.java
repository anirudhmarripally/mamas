package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.MAMA.Models.AdminBannerEntity;
import com.MAMA.Models.Vendor;
import com.MAMA.Paylods.AdminBannerDto;
import com.MAMA.Repo.AdminBannerRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.AdminBannerService;
import com.Util.ResourceNotFoundException;

@Service

public class AdminBannerServiceImpl implements AdminBannerService {
	
	private final AdminBannerRepo adminBannerRepo;

	private final VendorRepo vendorRepo;
//	private final UserRepo userRepo;
	
	  public AdminBannerServiceImpl(AdminBannerRepo adminBannerRepo,
              VendorRepo vendorRepo) {
      this.adminBannerRepo = adminBannerRepo;
//      this.userRepo = userRepository;
      this.vendorRepo = vendorRepo;
}
	
//
//	@Override
//	public AdminBannerEntity addBanner(AdminBannerEntity adminBannerEntity, Long userId) {
//		User user = this.userRepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
//
//		adminBannerEntity.setUserId(userId);
//
//		return adminBannerRepo.save(adminBannerEntity);
//	}

	

    
	@Override
	public Optional<AdminBannerEntity> getById(Long bannerId) {
		Optional<AdminBannerEntity> entity = this.adminBannerRepo.findById(bannerId);
		return entity;
	}

	@Override
	public AdminBannerDto editById(AdminBannerDto adminBannerDto, Long bannerId) {
		AdminBannerEntity entity = this.adminBannerRepo.findById(bannerId)
				.orElseThrow(() -> new ResourceNotFoundException("Banner Not Found With The Id"));

		if (adminBannerDto.getCompanyBanner() != null) {
			entity.setCompanyBanner(adminBannerDto.getCompanyBanner());
		}
		if (adminBannerDto.getCompanyLogo() != null) {
			entity.setCompanyLogo(adminBannerDto.getCompanyLogo());
		}
		if (adminBannerDto.getCompanyName() != null) {
			entity.setCompanyName(adminBannerDto.getCompanyName());
		}
		if (adminBannerDto.getEstablishedYear() != null) {
			entity.setEstablishedYear(adminBannerDto.getEstablishedYear());
		}
		if (adminBannerDto.getFacebookImage() != null) {
			entity.setFacebookImage(adminBannerDto.getFacebookImage());
		}
		if (adminBannerDto.getFacebookLink() != null) {
			entity.setFacebookLink(adminBannerDto.getFacebookLink());
		}
		if (adminBannerDto.getInstagramImage() != null) {
			entity.setInstagramImage(adminBannerDto.getInstagramImage());
		}
		if (adminBannerDto.getInstagramLink() != null) {
			entity.setInstagramLink(adminBannerDto.getInstagramLink());
		}
		if (adminBannerDto.getTwitterImage() != null) {
			entity.setTwitterImage(adminBannerDto.getTwitterImage());
		}
		if (adminBannerDto.getTwitterLink() != null) {
			entity.setTwitterLink(adminBannerDto.getTwitterLink());
		}
		if (adminBannerDto.getWhatsappImage() != null) {
			entity.setWhatsappImage(adminBannerDto.getWhatsappImage());
		}
		if (adminBannerDto.getWhatsappLink() != null) {
			entity.setWhatsappLink(adminBannerDto.getWhatsappLink());
		}

		AdminBannerEntity updatedEntity = this.adminBannerRepo.save(entity);

		AdminBannerDto adminDto = new AdminBannerDto();

		adminDto.setCompanyBanner(updatedEntity.getCompanyBanner());
		adminDto.setCompanyLogo(updatedEntity.getCompanyLogo());
		adminDto.setCompanyName(updatedEntity.getCompanyName());
		adminDto.setEstablishedYear(updatedEntity.getEstablishedYear());
		adminDto.setFacebookImage(updatedEntity.getFacebookImage());
		adminDto.setFacebookLink(updatedEntity.getFacebookLink());
		adminDto.setInstagramImage(updatedEntity.getInstagramImage());
		adminDto.setInstagramLink(updatedEntity.getInstagramLink());
		adminDto.setTwitterImage(updatedEntity.getTwitterImage());
		adminDto.setTwitterLink(updatedEntity.getTwitterLink());
		adminDto.setWhatsappImage(updatedEntity.getWhatsappImage());
		adminDto.setWhatsappLink(updatedEntity.getWhatsappLink());

		return adminDto;
	}

	@Override
	public List<AdminBannerEntity> getAll() {
		List<AdminBannerEntity> list = this.adminBannerRepo.findAll();
		return list;
	}
	@Override
	public boolean deleteByBannerId(Long bannerId) {
		adminBannerRepo.findById(bannerId).orElseThrow(() -> new ResourceNotFoundException("Invalid Id"));
		adminBannerRepo.deleteById(bannerId);
		return true;
	}


//
//	@Override
//	public AdminBannerEntity registerAdminBannerEntity(Long userId, AdminBannerEntity adminBannerEntity) {
//		 User user = userRepo.findById(userId)
//		            .orElseThrow(() -> new RuntimeException("User not found"));
//
//		        // Prevent multiple vendors for same user
//		        if (adminBannerRepo.findByUserUserId(userId).isPresent()) {
//		            throw new RuntimeException("banner already exists for this user");
//		        }
//
//		        adminBannerEntity.setUser(user);
//		        return adminBannerRepo.save(adminBannerEntity);
//	}
//	
//	
//	 @Override
//	    public AdminBannerEntity getByUserId(Long userId) {
//	        // Optional: verify user exists (otherwise repo will just return empty)
//	        userRepo.findById(userId)
//	            .orElseThrow(() -> new RuntimeException("User not found"));
//
//	        return adminBannerRepo
//	            .findByUserUserId(userId)
//	            .orElseThrow(() -> new RuntimeException(
//	                "Vendor not found for userId " + userId));
//	    }

	@Override
	public AdminBannerEntity addBanner(Long vendorId, AdminBannerEntity adminBanner) {
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor not found with id: "+vendorId));
		adminBanner.setVendor(vendor);
		return adminBannerRepo.save(adminBanner);
	}

	@Override
	public AdminBannerEntity getBannerByVendorId(Long vendorId) {
		AdminBannerEntity admin = adminBannerRepo.findByVendorVendorId(vendorId)
				.orElseThrow(() -> new ResourceNotFoundException("vendor not found with id: "+vendorId));
		return admin;
	}

}
