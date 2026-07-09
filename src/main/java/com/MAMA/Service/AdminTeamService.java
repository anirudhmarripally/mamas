package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.AdminTeamEntity;
import com.MAMA.Paylods.AdminTeamDto;

public interface AdminTeamService {

//	AdminTeamEntity addTeam(AdminTeamEntity adminTeam, Long userId);

	List<AdminTeamEntity> getAllByVendorId(Long vendorId);

	AdminTeamDto editAdmin(AdminTeamDto adminTeamDto, Long teamId);

	Optional<AdminTeamEntity> getById(Long teamId);
	
	void deleteById(Long teamId);

	AdminTeamEntity teamAdd(Long vendorId, AdminTeamEntity teamEntity);

}
