package com.nickson2511.mamboleohotel.dto;
// Defines the package (namespace) this class belongs to.
// Since this is a data object used to transfer login info from the client to the backend,
// it is placed in the "dto" package along with other Data Transfer Objects (DTOs).

import jakarta.validation.constraints.NotBlank;
// Importing a validation annotation from Jakarta Validation API (formerly javax.validation).
// It helps validate input fields automatically before processing requests.

import lombok.Data;
// Lombok annotation that automatically generates getters, setters, equals(), hashCode(), and toString() methods.
// This saves you from manually writing all the boilerplate code.

@Data
// @Data tells Lombok to generate getters and setters for all fields,
// as well as common utility methods, making the class simple and clean.

public class LoginRequest {
    // This class is a Data Transfer Object (DTO) used for login requests.
    // It carries the login data (email and password) from the frontend to the backend.
    // It is similar to how, in Node.js, you'd parse the body of a POST request using req.body.

    @NotBlank(message = "Email is required")
    private String email;
    // The @NotBlank annotation ensures that the "email" field is not empty or null.
    // If it is blank, the validation framework will throw an error with the provided message.
    // Equivalent in Node.js: using Joi or express-validator to check if the email is present.

    @NotBlank(message = "Password is required")
    private String password;
    // The @NotBlank annotation also ensures that the password is not empty.
    // It enforces that users must provide both email and password when logging in.
}
