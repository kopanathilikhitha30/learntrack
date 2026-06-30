# LearnTrack

LearnTrack is a console-based Student & Course Management System built with Core
Java. It lets an admin manage **Students**, **Courses**, and **Enrollments** through
a simple menu-driven terminal interface, entirely in-memory (no database required).

This project was built as a learning exercise covering Java fundamentals: OOP
(encapsulation, inheritance, polymorphism), constructors and overloading, static
members, collections (`ArrayList`), and basic exception handling — using clean,
modular, layered code (entity / service / ui / exception / util).

## Features

**Student Management**
- Add a new student (with or without an email, via constructor overloading)
- View all students
- Search a student by ID
- Deactivate a student (soft delete — `active` flag, not removed from the list)

**Course Management**
- Add a new course
- View all courses
- Activate / deactivate a course

**Enrollment Management**
- Enroll a student in a course (validates that both exist)
- View all enrollments for a given student
- Mark an enrollment as `COMPLETED` or `CANCELLED`

## Project Structure

```
src/com/airtribe/learntrack/
├── entity/      Person, Student, Trainer, Course, Enrollment, EnrollmentStatus
├── service/     StudentService, CourseService, EnrollmentService
├── ui/          Main.java (menu-driven console entry point)
├── exception/   EntityNotFoundException, InvalidInputException
└── util/        IdGenerator, InputValidator
docs/            Setup_Instructions.md, JVM_Basics.md, Design_Notes.md
```

## How to Compile and Run

### Requirements
- JDK 17 or higher installed (project was built/tested on JDK 21). See
  [`docs/Setup_Instructions.md`](docs/Setup_Instructions.md) for installation help.

### Option 1: Command line

From the project root:

```bash
# Compile all source files into an "out" directory
find src -name "*.java" > sources.txt
javac -d out @sources.txt

# Run the application
java -cp out com.airtribe.learntrack.ui.Main
```

### Option 2: IDE (IntelliJ / Eclipse / VS Code)

1. Open the project root as a new Java project.
2. Mark `src` as the **Sources Root**.
3. Run `com.airtribe.learntrack.ui.Main`.

## Class Diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }

    class Trainer {
        -String specialization
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }

    class IdGenerator {
        <<utility>>
        -static int studentIdCounter
        -static int courseIdCounter
        -static int enrollmentIdCounter
        +static getNextStudentId() int
        +static getNextCourseId() int
        +static getNextEnrollmentId() int
    }

    class InputValidator {
        <<utility>>
        +static validateNotEmpty(String, String) void
        +static validateNotEmpty(int, String) void
        +static parseInt(String, String) int
    }

    class StudentService {
        -List~Student~ students
        +addStudent(...) Student
        +listStudents() List~Student~
        +findStudentById(int) Student
        +updateStudent(...) void
        +deactivateStudent(int) void
    }

    class CourseService {
        -List~Course~ courses
        +addCourse(...) Course
        +listCourses() List~Course~
        +findCourseById(int) Course
        +setCourseActiveStatus(int, boolean) void
    }

    class EnrollmentService {
        -List~Enrollment~ enrollments
        -StudentService studentService
        -CourseService courseService
        +enrollStudent(int, int) Enrollment
        +listEnrollments() List~Enrollment~
        +findEnrollmentsByStudentId(int) List~Enrollment~
        +updateStatus(int, EnrollmentStatus) void
    }

    class EntityNotFoundException {
        <<exception>>
    }

    class InvalidInputException {
        <<exception>>
    }

    class Main {
        <<console UI>>
        +main(String[]) void
    }

    Person <|-- Student
    Person <|-- Trainer
    Enrollment --> EnrollmentStatus
    StudentService ..> Student
    StudentService ..> IdGenerator
    StudentService ..> InputValidator
    StudentService ..> EntityNotFoundException
    StudentService ..> InvalidInputException
    CourseService ..> Course
    CourseService ..> IdGenerator
    CourseService ..> InputValidator
    CourseService ..> EntityNotFoundException
    EnrollmentService ..> Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
```

## Documentation

- [`docs/Setup_Instructions.md`](docs/Setup_Instructions.md) — JDK setup and a
  Hello World sanity check.
- [`docs/JVM_Basics.md`](docs/JVM_Basics.md) — JDK vs JRE vs JVM, bytecode, and
  "write once, run anywhere."
- [`docs/Design_Notes.md`](docs/Design_Notes.md) — Why `ArrayList` over arrays,
  where static members were used and why, and where/why inheritance was applied.

## Scope

This project intentionally focuses on Java fundamentals — OOP, collections, and
basic exception handling — without concurrency, streams, or heavier design
patterns. Data is stored in-memory only and is not persisted between runs.
