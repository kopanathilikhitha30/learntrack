package com.airtribe.learntrack.util;

/**
 * Utility class responsible for generating unique, incrementing IDs
 * for Students, Courses, and Enrollments.
 *
 * Uses static fields/methods because ID generation is a system-wide concern,
 * not tied to any single object instance - there should only ever be ONE
 * counter shared across the whole application.
 */
public final class IdGenerator {

    private static int studentIdCounter = 1;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 1;

    // Private constructor prevents instantiation of this utility class.
    private IdGenerator() {
    }

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}
