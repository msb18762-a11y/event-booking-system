// Name: Ramatoulie Sowe | Matric: 22616089 | Role: DTOs and Validation
package com.group5.event_booking_system.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingDTO {

    // Event associated with the booking
    @NotNull(message = "Event id is required")
    private Long eventId;

    // Customer's full name
    @NotBlank(message = "Customer name is required")
    private String customerName;

    // Customer's email address
    @NotBlank(message = "Customer email is required")
    @Email(message = "Email must be valid")
    private String customerEmail;

    // Number of tickets requested
    @Positive(message = "Number of tickets must be greater than 0")
    private int numberOfTickets;
}
