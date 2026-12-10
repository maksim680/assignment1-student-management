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

The assignment's requested example commands are also applicable from the `src` directory:

```bash
cd src
javac *.java
java Main
```

## Example Program Workflow

1. Enter the course name and instructor name.
2. Enter the number of students.
3. Enter each student's ID, name, major, GPA, and credit count.
4. Review the list of students and the generated summaries.

Example input:

```text
Enter course name: Introduction to Programming
Enter instructor: Dr. Smith
Enter number of students: 2

Student 1
id: 1001
name: Alex
major: Computer Science
gpa: 3.8
credits: 30

Student 2
id: 1002
name: Jamie
major: Mathematics
gpa: 3.2
credits: 24
```

Example output summary:

```text
Highest credit Student:
 id: 1001  name: Alex  major: Computer Science  gpa: 3.8  credits: 30

Avg gpa: 3.5
Top Student:
 id: 1001  name: Alex  major: Computer Science  gpa: 3.8  credits: 30
Number of honored students: 1
Total credits: 54
```

## Screenshots

Add screenshots of the actual program run to this section. The screenshots should clearly demonstrate successful student entry and the generated reports.

### Program Input

<!-- Replace this placeholder with an image from your repository, such as: -->
<!-- ![Program input and student entry](screenshots/program-input.png) -->

**Screenshot placeholder:** Enter the course name, instructor, and student details in the console.

### Program Output

<!-- Replace this placeholder with an image from your repository, such as: -->
<!-- ![Program output summary](screenshots/program-output.png) -->

**Screenshot placeholder:** Display all students, the highest-credit student, average GPA, top student, honors count, and total credits.

To add screenshots:

1. Create a `screenshots` folder in the repository.
2. Add `.png` or `.jpg` images of the program in action.
3. Replace the placeholder lines above with Markdown image links.

## Reflection

Working on this project strengthened my understanding of object-oriented programming, especially encapsulation and composition. Creating private fields and using getters and setters taught me how to control access to object data, while the `Course` and `Student` classes showed how smaller objects can be combined into a more meaningful program structure. I also practiced arrays, loops, constructors, user input, and reporting values using readable object output.

The main challenges were connecting the data between all three classes and ensuring that array indexes and student values remained synchronized. The project also required careful handling of `Scanner` input and calculations that iterate through every student. Encapsulation made the code easier to maintain by separating data storage from operations, and OOP principles made the responsibilities of `Student`, `Course`, and `Main` more clear and organized.
