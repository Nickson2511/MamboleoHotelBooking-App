package com.nickson2511.mamboleohotel.service;
// Defines the package (folder) where this class is located — here, in the "service" layer of your app

import com.nickson2511.mamboleohotel.exception.OurException;
import com.nickson2511.mamboleohotel.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// Marks this class as a Spring-managed service component
// It can be automatically detected and injected where needed
@Service
public class CustomUserDetailsService implements UserDetailsService {
    // ----------------------------------------------------------
    //  PURPOSE:
    // This class is used by Spring Security to load user details
    // (like email, password, and roles) during login/authentication.
    // ----------------------------------------------------------

    @Autowired
    private UserRepository userRepository;
    // Injects the UserRepository so we can access the users stored in the database

    // ----------------------------------------------------------
    //  METHOD: loadUserByUsername()
    // ----------------------------------------------------------
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // This method is automatically called by Spring Security
        // when a user tries to log in (e.g., with their email/username).
        // It looks for a matching user in the database and returns
        // a UserDetails object (our User entity implements this interface).

        return userRepository
                .findByEmail(username) // Search for the user by email
                .orElseThrow(() -> new OurException("Username or Email not Found"));
        // If user not found, throw a custom exception (OurException)
        // This prevents login with an invalid username/email
    }
}
