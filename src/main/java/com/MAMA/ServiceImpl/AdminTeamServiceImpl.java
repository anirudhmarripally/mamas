package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.AdminTeamEntity;
import com.MAMA.Models.User;
import com.MAMA.Models.Vendor;
import com.MAMA.Paylods.AdminTeamDto;
import com.MAMA.Repo.AdminTeamRepo;
import com.MAMA.Repo.UserRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.AdminTeamService;
import com.Util.ResourceNotFoundException;

@Service
public class AdminTeamServiceImpl implements AdminTeamService {
	@Autowired
	AdminTeamRepo adminRepo;

	@Autowired
	VendorRepo vendorRepo;

//	@Override
//	public AdminTeamEntity addTeam(AdminTeamEntity adminTeam, Long userId) {
//		User user = this.userRepo.findById(userId)
//				.orElseThrow(() -> new ResourceNotFoundException("user id not found"));
//		adminTeam.setUserId(userId);
//		return this.adminRepo.save(adminTeam);
//	}

	@Override
	public List<AdminTeamEntity> getAllByVendorId(Long vendorId) {
		List<AdminTeamEntity> list = this.adminRepo.findByVendorId(vendorId);
		return list;
	}

	@Override
	public AdminTeamDto editAdmin(AdminTeamDto adminTeamDto, Long teamId) {
		AdminTeamEntity entity = this.adminRepo.findById(teamId)
				.orElseThrow(() -> new ResourceNotFoundException("id not found"));
		if (adminTeamDto.getDescription() != null) {
			entity.setDescription(adminTeamDto.getDescription());
		}
		if (adminTeamDto.getDesignation() != null) {
			entity.setDesignation(adminTeamDto.getDesignation());
		}
		if (adminTeamDto.getImage() != null) {
			entity.setImage(adminTeamDto.getImage());
		}
		if (adminTeamDto.getName() != null) {
			entity.setName(adminTeamDto.getName());
		}
		AdminTeamEntity updatedEntity = this.adminRepo.save(entity);
		AdminTeamDto dto = new AdminTeamDto();

		dto.setDescription(updatedEntity.getDescription());
		dto.setDesignation(updatedEntity.getDesignation());
		dto.setImage(updatedEntity.getImage());
		dto.setName(updatedEntity.getName());
		dto.setVendorId(updatedEntity.getVendorId());

		return dto;
	}

	@Override
	public Optional<AdminTeamEntity> getById(Long teamId) {
		Optional<AdminTeamEntity> optional = this.adminRepo.findById(teamId);
		return optional;
	}

	@Override
	public void deleteById(Long teamId) {
		Optional<AdminTeamEntity> opt = this.adminRepo.findById(teamId);
		if (opt.isPresent()) {
			this.adminRepo.deleteById(teamId);

		} else {
			throw new ResourceNotFoundException("user Not Found");
		}

	}

	@Override
	public AdminTeamEntity teamAdd(Long vendorId, AdminTeamEntity teamEntity) {
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor not found with id: "+vendorId));
		teamEntity.setVendorId(vendorId);
		return adminRepo.save(teamEntity);
	}

}
