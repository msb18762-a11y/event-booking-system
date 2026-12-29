// Name: Aji Amie Drammeh | Matric: 22616029 | Role: Repositories
package com.group5.event_booking_system.repository;

import com.group5.event_booking_system.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByTitleContainingIgnoreCase(String title);
}