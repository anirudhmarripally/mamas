package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.FestivalOffers;

public interface FestivalOffersRepo extends JpaRepository<FestivalOffers, Long> {

	Optional<FestivalOffers> findFirstByOrderByFestIdDesc();

}
