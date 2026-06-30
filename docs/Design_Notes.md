# Design Notes

## Why ArrayList Instead of Array?

A plain array (`Student[] students = new Student[10];`) requires you to decide its
size up front. In a console application where an admin can add an unknown number of
students, courses, or enrollments at runtime, that's a real problem — either you
over-allocate and waste memory, or you under-allocate and crash/silently lose data
once the array fills up.

`ArrayList<Student>` is backed by an array internally, but it automatically resizes
itself as elements are added or removed, and exposes convenient methods (`add()`,
`remove()`, `get()`, iteration via for-each) instead of manual index management and
resizing logic. Since LearnTrack's entity collections (students, courses,
enrollments) grow dynamically as the admin uses the app, `ArrayList` was the natural
fit over raw arrays.

## Where Static Members Were Used, and Why

Static members were used in exactly one place where it made conceptual sense:
**`IdGenerator`** (`util` package).

- `studentIdCounter`, `courseIdCounter`, and `enrollmentIdCounter` are `private
  static int` fields.
- ID generation is a **system-wide** concern, not something tied to any individual
  `Student` or `Course` object. There should only ever be one counter per entity
  type, shared by the whole application — not one counter per instance. Making
  these fields static (and the corresponding `getNextStudentId()`,
  `getNextCourseId()`, `getNextEnrollmentId()` methods static) means callers can
  invoke `IdGenerator.getNextStudentId()` directly without needing to create an
  `IdGenerator` object at all, which correctly reflects that there's no per-instance
  state involved.

`InputValidator` methods are also static for the same reason — validation logic is
stateless and doesn't need an instance to operate on.

## Where Inheritance Was Used, and What Was Gained

`Student` and `Trainer` both `extends Person`.

`Person` holds the fields common to anyone in the system: `id`, `firstName`,
`lastName`, `email`. Rather than duplicating these fields and their
getters/setters in both `Student` and `Trainer`, both subclasses inherit them from
`Person` and only add what's specific to them (`batch`/`active` for `Student`,
`specialization` for `Trainer`).

This gave us:

- **Less duplication** — common fields and logic live in one place.
- **Polymorphism** — `Person` declares `getDisplayName()`, and each subclass
  overrides it to add its own formatting (`Student` appends the batch, `Trainer`
  appends the specialization). Code that works with a `Person` reference can call
  `getDisplayName()` without knowing or caring whether the actual object is a
  `Student` or `Trainer` — the correct overridden version runs automatically.
- **A natural use of `super()`** — both subclass constructors call `super(id,
  firstName, lastName, email)` to initialize the inherited fields, rather than
  re-implementing that logic.

## Package Structure Rationale

The codebase is split into `entity`, `service`, `ui`, `exception`, and `util`
packages to keep concerns separated:

- `entity` — plain data-holding classes with encapsulated fields.
- `service` — business logic and validation rules (e.g., "can't enroll a student
  in a course that doesn't exist").
- `ui` — the single `Main` class, responsible only for displaying menus, reading
  input, and calling into services. It deliberately contains no business logic.
- `exception` — custom checked exceptions so error cases (not found, invalid
  input) are explicit and impossible to silently ignore.
- `util` — small stateless helper classes (`IdGenerator`, `InputValidator`) used
  across multiple services.

This separation means, for example, that the menu/console logic could be swapped
for a web UI later without touching the service or entity layers at all.
