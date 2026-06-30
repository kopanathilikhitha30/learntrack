package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the LearnTrack console application.
 *
 * This class is intentionally kept "thin": it only handles displaying menus,
 * reading user input, and delegating actual work to the service classes.
 * All business logic and validation lives in the service/util packages.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> studentMenu();
                case 2 -> courseMenu();
                case 3 -> enrollmentMenu();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice. Please try again.\n");
            }
        }

        System.out.println("Thank you for using LearnTrack. Goodbye!");
        scanner.close();
    }

    // ---------- Main Menu ----------

    private static void printMainMenu() {
        System.out.println("===== LearnTrack =====");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
    }

    // ---------- Student Menu ----------

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Deactivate a student");
            System.out.println("0. Back to main menu");

            int choice = readInt("Enter your choice: ");
            try {
                switch (choice) {
                    case 1 -> addStudentFlow();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudentFlow();
                    case 4 -> deactivateStudentFlow();
                    case 0 -> back = true;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addStudentFlow() throws InvalidInputException {
        String firstName = readLine("First name: ");
        String lastName = readLine("Last name: ");
        String batch = readLine("Batch: ");
        String email = readLine("Email (leave blank if none): ");

        Student student = email.isBlank()
                ? studentService.addStudent(firstName, lastName, batch)
                : studentService.addStudent(firstName, lastName, email, batch);

        System.out.println("Student added successfully: " + student);
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudentFlow() throws EntityNotFoundException {
        int id = readInt("Enter student ID: ");
        Student student = studentService.findStudentById(id);
        System.out.println("Found: " + student);
    }

    private static void deactivateStudentFlow() throws EntityNotFoundException {
        int id = readInt("Enter student ID to deactivate: ");
        studentService.deactivateStudent(id);
        System.out.println("Student " + id + " deactivated.");
    }

    // ---------- Course Menu ----------

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate/Deactivate a course");
            System.out.println("0. Back to main menu");

            int choice = readInt("Enter your choice: ");
            try {
                switch (choice) {
                    case 1 -> addCourseFlow();
                    case 2 -> viewAllCourses();
                    case 3 -> toggleCourseStatusFlow();
                    case 0 -> back = true;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCourseFlow() throws InvalidInputException {
        String name = readLine("Course name: ");
        String description = readLine("Description: ");
        int duration = readInt("Duration (in weeks): ");

        Course course = courseService.addCourse(name, description, duration);
        System.out.println("Course added successfully: " + course);
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private static void toggleCourseStatusFlow() throws EntityNotFoundException {
        int id = readInt("Enter course ID: ");
        boolean activate = readLine("Activate? (y/n): ").trim().equalsIgnoreCase("y");
        courseService.setCourseActiveStatus(id, activate);
        System.out.println("Course " + id + " is now " + (activate ? "active" : "inactive") + ".");
    }

    // ---------- Enrollment Menu ----------

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. Mark enrollment as completed/cancelled");
            System.out.println("0. Back to main menu");

            int choice = readInt("Enter your choice: ");
            try {
                switch (choice) {
                    case 1 -> enrollStudentFlow();
                    case 2 -> viewEnrollmentsForStudentFlow();
                    case 3 -> updateEnrollmentStatusFlow();
                    case 0 -> back = true;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudentFlow() throws EntityNotFoundException {
        int studentId = readInt("Enter student ID: ");
        int courseId = readInt("Enter course ID: ");
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrollment created: " + enrollment);
    }

    private static void viewEnrollmentsForStudentFlow() {
        int studentId = readInt("Enter student ID: ");
        List<Enrollment> enrollments = enrollmentService.findEnrollmentsByStudentId(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for student " + studentId + ".");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }

    private static void updateEnrollmentStatusFlow() throws EntityNotFoundException, InvalidInputException {
        int enrollmentId = readInt("Enter enrollment ID: ");
        String statusInput = readLine("New status (COMPLETED/CANCELLED): ").trim().toUpperCase();

        EnrollmentStatus status;
        try {
            status = EnrollmentStatus.valueOf(statusInput);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException("Status must be one of: ACTIVE, COMPLETED, CANCELLED.");
        }

        enrollmentService.updateStatus(enrollmentId, status);
        System.out.println("Enrollment " + enrollmentId + " updated to " + status + ".");
    }

    // ---------- Input Helpers ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Reads an integer from the console, looping until valid input is given.
     * Wraps Scanner's parsing in a try-catch so a non-numeric entry
     * (e.g., typing "abc" for a menu choice) doesn't crash the program.
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
