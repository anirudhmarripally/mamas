package com.MAMA.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.MAMA.Models.AdminTeamEntity;

public interface AdminTeamRepo extends JpaRepository<AdminTeamEntity, Long> {

//	@Query(value = "SELECT * FROM admin_team_table WHERE user_id = :userId", nativeQuery = true)
//	List<AdminTeamEntity> findByUserId(Long userId);

	List<AdminTeamEntity> findByVendorId(Long vendorId);

}
