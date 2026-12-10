public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int studentNumber) {
        this.courseName = courseName;
        this.instructor = instructor;
        students = new Student[studentNumber];
    }

    public void insertStudent(Student s, int index) {
        students[index] = s;
    }

    public double courseAvarageGPA() {
        double gpa = 0.0;
        for (int i = 0; i < students.length; i++) {
            gpa += students[i].getGpa();
        }
        return gpa / students.length;
    }

    public Student highestCreditStudent() {
        int max = students[0].getCredits();
        int index = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getCredits() > max) {
                max = students[i].getCredits();
                index = i;
            }
        }
        return students[index];
    }

    public Student[] getStudents() {
        return students;
    }
}
