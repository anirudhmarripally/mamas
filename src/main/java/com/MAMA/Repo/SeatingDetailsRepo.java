package com.MAMA.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.SeatingDetails;

@Repository
public interface SeatingDetailsRepo extends JpaRepository<SeatingDetails, Long>{

	List<SeatingDetails> findByUserId(Long userId);

}
