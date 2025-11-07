package com.nickson2511.mamboleohotel.security;

// Importing required classes and dependencies
import com.nickson2511.mamboleohotel.service.CustomUserDetailsService;
import com.nickson2511.mamboleohotel.utils.JWTUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // Marks this class as a Spring component (so it’s automatically detected and managed)
public class JWTAuthFilter extends OncePerRequestFilter {

    // --------------------------------------------------------------
    //  DEPENDENCIES
    // --------------------------------------------------------------

    @Autowired
    private JWTUtils jwtUtils; // Utility class to handle JWT token validation and data extraction

    @Autowired
    private CustomUserDetailsService customUserDetailsService; // Loads user information from the database


    // --------------------------------------------------------------
    //  METHOD: doFilterInternal()
    // --------------------------------------------------------------
    // This method runs ONCE per HTTP request.
    // It intercepts every incoming request, checks if there’s a valid JWT,
    // and if yes, sets the authenticated user into the Spring Security context.
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // --------------------------------------------------------------
        //  Extract the Authorization header
        // --------------------------------------------------------------
        final String authHeader = request.getHeader("Authorization");
        final String jwtToken;
        final String userEmail;

        // If the request doesn’t contain an Authorization header or it’s empty, skip this filter
        if (authHeader == null || authHeader.isBlank()) {
            // Continue with the next filter in the chain (no authentication done)
            filterChain.doFilter(request, response);
            return;
        }

        // --------------------------------------------------------------
        //  Extract the JWT token (remove "Bearer " prefix)
        // --------------------------------------------------------------
        jwtToken = authHeader.substring(7); // e.g., "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." → token only

        // Extract the email (username) from the JWT token using the utility class
        userEmail = jwtUtils.extractUsername(jwtToken);

        // --------------------------------------------------------------
        //  Validate and authenticate the user
        // --------------------------------------------------------------
        // If we successfully got a userEmail and no one is currently authenticated in the context
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Load the user’s details (password, roles, etc.) from the database
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(userEmail);

            // Check if the token is valid for this user
            if (jwtUtils.isValidToken(jwtToken, userDetails)) {

                // --------------------------------------------------------------
                //  Create a new SecurityContext and set authentication
                // --------------------------------------------------------------
                SecurityContext securityContext = SecurityContextHolder.createEmptyContext();

                // Create an authentication token that represents the authenticated user
                UsernamePasswordAuthenticationToken token =
                        new UsernamePasswordAuthenticationToken(
                                userDetails, // The user object
                                null, // No password is required here since JWT already verified the user
                                userDetails.getAuthorities() // User’s roles/permissions
                        );

                // Attach additional request details (like remote IP, session info)
                token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Put this authentication object into the SecurityContext
                securityContext.setAuthentication(token);

                // Set the context globally for this request
                SecurityContextHolder.setContext(securityContext);
            }
        }

        // --------------------------------------------------------------
        //  Continue the filter chain
        // --------------------------------------------------------------
        // Whether authenticated or not, the request must continue through the remaining filters
        filterChain.doFilter(request, response);
    }
}
