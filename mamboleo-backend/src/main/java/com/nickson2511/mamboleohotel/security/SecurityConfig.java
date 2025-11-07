package com.nickson2511.mamboleohotel.security;

// Import required classes
import com.nickson2511.mamboleohotel.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 *  SecurityConfig class
 * -------------------------------------------------------------
 * This class defines all security configurations for the system.
 * It manages how users authenticate, which endpoints are public,
 * how JWT is integrated, and how sessions are handled.
 */
@Configuration // Marks this class as a configuration file for Spring
@EnableWebSecurity // Enables Spring Security for the entire application
@EnableMethodSecurity // Allows method-level security (e.g., @PreAuthorize)
public class SecurityConfig {

    // --------------------------------------------------------------
    //  DEPENDENCIES
    // --------------------------------------------------------------

    @Autowired
    private CustomUserDetailsService customUserDetailsService; // Loads user info from the database

    @Autowired
    private JWTAuthFilter jwtAuthFilter; // Custom JWT filter that validates tokens


    // --------------------------------------------------------------
    // 🔒 Security Filter Chain Configuration
    // --------------------------------------------------------------
    /**
     * This bean defines how HTTP security behaves —
     * such as which endpoints are public, how authentication is handled,
     * and how the JWT filter integrates into the chain.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity
                // 1️⃣ Disable CSRF protection since we’re using JWT (stateless)
                .csrf(AbstractHttpConfigurer::disable)

                // 2️⃣ Enable CORS using default configuration
                .cors(Customizer.withDefaults())

                // 3️⃣ Configure which endpoints are open or protected
                .authorizeHttpRequests(request -> request
                        // Allow these endpoints to be accessed without authentication
                        .requestMatchers("/auth/**", "/rooms/**", "/bookings/**").permitAll()
                        // Any other endpoint requires authentication
                        .anyRequest().authenticated()
                )

                // 4️⃣ Configure session management as STATELESS (no session stored on server)
                .sessionManagement(manager ->
                        manager.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // 5️⃣ Register custom authentication provider (loads users + checks password)
                .authenticationProvider(authenticationProvider())

                // 6️⃣ Add our JWT filter before the default UsernamePasswordAuthenticationFilter
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        // Build and return the configured SecurityFilterChain
        return httpSecurity.build();
    }


    // --------------------------------------------------------------
    //  Authentication Provider Configuration
    // --------------------------------------------------------------
    /**
     * This bean defines how Spring should authenticate users.
     * It tells Spring to use:
     * - Our CustomUserDetailsService (loads users from DB)
     * - BCryptPasswordEncoder (for password hashing)
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        // DAO provider connects authentication logic with user details service
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();

        // Set the service that loads users by email/username
        daoAuthenticationProvider.setUserDetailsService(customUserDetailsService);

        // Set the password encoder for verifying hashed passwords
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

        return daoAuthenticationProvider;
    }


    // --------------------------------------------------------------
    //  Password Encoder Configuration
    // --------------------------------------------------------------
    /**
     * This bean defines how passwords are encrypted and verified.
     * BCrypt is a strong one-way hashing algorithm used for password security.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    // --------------------------------------------------------------
    //  Authentication Manager
    // --------------------------------------------------------------
    /**
     * This bean manages the authentication process —
     * it coordinates the authentication provider and validates credentials.
     */
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration
    ) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}
