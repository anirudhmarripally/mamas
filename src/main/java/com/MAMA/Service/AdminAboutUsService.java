package com.MAMA.Service;

import java.util.List;

import java.util.Optional;

import com.MAMA.Models.AdminAboutUs;
import com.MAMA.Paylods.AdminAboutUsDto;

public interface AdminAboutUsService {



	Optional<AdminAboutUs> getById(Long aboutUsId);
//
//	AdminAboutUsDto editById(AdminAboutUsDto adminAboutUsDto, Long aboutUsId);
//	
	  List<AdminAboutUs> getAll();
	    AdminAboutUs update(Long id, AdminAboutUs updated);
//
		boolean deleteByAboutUsId(Long aboutUsId);

		AdminAboutUs registerAdminAboutUs(Long vendorId, AdminAboutUs adminAboutUsRequest);
		AdminAboutUs getByVendorId(Long vendorId);

//		AdminAboutUs getByUserId(Long userId);

}
