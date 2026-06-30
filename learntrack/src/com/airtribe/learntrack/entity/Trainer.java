package com.airtribe.learntrack.entity;

/**
 * Represents a trainer in the system.
 * Not heavily used by the menu-driven UI, but included to demonstrate
 * that multiple classes can extend the same base class (Person).
 */
public class Trainer extends Person {

    private String specialization;

    public Trainer() {
        super();
    }

    public Trainer(int id, String firstName, String lastName, String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Trainer - " + specialization + ")";
    }
}
