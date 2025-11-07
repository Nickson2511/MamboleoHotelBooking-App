package com.nickson2511.mamboleohotel.dto;
// Defines the package (namespace) this class belongs to.
// DTO classes are stored together in the "dto" package to keep the project well organized.

import com.fasterxml.jackson.annotation.JsonInclude;
// Used for JSON serialization (part of the Jackson library).
// Controls which fields are included when sending this object as JSON in an API response.

import lombok.Data;
// Lombok annotation that automatically generates getters, setters, toString(), equals(), and hashCode() methods.
// Helps reduce boilerplate code.

import java.time.LocalDate;
// LocalDate represents a date (year, month, day) without time or timezone info.
// Perfect for things like check-in/check-out dates.

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
// @Data → Automatically generates all common methods for the class.
// @JsonInclude(JsonInclude.Include.NON_NULL) → Ensures that only non-null fields are included in JSON output.
// This keeps your API responses clean and free of unnecessary null values.

public class BookingDTO {
    // This class is a Data Transfer Object (DTO) for sending booking information between backend and frontend.
    // It represents a booking record — connecting a user and a room together with booking details.

    private Long id;
    // Unique identifier for the booking (like id in your database table).

    private LocalDate checkInDate;
    // The date when the guest is expected to check in.
    // LocalDate is used instead of String for better date handling and validation.

    private LocalDate checkOutDate;
    // The date when the guest is expected to check out.

    private int numOfAdults;
    // Number of adults included in the booking.

    private int numOfChildren;
    // Number of children included in the booking.

    private int totalNumOfGuest;
    // Total number of guests (adults + children).
    // This can either be calculated automatically or provided directly by the user.

    private String bookingConfirmationCode;
    // A unique confirmation code for the booking.
    // Similar to a reference number you’d see in an email or receipt.
    // It helps identify the booking easily.

    private UserDTO user;
    // Represents the user who made the booking.
    // This connects BookingDTO with the UserDTO — similar to how relationships work in Node.js models (user → bookings).

    private RoomDTO room;
    // Represents the room that was booked.
    // Connects BookingDTO with the RoomDTO — meaning one booking is linked to one room.
}
