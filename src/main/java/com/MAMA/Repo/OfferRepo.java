package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Offer;

public interface OfferRepo extends JpaRepository<Offer, Long> {

	@Query("SELECT o FROM Offer o WHERE o.dishId = :dishId ")
	Optional<Offer> findByDishId(@Param("dishId") Long dishId);

//	@Query("SELECT o FROM Offer o WHERE o.dishId = :dishId ORDER BY o.startTime DESC LIMIT 1")
//	Optional<Offer> findByDishId(@Param("dishId") Long dishId);

}
