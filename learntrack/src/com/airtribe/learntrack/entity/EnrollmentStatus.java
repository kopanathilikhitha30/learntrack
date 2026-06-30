package com.airtribe.learntrack.entity;

/**
 * Represents the possible states of an Enrollment.
 * Using an enum instead of raw Strings avoids typos and invalid values.
 */
public enum EnrollmentStatus {
    ACTIVE,
    COMPLETED,
    CANCELLED
}
