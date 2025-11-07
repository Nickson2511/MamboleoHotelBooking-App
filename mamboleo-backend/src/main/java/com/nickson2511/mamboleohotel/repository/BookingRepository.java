package com.nickson2511.mamboleohotel.repository;
// Defines the package (folder path) where this repository interface is located

import com.nickson2511.mamboleohotel.entity.Booking;
// Imports the Booking entity — this repository will manage database operations for Booking
import org.springframework.data.jpa.repository.JpaRepository;
// Imports JpaRepository — provides all common CRUD methods automatically (no manual SQL needed)

import java.util.Optional;
// Optional is used to safely handle values that might be null (avoids NullPointerExceptions)

// ------------------- REPOSITORY INTERFACE -------------------
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // The BookingRepository interface extends JpaRepository, which gives access to:
    // - save(booking) → add or update a booking
    // - findById(id) → get a booking by its ID
    // - findAll() → list all bookings
    // - deleteById(id) → delete a booking
    // - count() → count total bookings
    // All of these work automatically — no implementation code is needed!

    // -----------------------------------------------------------------
    //  FIND A BOOKING BY CONFIRMATION CODE
    // -----------------------------------------------------------------
    Optional<Booking> findByBookingConfirmationCode(String confirmationCode);
    // Spring Data JPA automatically converts this method name into a query:
    // → SELECT * FROM bookings WHERE booking_confirmation_code = ?
    //
    // It returns an Optional<Booking>, meaning:
    // - If a booking exists with the given confirmation code → Optional contains that booking
    // - If not found → Optional is empty (instead of returning null)
    //
    //  Use case:
    // This method is useful when you want to allow users or admins to look up
    // a specific booking using its confirmation code (for example, after payment
    // or when checking in at the hotel).
}
