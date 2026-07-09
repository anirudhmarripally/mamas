package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.UpcomingEvents;

public interface UpcomingEventsRepo extends JpaRepository<UpcomingEvents, Long> {

}
