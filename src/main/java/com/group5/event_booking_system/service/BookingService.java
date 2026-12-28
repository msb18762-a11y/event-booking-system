// Name: Mustapha Dibba | Matric: 22616039 | Role: Booking Service
package com.group5.event_booking_system.service;

import com.group5.event_booking_system.dto.BookingDTO;
import com.group5.event_booking_system.entity.Booking;
import com.group5.event_booking_system.entity.Event;
import com.group5.event_booking_system.exception.ResourceNotFoundException;
import com.group5.event_booking_system.repository.BookingRepository;
import com.group5.event_booking_system.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

// Handles all booking logic: fetching, creating and checking seat availability.
@Service
@RequiredArgsConstructor
public class BookingService {

    // Database access for bookings and events
    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;

    // Return all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Find one booking by id, or throw error if not found
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
    }
    // Create a new booking after checking the event exists and seats are available
    public Booking createBooking(BookingDTO dto) {
        Event event = eventRepository.findById(dto.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + dto.getEventId()));

        // Count tickets already booked for this event
        int bookedTickets = bookingRepository.findByEventId(event.getId())
                .stream()
                .mapToInt(Booking::getNumberOfTickets)
                .sum();
// Stop booking if it would go over the event capacity
        if (bookedTickets + dto.getNumberOfTickets() > event.getCapacity()) {
            throw new IllegalStateException("Not enough seats available for this event");
        }
// Create a new booking from the data sent by the user
        Booking booking = new Booking();
        booking.setEvent(event);
        booking.setCustomerName(dto.getCustomerName());
        booking.setCustomerEmail(dto.getCustomerEmail());
        booking.setNumberOfTickets(dto.getNumberOfTickets());
        booking.setBookingDate(LocalDateTime.now());

        // Reduce the remaining seats for this event
        event.setAvailableSeats(event.getAvailableSeats() - dto.getNumberOfTickets());
        eventRepository.save(event);
// Save and return the new booking
        return bookingRepository.save(booking);
    }
    // Delete a booking by id
    public void deleteBooking(Long id) {
// Find the booking first, or throw error if not found
        Booking booking = getBookingById(id);
        bookingRepository.delete(booking);
    }
}