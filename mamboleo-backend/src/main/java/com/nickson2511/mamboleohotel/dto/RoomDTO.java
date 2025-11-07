package com.nickson2511.mamboleohotel.dto;
// This defines the package (like a folder or namespace) where this class belongs.
// All DTOs (Data Transfer Objects) are kept inside the "dto" package for organization.

import com.fasterxml.jackson.annotation.JsonInclude;
// This annotation comes from the Jackson library, which handles JSON serialization in Java.
// It lets you control what fields are included when converting an object to JSON.

import lombok.Data;
// Lombok automatically generates getters, setters, equals(), hashCode(), and toString() methods.
// It saves you from writing all those manually (similar to using a TypeScript class with automatic accessors).

import java.math.BigDecimal;
// BigDecimal is used for precise representation of decimal numbers (great for money values).
// It's better than float or double because it avoids rounding errors.

import java.util.List;
// Imports the List interface — similar to an array in JavaScript, but strongly typed.

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
// @Data → Lombok will generate getters, setters, and other utility methods.
// @JsonInclude(JsonInclude.Include.NON_NULL) →
// tells Jackson to exclude any field that has a null value when converting this object to JSON.
// Example: if `bookings` is null, it won’t appear in the JSON response.

public class RoomDTO {
    // This class is a Data Transfer Object (DTO) for sending room data to the frontend.
    // DTOs are used to expose only the data needed in API responses — not the entire entity from the database.

    private Long id;
    // The unique ID of the room (like `id` in a SQL table or `_id` in MongoDB).

    private String roomType;
    // The type of room (e.g., "Single", "Double", "Deluxe").

    private BigDecimal roomPrice;
    // The price of the room, stored as BigDecimal for precise monetary calculations.

    private String roomPhotoUrl;
    // The URL link to the room’s photo (can point to a Cloudinary image or local storage).

    private String roomDescription;
    // A text description for the room (e.g., “Spacious deluxe suite with balcony view”).

    private List<BookingDTO> bookings;
    // A list of bookings associated with this room.
    // Each booking is represented by a BookingDTO (another DTO class).
    // This shows the relationship: one room → many bookings.
    // Note: It is not initialized with new ArrayList<>() because it might be optional or loaded later.
}
