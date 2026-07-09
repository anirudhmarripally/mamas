package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Franchises;
import com.MAMA.Paylods.FranchiseEditDto;
import com.MAMA.Paylods.FranchiseGetIdDto;

public interface FranchisesService {

	Franchises addFranchise(Franchises franchises);

	Optional<FranchiseGetIdDto> getLatestId();

	List<Franchises> getAll();

	boolean deleteFranchise(Long franchiseId);

	FranchiseEditDto getById(Long franchiseId);

	FranchiseEditDto editById(FranchiseEditDto franchiseEditDto, Long franchiseId);

}
