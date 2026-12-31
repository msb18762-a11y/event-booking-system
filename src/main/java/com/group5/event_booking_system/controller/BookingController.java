// Name: Bubacarr Conteh | Matric: 22616062 | Role: Booking Controller
package com.group5.event_booking_system.controller;

import com.group5.event_booking_system.dto.BookingDTO;
import com.group5.event_booking_system.entity.Booking;
import com.group5.event_booking_system.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
// Retrieves all bookings from the database.
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }
// Retrieves a particular booking using its ID.
    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }
 // Creates a new booking using the information provided.
    @PostMapping
    public ResponseEntity<Booking> createBooking(@Valid @RequestBody BookingDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.createBooking(dto));
    }
// Deletes a booking using its ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
