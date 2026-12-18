# Student Management System (Java, OOP)

A basic console application in Java for managing student records. It is written to show the four core OOP concepts clearly, with comments in the code explaining each one.

## Features

- Add undergraduate (UG) or postgraduate (PG) students
- View all students, search by roll number, filter by department
- Update CGPA and delete students (with confirmation)
- Report: total students, average CGPA, top 3 students, total fees
- Input validation (email format, roll number format, CGPA 0–10, year limits) with clear error messages
- Duplicate roll numbers are rejected

## OOP concepts used

| Concept | Where | How |
| ------- | ----- | --- |
| **Encapsulation** | `Person`, `Student` | Fields are `private`; they are read and changed only through getters and setters, which validate the values first. `rollNo` is `final`. |
| **Inheritance** | `Person` → `Student` → `UndergraduateStudent` / `PostgraduateStudent` | Subclasses reuse the parent's fields and methods and call the parent constructor with `super(...)`. `StudentNotFoundException` extends `Exception`. |
| **Polymorphism** | `calculateFee()`, `displayInfo()`, `addStudent(...)` | *Runtime:* UG and PG students override `calculateFee()` and `displayInfo()`, and the right version runs for each object in one `List<Student>`. *Compile-time:* `StudentManager.addStudent` is overloaded for UG and PG students. |
| **Abstraction** | `Person`, `Student` (abstract classes), `StudentRepository` (interface) | Abstract classes declare methods such as `getRole()` and `calculateFee()` that subclasses must implement. `StudentManager` uses the `StudentRepository` interface, not a concrete storage class. |

## Class diagram

```
             Person (abstract)
             - name, email
             + getRole()  [abstract]
             + displayInfo()
                   |
             Student (abstract)
             - rollNo, department, year, cgpa
             + calculateFee()  [abstract]
              /               \
UndergraduateStudent     PostgraduateStudent
 4-year course            2-year course, researchTopic
 10% merit discount       research grant

StudentRepository (interface) <--- InMemoryStudentRepository (ArrayList)
StudentManager  ---uses--->  StudentRepository
Main            ---uses--->  StudentManager
```

## How to run

Requires Java 17 or later.

```bash
cd src
javac *.java
java Main
```

The app starts with 3 sample students so you can try every option straight away.

## Sample output

```
=== Student Management System ===

1. Add student
2. View all students
...
Choose an option: 2
CSE-101    | UG Student: Asha Rao (asha@example.com) | Dept: CSE   | Year: 3 | CGPA: 9.20 | Fee: Rs 135,000
ECE-102    | UG Student: Ravi Kumar (ravi@example.com) | Dept: ECE   | Year: 2 | CGPA: 7.80 | Fee: Rs 150,000
MT-201     | PG Student: Neha Singh (neha@example.com) | Dept: CSE   | Year: 1 | CGPA: 8.60 | Fee: Rs 175,000 | Research: Network Security
```

## Project structure

```
src/
  Person.java                     abstract base class
  Student.java                    abstract student class
  UndergraduateStudent.java       UG student
  PostgraduateStudent.java        PG student
  StudentRepository.java          storage interface
  InMemoryStudentRepository.java  ArrayList implementation
  StudentManager.java             business logic
  StudentNotFoundException.java   custom exception
  Main.java                       console menu
```

## Possible next steps

- Save records to a file or a MySQL database (a new `StudentRepository` implementation)
- Add JUnit tests
- Add a teacher class that also extends `Person`
