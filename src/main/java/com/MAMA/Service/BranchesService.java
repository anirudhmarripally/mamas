package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Branches;
import com.MAMA.Paylods.BranchEditDto;
import com.MAMA.Paylods.BranchesGetIdDto;

public interface BranchesService {

	Branches addBranch(Branches branches);

	Optional<BranchesGetIdDto> getLatestId();

	boolean deleteBranch(Long branchId);

	BranchEditDto getById(Long branchId);

	BranchEditDto editBranch(BranchEditDto branchEditDto, Long branchId);

	List<Branches> getall();

}
