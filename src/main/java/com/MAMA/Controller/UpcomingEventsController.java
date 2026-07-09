package com.MAMA.Controller;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.MAMA.Models.UpcomingEvents;
import com.MAMA.Paylods.UpcomingEventsGetDto;
import com.MAMA.Service.UpcomingEventsService;
import com.Util.ResourceNotFoundException;

@CrossOrigin(origins = "*")

public class UpcomingEventsController {
	@Autowired
	UpcomingEventsService upcomingEventsService;

	@PostMapping("/events")
	public ResponseEntity<UpcomingEvents> addEvents(@RequestBody UpcomingEvents upcomingEvents) {
		UpcomingEvents events = this.upcomingEventsService.addEvent(upcomingEvents);
		if (events != null) {
			return new ResponseEntity<>(events, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getall")
	public ResponseEntity<List<UpcomingEvents>> getAll() {
		List<UpcomingEvents> dto = this.upcomingEventsService.getAll();
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@PutMapping("/edit/{id}")
	public ResponseEntity<UpcomingEventsGetDto> editEvent(@PathVariable Long id,
			@RequestBody UpcomingEventsGetDto upcomingEventsGetDto) {
		try {
			UpcomingEventsGetDto updatedEvent = upcomingEventsService.editEvents(upcomingEventsGetDto, id);
			return new ResponseEntity<>(updatedEvent, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteEvent(@PathVariable Long id) {
		try {
			upcomingEventsService.deleteEvent(id);
			String message = "Event with id " + id + " has been deleted successfully.";
			return new ResponseEntity<>(message, HttpStatus.OK);
		} catch (ResourceNotFoundException e) {
			String message = "Event not found with id " + id;
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} catch (Exception e) {
			String message = "An error occurred while deleting the event.";
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<?> getEventById(@PathVariable Long id) {
		try {
			Optional<UpcomingEvents> eventOptional = upcomingEventsService.getById(id);
			if (eventOptional.isPresent()) {
				return new ResponseEntity<>(eventOptional.get(), HttpStatus.OK);
			} else {
				return new ResponseEntity<>("Event not found with id: " + id, HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			return new ResponseEntity<>("An error occurred while fetching the event.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
