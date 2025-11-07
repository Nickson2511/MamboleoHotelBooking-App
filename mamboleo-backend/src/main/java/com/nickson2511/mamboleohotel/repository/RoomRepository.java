package com.nickson2511.mamboleohotel.repository;
// Defines the package (folder path) where this repository interface is located

import com.nickson2511.mamboleohotel.entity.Room;
// Imports the Room entity class, which this repository will manage
import org.springframework.data.jpa.repository.JpaRepository;
// Imports Spring Data JPA’s base repository interface
// JpaRepository provides built-in CRUD operations (Create, Read, Update, Delete)
import org.springframework.data.jpa.repository.Query;
// Allows writing custom JPQL (Java Persistence Query Language) queries

import java.time.LocalDate;
import java.util.List;

// ------------------- REPOSITORY INTERFACE -------------------
public interface RoomRepository extends JpaRepository<Room, Long> {
    // This interface extends JpaRepository, which already provides:
    // - save()  → insert or update a room
    // - findById() → find a room by its ID
    // - findAll() → get all rooms
    // - deleteById() → delete a room by its ID
    // I can still add custom queries on top of those built-in methods.

    // -----------------------------------------------------------------
    // FIND DISTINCT ROOM TYPES
    // -----------------------------------------------------------------
    @Query("SELECT DISTINCT r.roomType FROM Room r")
    // Custom JPQL query (similar to SQL but works with Java entities)
    // DISTINCT removes duplicates, so if you have multiple rooms of the same type,
    // you’ll only get one entry for that type.
    List<String> findDistinctRoomTypes();
    // Returns a list of all unique room types available in the system.
    // Example output: ["Single Room", "Double Room", "Deluxe Suite"]

    // -----------------------------------------------------------------
    //  FIND AVAILABLE ROOMS BY DATE RANGE AND TYPE
    // -----------------------------------------------------------------
    @Query("SELECT r FROM Room r WHERE r.roomType LIKE %:roomType% AND r.id NOT IN (" +
            "SELECT bk.room.id FROM Booking bk WHERE " +
            "(bk.checkInDate <= :checkOutDate) AND (bk.checkOutDate >= :checkInDate))")
    // This query finds all rooms that:
    // - match the provided roomType (LIKE %:roomType% allows partial matches, e.g. "Deluxe")
    // - are NOT currently booked during the specified date range
    //
    // The subquery (inside NOT IN) checks all bookings where:
    //   booking.checkInDate <= user’s requested checkOutDate
    //   AND booking.checkOutDate >= user’s requested checkInDate
    // This ensures that overlapping bookings are excluded.
    //
    // In other words, it finds rooms that are **free** between the given dates.
    List<Room> findAvailableRoomsByDatesAndTypes(
            LocalDate checkInDate,    // date when user wants to check in
            LocalDate checkOutDate,   // date when user wants to check out
            String roomType           // type of room (e.g. "Deluxe", "Single", etc.)
    );

    // -----------------------------------------------------------------
    // GET ALL ROOMS THAT ARE NOT CURRENTLY BOOKED
    // -----------------------------------------------------------------
    @Query("SELECT r FROM Room r WHERE r.id NOT IN (SELECT b.room.id FROM Booking b)")
    // This query retrieves all rooms that do NOT appear in the Booking table
    // (i.e., rooms that have never been booked or are currently not reserved).
    List<Room> getAllAvailableRooms();
    // Returns a list of all rooms currently available in the hotel
}
