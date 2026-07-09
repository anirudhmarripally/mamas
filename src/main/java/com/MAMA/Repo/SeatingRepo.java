package com.MAMA.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.Seating;

@Repository
public interface SeatingRepo extends JpaRepository<Seating, Long>{

	List<Seating> findByVendorVendorId(Long vendorId);

}
