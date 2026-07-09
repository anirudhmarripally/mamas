package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.AdminBannerEntity;
import com.MAMA.Paylods.AdminBannerDto;

public interface AdminBannerService {



	Optional<AdminBannerEntity> getById(Long bannerId);

	AdminBannerDto editById(AdminBannerDto adminBannerDto, Long bannerId);

	List<AdminBannerEntity> getAll();

	boolean deleteByBannerId(Long bannerId);

//	AdminBannerEntity registerAdminBannerEntity(Long userId, AdminBannerEntity adminBannerEntity);

//	AdminBannerEntity getByUserId(Long userId);

	AdminBannerEntity addBanner(Long vendorId, AdminBannerEntity adminBanner);

	AdminBannerEntity getBannerByVendorId(Long vendorId);

}
