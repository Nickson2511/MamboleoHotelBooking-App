package com.nickson2511.mamboleohotel.entity;
// Defines the package location of this file (like a folder structure for organizing your code)

import jakarta.persistence.*;
// Imports JPA (Jakarta Persistence API) annotations used for mapping Java classes to database tables
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
// Imports validation annotations to enforce rules like non-null, minimum values, and future dates
import lombok.Data;
// Lombok annotation that automatically generates getters, setters, toString(), equals(), and hashCode()

import java.time.LocalDate;
// Import for representing dates (without time) in Java

@Data
@Entity  // Marks this class as a JPA entity — it will be mapped to a table in the database
@Table(name = "bookings")  // Specifies the table name in the database
public class Booking {

    @Id  // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Auto-generates the ID using the database's identity mechanism (like auto-increment in MySQL)
    private Long id;

    @NotNull(message = "Check in date is required")
    // Validation: check-in date must not be null when creating a booking
    private LocalDate checkInDate;

    @Future(message = "check out date must be in the future")
    // Validation: ensures the check-out date is in the future
    private LocalDate checkOutDate;

    @Min(value = 1, message = "Number of adults must not be less than 1")
    // Validation: must have at least one adult per booking
    private int numOfAdults;

    @Min(value = 0, message = "Number of children must not be less than 0")
    // Validation: children count cannot be negative
    private int numOfChildren;

    private int totalNumOfGuest;
    // Stores the total number of guests (adults + children)

    private String bookingConfirmationCode;
    // Stores a unique booking confirmation code (like a reference number)

    @ManyToOne(fetch = FetchType.EAGER)
    // Many bookings can belong to one user (EAGER = load user details immediately)
    @JoinColumn(name = "user_id")
    // Specifies the foreign key column that links this booking to a user
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    // Many bookings can belong to one room (LAZY = load room details only when needed)
    @JoinColumn(name = "room_id")
    // Specifies the foreign key column that links this booking to a room
    private Room room;

    // ---- Custom Methods ----

    public void calculateTotalNumberOfGuest() {
        // Automatically calculates total guests whenever adults or children change
        this.totalNumOfGuest = this.numOfAdults + this.numOfChildren;
    }

    public void setNumOfAdults(int numOfAdults) {
        // Custom setter for adults that also updates total guests count
        this.numOfAdults = numOfAdults;
        calculateTotalNumberOfGuest();
    }

    public void setNumOfChildren(int numOfChildren) {
        // Custom setter for children that also updates total guests count
        this.numOfChildren = numOfChildren;
        calculateTotalNumberOfGuest();
    }

    @Override
    public String toString() {
        // Overridden toString() method to make it easy to print booking details
        return "Booking{" +
                "id=" + id +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", numOfAdults=" + numOfAdults +
                ", numOfChildren=" + numOfChildren +
                ", totalNumOfGuest=" + totalNumOfGuest +
                ", bookingConfirmationCode='" + bookingConfirmationCode + '\'' +
                '}';
    }
}
