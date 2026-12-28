// Name: Aji | Matric: 22616029 | Role: Repositories
package com.group5.event_booking_system.repository;

import com.group5.event_booking_system.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByEventId(Long eventId);
    List<Booking> findByCustomerEmail(String customerEmail);
}