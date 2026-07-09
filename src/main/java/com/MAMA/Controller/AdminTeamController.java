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

import com.MAMA.Models.AdminTeamEntity;
import com.MAMA.Paylods.AdminTeamDto;
import com.MAMA.Service.AdminTeamService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/adminteam")

public class AdminTeamController {
	@Autowired
	AdminTeamService adminTeamService;
	
	@PostMapping("/addteam/{vendorId}")
	public ResponseEntity<AdminTeamEntity> teamAdd(@PathVariable Long vendorId,@RequestBody AdminTeamEntity teamEntity){
		AdminTeamEntity entity = adminTeamService.teamAdd(vendorId,teamEntity);
		return new ResponseEntity<>(entity,HttpStatus.CREATED);
	}

//	@PostMapping("/add/{userId}")
//	public ResponseEntity<?> addTeam(@RequestBody AdminTeamEntity adminTeam, @PathVariable Long userId) {
//		AdminTeamEntity entity = this.adminTeamService.addTeam(adminTeam, userId);
//		return new ResponseEntity<>(entity, HttpStatus.OK);
//
//	}

	@GetMapping("/getall/{vendorId}")
	public ResponseEntity<?> getAll(@PathVariable Long vendorId) {
		List<AdminTeamEntity> list = this.adminTeamService.getAllByVendorId(vendorId);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	@PutMapping("/editbyid/{teamId}")
	public ResponseEntity<?> editById(@RequestBody AdminTeamDto adminTeamDto, @PathVariable Long teamId) {
		AdminTeamDto dto = this.adminTeamService.editAdmin(adminTeamDto, teamId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{teamId}")
	public ResponseEntity<?> deleteById(@PathVariable Long teamId) {
		this.adminTeamService.deleteById(teamId);
		return new ResponseEntity<>("deleted Successfully", HttpStatus.OK);
	}

	@GetMapping("/getbyid/{teamId}")
	public ResponseEntity<?> getById(@PathVariable Long teamId) {
		Optional<AdminTeamEntity> opt = this.adminTeamService.getById(teamId);
		return new ResponseEntity<>(opt, HttpStatus.OK);
	}

}
