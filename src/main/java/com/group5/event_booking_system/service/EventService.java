// Name: Ousman Darboe | Matric: 22424234 | Role: Event Service
package com.group5.event_booking_system.service;

import com.group5.event_booking_system.dto.EventDTO;
import com.group5.event_booking_system.entity.Event;
import com.group5.event_booking_system.exception.ResourceNotFoundException;
import com.group5.event_booking_system.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
    }

    public Event createEvent(EventDTO dto) {
        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setVenue(dto.getVenue());
        event.setEventDate(dto.getEventDate());
        event.setCapacity(dto.getCapacity());
        event.setAvailableSeats(dto.getCapacity());
        return eventRepository.save(event);
    }

    public Event updateEvent(Long id, EventDTO dto) {
        Event event = getEventById(id);
        event.setTitle(dto.getTitle());
        event.setVenue(dto.getVenue());
        event.setEventDate(dto.getEventDate());
        event.setCapacity(dto.getCapacity());
        event.setAvailableSeats(dto.getCapacity());
        return eventRepository.save(event);
    }

    public void deleteEvent(Long id) {
        Event event = getEventById(id);
        eventRepository.delete(event);
    }
}