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

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
    }

    public Booking createBooking(BookingDTO dto) {
        Event event = eventRepository.findById(dto.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + dto.getEventId()));

        int bookedTickets = bookingRepository.findByEventId(event.getId())
                .stream()
                .mapToInt(Booking::getNumberOfTickets)
                .sum();

        if (bookedTickets + dto.getNumberOfTickets() > event.getCapacity()) {
            throw new IllegalStateException("Not enough seats available for this event");
        }

        Booking booking = new Booking();
        booking.setEvent(event);
        booking.setCustomerName(dto.getCustomerName());
        booking.setCustomerEmail(dto.getCustomerEmail());
        booking.setNumberOfTickets(dto.getNumberOfTickets());
        booking.setBookingDate(LocalDateTime.now());
        event.setAvailableSeats(event.getAvailableSeats() - dto.getNumberOfTickets());
        eventRepository.save(event);
        return bookingRepository.save(booking);
    }

    public void deleteBooking(Long id) {
        Booking booking = getBookingById(id);
        bookingRepository.delete(booking);
    }
}