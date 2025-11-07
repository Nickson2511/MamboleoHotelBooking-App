package com.nickson2511.mamboleohotel.repository;
// Defines the package location (folder path) for this repository interface

import com.nickson2511.mamboleohotel.entity.User;
// Imports the User entity — this repository will perform database operations on it
import org.springframework.data.jpa.repository.JpaRepository;
// JpaRepository gives this interface powerful CRUD (Create, Read, Update, Delete) methods automatically

import java.util.Optional;
// Optional is a Java container object used to handle values that might be null safely

// ------------------- REPOSITORY INTERFACE -------------------
public interface UserRepository extends JpaRepository<User, Long> {
    // The UserRepository interface extends JpaRepository, which means:
    //  I automatically get all the common methods such as:
    // - save(user) → insert or update a user
    // - findById(id) → fetch user by ID
    // - findAll() → get all users
    // - deleteById(id) → remove user by ID
    // - count() → count how many users exist
    //
    // No need to write any SQL or implementation code — Spring Data JPA does it for me!

    // -----------------------------------------------------------------
    //  CHECK IF A USER EXISTS BY EMAIL
    // -----------------------------------------------------------------
    boolean existsByEmail(String email);
    // Spring Data JPA automatically translates this method name into a query:
    // → SELECT COUNT(*) > 0 FROM users WHERE email = ?
    //
    // It returns true if a user with the given email already exists in the database,
    // and false otherwise.
    //
    //  Use case:
    // When registering a new user, you can call this method to check if the email
    // is already taken before saving a new record.

    // -----------------------------------------------------------------
    //  FIND A USER BY EMAIL
    // -----------------------------------------------------------------
    Optional<User> findByEmail(String email);
    // Spring also automatically translates this into a query:
    // → SELECT * FROM users WHERE email = ?
    //
    // It returns an Optional<User> — meaning:
    // - If the user exists → Optional contains the user object
    // - If the user doesn’t exist → Optional is empty (avoids NullPointerExceptions)
    //
    //  Use case:
    // This is usually used during login:
    // When a user enters their email, the app looks them up in the database
    // and compares passwords for authentication.
}
