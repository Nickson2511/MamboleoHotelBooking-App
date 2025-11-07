package com.nickson2511.mamboleohotel.dto;
// Defines the package this class belongs to.
// This is part of the "dto" (Data Transfer Object) package since this class is used to
// transfer data from the backend to the frontend (like an API response body).

import com.fasterxml.jackson.annotation.JsonInclude;
// This annotation comes from the Jackson JSON library.
// It controls how this object is converted to JSON when returned in an HTTP response.

import lombok.Data;
// Lombok’s @Data automatically generates all getters, setters, equals(), hashCode(), and toString() methods.
// It helps you avoid writing repetitive code.

import java.util.List;
// Imports the List interface for holding multiple items (like an array in JavaScript).

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
// @Data → Auto-generates getters, setters, and common methods.
// @JsonInclude(JsonInclude.Include.NON_NULL) →
// Ensures that only fields with non-null values are included in the JSON response.
// This keeps the API responses clean and avoids showing fields that are not used in that response.

public class Response {
    // This class defines a **standard structure** for all API responses in your project.
    // It is similar to how, in Node.js, you might send:
    // res.json({ statusCode: 200, message: "Success", data: ... });

    private int statusCode;
    // HTTP status code of the response (e.g., 200 for OK, 400 for Bad Request, 404 for Not Found).

    private String message;
    // A short message describing the result (e.g., "Room created successfully", "Invalid credentials").

    private String token;
    // Used mainly for authentication responses.
    // When a user logs in successfully, the backend can return a JWT token in this field.

    private String role;
    // Represents the role of the user (e.g., "admin", "user", "receptionist").
    // Useful for controlling access levels in your frontend.

    private String expirationTime;
    // Shows when the authentication token will expire.
    // This is optional but useful for client-side session management.

    private String bookingConfirmationCode;
    // Used when confirming a booking — the code given to the user as a reference number.

    private UserDTO user;
    // Holds a single User object in response (e.g., when returning user details after login or registration).

    private RoomDTO room;
    // Holds a single Room object in response (e.g., after creating or fetching a room).

    private BookingDTO booking;
    // Holds a single Booking object in response (e.g., after creating or fetching one booking).

    private List<UserDTO> userList;
    // Holds a list of users — useful for admin endpoints that fetch all users.

    private List<RoomDTO> roomList;
    // Holds a list of rooms — used when fetching all available rooms.

    private List<BookingDTO> bookingList;
    // Holds a list of bookings — used when returning all bookings in the system.
}
