package com.nickson2511.mamboleohotel.exception;

// Defines the package (folder) where this custom exception class belongs
// Usually all custom error classes are grouped under an "exception" package

// -------------------------------------------------------------
//    CUSTOM EXCEPTION CLASS
// -------------------------------------------------------------
public class OurException extends RuntimeException {
    // This class creates a custom exception called "OurException"
    // It extends RuntimeException → meaning it is an **unchecked exception**
    // (I don’t have to explicitly catch or declare it with "throws")

    // -------------------------------------------------------------
    //  CONSTRUCTOR
    // -------------------------------------------------------------
    public OurException(String message) {
        // Calls the parent class (RuntimeException) constructor
        // and passes a custom message to it.
        // Example usage: throw new OurException("Room not found!");
        super(message);
    }
}
