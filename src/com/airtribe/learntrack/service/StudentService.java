package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles all business logic related to Students.
 * Keeps the Main/UI class free of data manipulation logic (separation of concerns).
 *
 * Uses ArrayList instead of a plain array because the number of students
 * is not known up front and grows/shrinks dynamically as students are added.
 */
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    /**
     * Adds a new student with an email (full constructor).
     */
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");
        InputValidator.validateNotEmpty(batch, "Batch");

        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch);
        students.add(student);
        return student;
    }

    /**
     * Overloaded addStudent: registers a student without an email up front
     * (demonstrates calling the overloaded Student constructor).
     */
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");
        InputValidator.validateNotEmpty(batch, "Batch");

        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, batch);
        students.add(student);
        return student;
    }

    public List<Student> listStudents() {
        return students;
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found.");
    }

    public void updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }

    /**
     * "Removes" a student by deactivating them rather than deleting the record,
     * so enrollment history is preserved.
     */
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
    }
}
