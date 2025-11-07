package com.nickson2511.mamboleohotel.utils;

// Importing required JWT, Spring, and Java utility classes

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.function.Function;

@Service  // Marks this as a Spring-managed service, allowing dependency injection
public class JWTUtils {

    // --------------------------------------------------------------
    //  TOKEN EXPIRATION TIME
    // --------------------------------------------------------------
    // This defines how long the JWT will remain valid.
    // The value below is equal to 7 days (1000ms * 60s * 24h * 7d).
    private static final long EXPIRATION_TIME = 1000 * 60 * 24 * 7;

    // The secret cryptographic key used to sign and verify JWT tokens
    private final SecretKey Key;

    // --------------------------------------------------------------
    //  CONSTRUCTOR
    // --------------------------------------------------------------
    public JWTUtils() {
        // Secret key string used to generate and validate JWTs.
        // ️ Note: In production, this should be stored securely in environment variables,
        // not hardcoded directly in code.
        String secreteString = "843567893696976453275974432697R634976R738467TR678T34865R6834R8763T478378637664538745673865783678548735687R3";

        // Decode the base64-encoded secret key string into raw bytes
        byte[] keyBytes = Base64.getDecoder().decode(secreteString.getBytes(StandardCharsets.UTF_8));

        // Create a SecretKey object for HMAC-SHA256 signing using the decoded bytes
        this.Key = new SecretKeySpec(keyBytes, "HmacSHA256");
    }

    // --------------------------------------------------------------
    //  METHOD: generateToken()
    // --------------------------------------------------------------
    // This method generates a new JWT token for an authenticated user.
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                // Set the subject (usually the username or email)
                .subject(userDetails.getUsername())

                // The date/time when the token is created
                .issuedAt(new Date(System.currentTimeMillis()))

                // The expiration date/time — current time + EXPIRATION_TIME (7 days)
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))

                // Sign the token with your secret key using HMAC-SHA256
                .signWith(Key)

                // Compact() builds the final token string ready to send to clients
                .compact();
    }

    // --------------------------------------------------------------
    //  METHOD: extractUsername()
    // --------------------------------------------------------------
    // This method extracts the username (subject) from a JWT token.
    public String extractUsername(String token) {
        return extractClaims(token, Claims::getSubject);
    }

    // --------------------------------------------------------------
    //  METHOD: extractClaims()
    // --------------------------------------------------------------
    // A reusable generic method to extract any claim (like subject, expiration, etc.)
    // from the JWT using a functional interface.
    private <T> T extractClaims(String token, Function<Claims, T> claimsTFunction) {
        // Parse and verify the token using the secret key, then extract the payload (claims)
        return claimsTFunction.apply(
                Jwts.parser()
                        .verifyWith(Key)
                        .build()
                        .parseSignedClaims(token)
                        .getPayload()
        );
    }

    // --------------------------------------------------------------
    //  METHOD: isValidToken()
    // --------------------------------------------------------------
    // Validates whether the token is:
    // 1️⃣ correctly signed and matches the user's username
    // 2️⃣ not expired
    public boolean isValidToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token); // Extract the username from the token
        // Return true only if username matches and token is not expired
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // --------------------------------------------------------------
    //  METHOD: isTokenExpired()
    // --------------------------------------------------------------
    // Checks whether the JWT token has expired.
    private boolean isTokenExpired(String token) {
        // Extract expiration date and compare it with the current time
        return extractClaims(token, Claims::getExpiration).before(new Date());
    }
}
