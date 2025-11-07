package com.nickson2511.mamboleohotel.entity;
// Defines the package where this class is located (like a folder path in your project structure)

import jakarta.persistence.*;
// JPA (Jakarta Persistence API) annotations for mapping this class to a database table
import jakarta.validation.constraints.NotBlank;
// Used to validate that certain fields (like email, password) are not empty or null
import lombok.Data;
// Lombok annotation that automatically generates getters, setters, equals(), hashCode(), and toString()
import org.springframework.security.core.GrantedAuthority;
// Represents an authority (permission/role) granted to a user in Spring Security
import org.springframework.security.core.authority.SimpleGrantedAuthority;
// A basic implementation of GrantedAuthority (used to store roles like "ROLE_ADMIN" or "ROLE_USER")
import org.springframework.security.core.userdetails.UserDetails;
// Interface from Spring Security that represents a user (used for authentication and authorization)

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

// ------------------- ENTITY DEFINITION -------------------
@Data  // Lombok: auto-generates all boilerplate methods
@Entity  // Marks this class as a JPA entity so it maps to a database table
@Table(name = "users")  // Defines the table name in the database
public class User implements UserDetails {
    // The User class implements UserDetails so that Spring Security can use it for authentication

    @Id  // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Uses the database’s auto-increment feature to generate unique IDs
    private Long id;

    @NotBlank(message = "Email is required")  // Ensures email field is not blank
    @Column(unique = true)  // Makes sure no two users can have the same email address in the database
    private String email;

    @NotBlank(message = "Name is required")  // Ensures name is not blank
    private String name;

    @NotBlank(message = "Phone Number is required")  // Ensures phone number is provided
    private String phoneNumber;

    @NotBlank(message = "Password is required")  // Ensures password is not blank
    private String password;

    private String role;  // Stores user role (e.g., "ROLE_ADMIN" or "ROLE_USER")

    // A user can have many bookings (one-to-many relationship)
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    // mappedBy = "user" means the 'user' field inside the Booking entity owns the relationship
    // fetch = LAZY means bookings will only be loaded from the DB when specifically accessed
    // cascade = ALL means any changes (save, delete) in User will cascade to associated bookings
    private List<Booking> bookings = new ArrayList<>();

    // ------------------- SPRING SECURITY METHODS -------------------
    // These methods are required because the class implements UserDetails interface

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Converts the user’s role (String) into a collection of GrantedAuthority objects
        // Spring Security uses these authorities for access control (e.g., to check if a user is an admin)
        return List.of(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getUsername() {
        // Defines which field should be used as the username during login
        // Here, we use email instead of a traditional username
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }


    @Override
    public boolean isAccountNonExpired() {
        // Returns true → means the account is not expired
        // You can later add logic here to deactivate accounts after a certain date if needed
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Returns true → means the account is not locked
        // You could implement logic to lock users after multiple failed login attempts
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // Returns true → means the password credentials are still valid
        // Useful if you want users to reset their password after some time
        return true;
    }

    @Override
    public boolean isEnabled() {
        // Returns true → means the account is active and enabled
        // You could add a field like `isActive` in the database to control this dynamically
        return true;
    }
}
