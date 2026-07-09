package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.Favourite;

public interface FavouriteService {

	Favourite addFavorite(Long userId, Long dishId);

	List<Favourite> getAll(Long userId);

	Optional<Favourite> getById(Long favId);

	void deleteById(Long favId);

}
