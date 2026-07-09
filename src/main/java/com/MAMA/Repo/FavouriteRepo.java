package com.MAMA.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.MAMA.Models.Favourite;

public interface FavouriteRepo extends JpaRepository<Favourite, Long> {

	Optional<Favourite> findByUserIdAndDishId(Long userId, Long dishId);

	List<Favourite> findByUserId(Long userId);

	@Modifying
	@Query(value = "DELETE FROM favorite WHERE user_id = :userId", nativeQuery = true)
	void deleteByUserId(@Param("userId") Long userId);

}
