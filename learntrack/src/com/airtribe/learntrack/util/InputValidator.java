package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Simple helper class for validating user input.
 * Demonstrates method overloading: validateNotEmpty() has two versions
 * that take different parameters.
 */
public final class InputValidator {

    private InputValidator() {
    }

    /**
     * Validates that a String field is not null or blank.
     */
    public static void validateNotEmpty(String value, String fieldName) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
    }

    /**
     * Overloaded version: validates that an integer field is positive.
     */
    public static void validateNotEmpty(int value, String fieldName) throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number.");
        }
    }

    /**
     * Parses a String into an int, wrapping any parsing failure in our own
     * checked exception so callers don't need to deal with NumberFormatException directly.
     */
    public static int parseInt(String value, String fieldName) throws InvalidInputException {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException(fieldName + " must be a valid number.");
        }
    }
}
