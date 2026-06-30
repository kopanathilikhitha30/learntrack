package com.airtribe.learntrack.exception;

/**
 * Thrown when a requested entity (Student, Course, Enrollment) cannot be found.
 * A custom checked exception so the caller is forced to handle the "not found" case
 * explicitly, instead of the program crashing or returning null silently.
 */
public class EntityNotFoundException extends Exception {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
