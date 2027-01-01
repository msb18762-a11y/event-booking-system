// Name: Ramatoulie Sowe | Matric: 22616089 | Role: DTOs and Validation
// DTO stands for Data Transfer Object.
// A DTO is a Java class used to transfer data from one part of an application to another.

// BookingDTO stores booking details and applies validation to ensure all submitted booking information is valid.
package com.group5.event_booking_system.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingDTO {

    @NotNull(message = "Event id is required")
    private Long eventId;

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Customer email is required")
    @Email(message = "Email must be valid")
    private String customerEmail;

    @Positive(message = "Number of tickets must be greater than 0")
    private int numberOfTickets;
}
