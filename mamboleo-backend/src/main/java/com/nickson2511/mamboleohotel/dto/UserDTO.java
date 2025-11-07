package com.nickson2511.mamboleohotel.dto;
// Defines the package this class belongs to — like a folder or namespace in your project.
// DTO classes are often kept in a separate "dto" package for clean architecture.

import com.fasterxml.jackson.annotation.JsonInclude;
// This annotation controls how the class is converted to JSON (when sent in API responses).
// For example, it can tell Jackson (the JSON library) to exclude null fields.

import lombok.Data;
// Lombok’s @Data automatically generates getters, setters, equals(), hashCode(), and toString() methods.
// It reduces boilerplate code — same as before in your Room entity.

import java.util.ArrayList;
// Imports the ArrayList class, which is a dynamic list (similar to an array in JavaScript).

import java.util.List;
// Imports the List interface, which is like an abstract version of an array in Java.

// The @Data annotation generates boilerplate code (getters, setters, etc.)
@Data

@JsonInclude
// @JsonInclude means when this object is serialized to JSON (for example, in API responses),
// it will skip over fields that are null — keeping your JSON clean.

public class UserDTO {
    // This class is a Data Transfer Object (DTO).
    // A DTO is not a database entity — it’s used for sending data between backend and frontend.
    // For example, when you send a user’s data to the frontend, you use this UserDTO.

    private Long id;
    // The user’s unique ID (like user._id or id in your Node.js app).

    private String email;
    // The user’s email address.

    private String name;
    // The user’s name (full name or username).

    private String phoneNumber;
    // The user’s phone number.

    private String role;
    // The user’s role — for example, "admin", "receptionist", or "customer".
    // This helps with authorization (deciding who can do what).

    private List<BookingDTO> bookings = new ArrayList<>();
    // A list of bookings associated with the user.
    // Each item in this list is a BookingDTO (another DTO class, probably similar to UserDTO).
    // - List<BookingDTO> means the user can have multiple bookings.
    // - new ArrayList<>() initializes it so it’s never null (prevents null pointer errors).
}
