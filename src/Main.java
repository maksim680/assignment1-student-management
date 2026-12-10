import java.util.Scanner;

public class Main {
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        double max = arr[0].getGpa();
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getGpa() > max) {
                max = arr[i].getGpa();
                index = i;
            }
        }
        return arr[index];
    }

    public static int countHonors(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            count += arr[i].getCredits();
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter course name: ");
        String courseName = obj.nextLine();
        System.out.print("Enter instructor: ");
        String instructor = obj.nextLine();
        System.out.print("Enter number of students: ");
        int n = obj.nextInt();
        obj.nextLine();

        Course course = new Course(courseName, instructor, n);
        for (int i = 0; i < n; i++) {
            System.out.println("Enter student " + (i + 1) + ": ");
            System.out.print("id: ");
            int id = obj.nextInt();
            obj.nextLine();
            System.out.print("name: ");
            String name = obj.nextLine();
            System.out.print("major: ");
            String major = obj.nextLine();
            Student stud = new Student(name, id, major);
            System.out.print("gpa: ");
            double gpa = obj.nextDouble();
            System.out.print("credits: ");
            int credits = obj.nextInt();
            stud.updateGPA(gpa);
            stud.addCredits(credits);
            course.insertStudent(stud, i);
            obj.nextLine();
        }

        Student[] students = course.getStudents();
        for (int i = 0; i < n; i++) {
            System.out.println(students[i].toString());
        }
        System.out.println("Highest credit Student: \n" + course.highestCreditStudent().toString());
        System.out.println("Avg gpa: " + course.courseAvarageGPA());
        System.out.println("Top Student:");
        Student topStudent = getTopStudent(students);
        System.out.println(topStudent.toString());
        System.out.println("Number of honored students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
        obj.close();
    }
}
