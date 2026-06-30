package com.airtribe.learntrack.exception;

/**
 * Thrown when user-supplied input fails validation
 * (e.g., empty name, negative duration, invalid menu choice).
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
