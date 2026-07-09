package com.MAMA.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.Branches;
import com.MAMA.Paylods.BranchEditDto;
import com.MAMA.Paylods.BranchesGetIdDto;
import com.MAMA.Repo.BranchesRepo;
import com.MAMA.Service.BranchesService;
import com.Util.ResourceNotFoundException;

@Service
public class BranchesServiceImpl implements BranchesService {
	@Autowired
	BranchesRepo branchesRepo;

	@Override
	public Branches addBranch(Branches branches) {
		return branchesRepo.save(branches);
	}

	@Override
	public Optional<BranchesGetIdDto> getLatestId() {
		Optional<Branches> latestBranchOptional = branchesRepo.findFirstByOrderByBranchIdDesc();
		if (latestBranchOptional.isPresent()) {
			Branches latestBranch = latestBranchOptional.get();
			BranchesGetIdDto branchIdDTO = new BranchesGetIdDto();
			branchIdDTO.setBranchId(latestBranch.getBranchId());
			return Optional.of(branchIdDTO);
		} else {
			return Optional.empty();
		}
	}

	@Override
	public boolean deleteBranch(Long branchId) {
		Optional<Branches> branch = this.branchesRepo.findById(branchId);

		if (branch.isPresent()) {
			branchesRepo.deleteById(branchId);
			return true;
		} else {
			throw new ResourceNotFoundException("Branch with Branch Id: " + branchId + " Not Found");
		}
	}

	@Override
	public BranchEditDto getById(Long branchId) {
		Branches branch = this.branchesRepo.findById(branchId)
				.orElseThrow(() -> new RuntimeException("Branch Not Found With The Id: " + branchId));
		return convertToDto(branch);
	}

	private BranchEditDto convertToDto(Branches branch) {
		BranchEditDto dto = new BranchEditDto();
		dto.setAddress(branch.getAddress());
		dto.setBranchHeadName(branch.getBranchHeadName());
		dto.setLandmark(branch.getLandmark());
		dto.setPincode(branch.getPincode());
		dto.setState(branch.getState());
		return dto;
	}

	@Override
	public BranchEditDto editBranch(BranchEditDto branchEditDto, Long branchId) {
		Optional<Branches> optional = this.branchesRepo.findById(branchId);

		if (optional.isPresent()) {
			Branches branch = optional.get();

			if (branchEditDto.getAddress() != null) {
				branch.setAddress(branchEditDto.getAddress());
			}
			if (branchEditDto.getBranchHeadName() != null) {
				branch.setBranchHeadName(branchEditDto.getBranchHeadName());
			}
			if (branchEditDto.getLandmark() != null) {
				branch.setLandmark(branchEditDto.getLandmark());
			}
			if (branchEditDto.getPincode() != null) {
				branch.setPincode(branchEditDto.getPincode());
			}
			if (branchEditDto.getState() != null) {
				branch.setState(branchEditDto.getState());
			}

			// Save the updated branch
			Branches updatedBranch = branchesRepo.save(branch);
			return convertToDto(updatedBranch);

		} else {
			throw new ResourceNotFoundException("Branch Not Found With Id: " + branchId);
		}
	}

	@Override
	public List<Branches> getall() {
		List<Branches> branches = branchesRepo.findAll();
		if (branches == null || branches.isEmpty()) {
			return new ArrayList<>(); // Return an empty list if the result is null or empty
		} else {
			return branches;
		}
	}

//	@Override
//	public Optional<Branches> getLatestId() {
//	    return this.branchesRepo.FindFirstOrderByBranchIdDesc();
//	}
}
