package com.group5.event_booking_system.repository;

import com.group5.event_booking_system.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}