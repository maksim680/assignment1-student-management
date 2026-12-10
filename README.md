# Assignment 1: Student Management System

## Project Overview

The Student Management System is a console-based Java application that collects information for a course and the students enrolled in it. The program allows the user to enter a course name, an instructor name, and details for multiple `Student` objects, then calculates and displays summaries of student performance.

The project uses the following classes:

- **`Student`**: Represents one student and stores their name, ID, major, GPA, and completed credits.
- **`Course`**: Represents a course and stores its name and instructor. It also maintains an array of `Student` objects, demonstrating composition between `Course` and `Student`.
- **`Main`**: Provides the interactive console interface, creates course and student objects, and performs array-based calculations.

The program demonstrates several Java topics learned in the course:

- Object-oriented programming and encapsulation
- Constructors and methods
- Public getters and setters
- Array composition
- Iteration with `for` loops
- Static utility methods
- Console input with `Scanner`
- Overriding `toString()` for readable object output

## Class Descriptions

### `Student`

The `Student` class encapsulates the data associated with a student. Its private fields are:

- `name`: the student's name
- `id`: the student's identification number
- `major`: the student's academic major
- `gpa`: the student's GPA, initially `0.0`
- `credits`: the number of credits completed, initially `0`

The constructor `Student(String name, int id, String major)` initializes the name, ID, and major while setting the GPA and credit count to zero.

The class provides getter and setter methods for each field. Additional methods include:

- `addCredits(int c)` — adds credits to the student's current credit count
- `updateGPA(double newGPA)` — updates the student's GPA
- `isHonors()` — returns `true` when the GPA is at least `3.5`
- `toString()` — returns a readable summary of the student's information

Encapsulation keeps the fields private and allows the class to control how they are accessed or changed.

### `Course`

The `Course` class has private fields for the course name, instructor, and an array of `Student` objects:

- `courseName`
- `instructor`
- `students` — a `Student[]` array

The constructor `Course(String courseName, String instructor, int studentNumber)` creates a course and initializes an array with enough positions for the requested number of students.

`insertStudent(Student s, int index)` places a student at a specific array position. The course can then:

- calculate the average GPA with `courseAvarageGPA()`
- find the student with the most credits using `highestCreditStudent()`
- return the complete student array with `getStudents()`

This is a composition relationship because each `Course` contains `Student` objects. The course owns or manages the collection of students for the purpose of reporting course-level results.

### `Main`

The `Main` class is the application's entry point. It obtains user input and creates a `Course`, then creates and inserts each `Student`.

It also provides methods that operate on a student array:

- `getTopStudent(Student[] arr)` — returns the student with the highest GPA
- `countHonors(Student[] arr)` — counts students whose GPA is at least `3.5`
- `totalCredits(Student[] arr)` — adds the credit totals for all students

## Program Features

- Interactive entry of course and instructor information
- Interactive entry of student ID, name, major, GPA, and credits
- Display of every student's information
- Highest-credit student report
- Course average GPA calculation
- Highest-GPA student report
- Honors student count
- Total credits across all students

## Compile and Run

Run these commands from the repository root:

```bash
javac src/*.java
java -cp src Main
```

The assignment's example commands are also applicable from the `src` directory:

```bash
cd src
javac *.java
java Main
```

## Screenshots

The uploaded screenshots demonstrate successful program execution and student data entry for five students.

### Program Input — Students 1–3

![Program input for students 1–3](docs/screenshots/1.svg)

This screenshot shows the course name `Programming`, instructor `Max`, and the entry of Adel, Mark, and Ayaulym. Their GPAs and credit totals are entered and assigned to `Student` objects.

### Program Input — Students 4–5

![Program input for students 4–5](docs/screenshots/2.svg)

This screenshot shows the remaining two students, Paul and Jack. After all five students are entered, the program stores them in the `Course` object's `Student[]` array and calculates the requested summaries.

### Program Output — Latest Screenshot

![Latest program output screenshot](docs/screenshots/3.png)

This screenshot shows the most recent program output and provides visual evidence of the application's functionality.

## Reflection

Working on this project strengthened my understanding of object-oriented programming, especially encapsulation and composition. Creating private fields and using getters and setters taught me how to control access to object data, while the `Course` and `Student` classes showed how smaller objects can be combined into a more meaningful program structure. I also practiced arrays, loops, constructors, user input, and reporting values using readable object output.

The main challenges were connecting the data between all three classes and ensuring that array indexes and student values remained synchronized. The project also required careful handling of `Scanner` input and calculations that iterate through every student. Encapsulation made the code easier to maintain by separating data storage from operations, and OOP principles made the responsibilities of `Student`, `Course`, and `Main` more clear and organized.
