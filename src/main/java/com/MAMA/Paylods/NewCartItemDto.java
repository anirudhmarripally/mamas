package com.MAMA.Paylods;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.MAMA.Helper.EnumCollections.Services;

public class NewCartItemDto {

	private List<DishQuantityDto> dishItems;

	private Services service;
	private LocalDate serviceDate;
	private LocalTime serviceTime;
	private Long members;

	public List<DishQuantityDto> getDishItems() {
		return dishItems;
	}

	public void setDishItems(List<DishQuantityDto> dishItems) {
		this.dishItems = dishItems;
	}

	public Services getService() {
		return service;
	}

	public void setService(Services service) {
		this.service = service;
	}

	public LocalDate getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(LocalDate serviceDate) {
		this.serviceDate = serviceDate;
	}

	public LocalTime getServiceTime() {
		return serviceTime;
	}

	public void setServiceTime(LocalTime serviceTime) {
		this.serviceTime = serviceTime;
	}

	public Long getMembers() {
		return members;
	}

	public void setMembers(Long members) {
		this.members = members;
	}

}
