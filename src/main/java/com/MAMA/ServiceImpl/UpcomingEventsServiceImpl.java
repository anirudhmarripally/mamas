package com.MAMA.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.UpcomingEvents;
import com.MAMA.Paylods.UpcomingEventsGetDto;
import com.MAMA.Repo.UpcomingEventsRepo;
import com.MAMA.Service.UpcomingEventsService;
import com.Util.ResourceNotFoundException;

@Service
public class UpcomingEventsServiceImpl implements UpcomingEventsService {
	@Autowired
	UpcomingEventsRepo upcomingEventsRepo;

	@Override
	public UpcomingEvents addEvent(UpcomingEvents upcomingEvents) {
		UpcomingEvents events = this.upcomingEventsRepo.save(upcomingEvents);
		return events;
	}

	@Override
	public List<UpcomingEvents> getAll() {
		try {
			List<UpcomingEvents> events = this.upcomingEventsRepo.findAll();
			return events;
		} catch (Exception e) {
			System.err.println("An error occurred while fetching all events: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException("Unable to fetch events at the moment, please try again later.");
		}
	}

	@Override
	public UpcomingEventsGetDto editEvents(UpcomingEventsGetDto upcomingEventsGetDto, Long id) {
		Optional<UpcomingEvents> optionalEvent = upcomingEventsRepo.findById(id);

		if (optionalEvent.isPresent()) {
			UpcomingEvents event = optionalEvent.get();

			if (upcomingEventsGetDto.getTitle() != null) {
				event.setTitle(upcomingEventsGetDto.getTitle());
			}

			if (upcomingEventsGetDto.getDescription() != null) {
				event.setDescription(upcomingEventsGetDto.getDescription());
			}
			if (upcomingEventsGetDto.getLaunchingDate() != null) {
				event.setLaunchingDate(upcomingEventsGetDto.getLaunchingDate());
			}
			if (upcomingEventsGetDto.getTag() != null) {
				event.setTag(upcomingEventsGetDto.getTag());
			}
			if (upcomingEventsGetDto.getImage() != null) {
				event.setImage(upcomingEventsGetDto.getImage());
			}

			UpcomingEvents updatedEvent = upcomingEventsRepo.save(event);

			return convertToDto1(updatedEvent);
		} else {
			throw new ResourceNotFoundException("Event not found with id " + id);
		}
	}

	private UpcomingEventsGetDto convertToDto1(UpcomingEvents event) {
		UpcomingEventsGetDto dto = new UpcomingEventsGetDto();
		dto.setTitle(event.getTitle());
		dto.setDescription(event.getDescription());
		dto.setLaunchingDate(event.getLaunchingDate());
		dto.setTag(event.getTag());
		dto.setImage(event.getImage());
		return dto;

	}

	@Override
	public void deleteEvent(Long id) {
		Optional<UpcomingEvents> optionalEvent = upcomingEventsRepo.findById(id);
		if (optionalEvent.isPresent()) {
			upcomingEventsRepo.deleteById(id);
		} else {
			throw new ResourceNotFoundException("Event not found with id " + id);
		}
	}

	@Override
	public Optional<UpcomingEvents> getById(Long id) {
		Optional<UpcomingEvents> eventOptional = upcomingEventsRepo.findById(id);
		if (eventOptional.isPresent()) {
			return eventOptional;
		} else {
			System.err.println("Event not found with id: " + id);
			return Optional.empty();
		}
	}

}
