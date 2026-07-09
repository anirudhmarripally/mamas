package com.MAMA.Service;

import java.util.List;
import java.util.Optional;

import com.MAMA.Models.UpcomingEvents;
import com.MAMA.Paylods.UpcomingEventsGetDto;

public interface UpcomingEventsService {

	UpcomingEvents addEvent(UpcomingEvents upcomingEvents);

	List<UpcomingEvents> getAll();

	UpcomingEventsGetDto editEvents(UpcomingEventsGetDto upcomingEventsGetDto, Long id);

	void deleteEvent(Long id);

	Optional<UpcomingEvents> getById(Long id);

}
