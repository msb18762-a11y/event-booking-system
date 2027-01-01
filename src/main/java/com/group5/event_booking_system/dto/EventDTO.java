// Name: Ramatoulie Sowe | Matric: 22616089 | Role: DTOs and Validation
// EventDTO stores event details and applies validation rules to ensure that only valid event data is submitted.
@Getter
@Setter
package com.group5.event_booking_system.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EventDTO {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Venue is required")
    private String venue;

    @NotNull(message = "Event date is required")
    @Future(message = "Event date must be in the future")
    private LocalDateTime eventDate;

    @Positive(message = "Capacity must be greater than 0")
    private int capacity;
}
