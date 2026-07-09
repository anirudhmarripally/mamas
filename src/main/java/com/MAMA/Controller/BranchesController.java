package com.MAMA.Controller;

import java.util.ArrayList;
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

import com.MAMA.Models.Branches;
import com.MAMA.Paylods.BranchEditDto;
import com.MAMA.Paylods.BranchesGetIdDto;
import com.MAMA.Service.BranchesService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/branch")

public class BranchesController {

	@Autowired
	BranchesService branchesService;

	@PostMapping("/addbranch")
	public ResponseEntity<Branches> addBranch(@RequestBody Branches branch) {
		Branches addedBranch = this.branchesService.addBranch(branch);
		if (addedBranch != null) {
			return new ResponseEntity<>(addedBranch, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@GetMapping("/latest")
	public ResponseEntity<?> getLatestBranch() {
		Optional<BranchesGetIdDto> latestBranchOptional = branchesService.getLatestId();

		if (latestBranchOptional.isPresent()) {
			return new ResponseEntity<>(latestBranchOptional.get(), HttpStatus.OK);
		} else {
			String Message = "There is no Branch is Present in The Table";
			return new ResponseEntity<>(Message, HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping("/all")
	public ResponseEntity<?> getall() {
		List<Branches> branch = this.branchesService.getall();

		if (branch == null) {
			return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(branch, HttpStatus.OK);
		}
	}

	@PutMapping("/edit/{branchId}")
	public ResponseEntity<?> editBranch(@RequestBody BranchEditDto branchEditDto, @PathVariable Long branchId) {
		try {
			branchesService.editBranch(branchEditDto, branchId);
			return new ResponseEntity<>("Branch Edited Successfully with Id: " + branchId, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			String message = "Branch Id Not Found";
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while editing the Branch.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/{branchId}")
	public ResponseEntity<?> deleteBranch(@PathVariable Long branchId) {
		try {
			boolean isDeleted = this.branchesService.deleteBranch(branchId);
			if (isDeleted) {
				String message = "Branch with Id: " + branchId + " is Deleted Successfully";
				return new ResponseEntity<>(message, HttpStatus.OK);
			} else {
				String message = "Failed to delete branch with Id: " + branchId;
				return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (ResourceNotFoundException e) {
			String message = "Branch with Id: " + branchId + " not found";
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			String message = "An unexpected error occurred while deleting Branch with Id: " + branchId;
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getbyid/{branchId}")
	public ResponseEntity<?> getById(@PathVariable Long branchId) {
		try {
			BranchEditDto dto = this.branchesService.getById(branchId);
			if (dto == null) {
				return new ResponseEntity<>("No Branch in The Database to Show with Id:" + branchId,
						HttpStatus.NOT_FOUND);
			} else {
				return new ResponseEntity<>(dto, HttpStatus.OK);
			}
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>("No Branch in The Database to Show with Id:" + branchId, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>("An unexpected error occurred: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
