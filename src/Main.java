import java.util.Scanner;
public class Main {
    static class Student {
        private String name;
        private int id;
        private String major;
        private double gpa;
        private int credits;
        public Student(String name, int id, String major) {
            gpa = 0.0f;
            credits = 0;
            this.name = name;
            this.id = id;
            this.major = major;
        }
        public String getName() {
            return name;
        }
        public int getId() {
            return id;
        }
        public String getMajor() {
            return major;
        }
        public double getGpa() {
            return gpa;
        }
        public int getCredits() {
            return credits;
        }
        public void setCredits(int credits) {
            this.credits = credits;
        }
        public void setName(String name) {
            this.name = name;
        }
        public void setId(int id) {
            this.id = id;
        }
        public void setMajor(String major) {
            this.major = major;
        }
        public void setGpa(double gpa) {
            this.gpa = gpa;
        }
        private void addCredits(int c) {
            this.credits += c;
        }
        private void updateGPA(double newGPA) {
            this.gpa = newGPA;
        }
        private boolean isHonors(){
            if(this.gpa >= 3.5){
                return true;
            }
            else{
                return false;
            }
        }
        public String toString(){
            return " id: " + this.id + "  name: " + this.name + "  major: " + this.major + "  gpa: " + this.gpa + "  credits: " + this.credits;
        }
    }
    static class Course{
        private String courseName;
        private String instructor;
        private Student[] students;
        public Course(String courseName, String instructor, int studentNumber){
            this.courseName = courseName;
            this.instructor = instructor;
            students = new Student[studentNumber];
        }
        private void insertStudent(Student s, int index){
            students[index] = s;
        }
        private double courseAvarageGPA(){
            int n =  students.length;
            double gpa = 0.0f;
            for(int i = 0; i < n; i++){
                gpa = gpa + students[i].getGpa();
            }
            return gpa/n;
        }
        public Student highestCreditStudent(){
            int max = students[0].getCredits();
            int index = 0;
            for(int i = 0; i < students.length; i++){
                if(students[i].getCredits() > max){
                    max = students[i].getCredits();
                    index = i;
                }
            }
            return students[index];
        }
    }
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        } else {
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
    }
    public static int countHonors(Student[] arr){
        if (arr == null || arr.length == 0) {
            return 0;
        }
        else{
            int count = 0;
            for(int i = 0; i < arr.length; i++){
                if(arr[i].isHonors()){
                    count++;
                }
            }
            return count;
        }
    }
    public static int totalCredits(Student[] arr){
        if (arr == null || arr.length == 0) {
            return 0;
        }
        else{
            int count = 0;
            for(int i = 0; i < arr.length; i++){
                count += arr[i].credits;
            }
            return count;
        }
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
        for(int i = 0; i < n; i++) {
            System.out.println("Enter student " + (i + 1) + ": ");
            System.out.print("id: ");
            int id = obj.nextInt();
            obj.nextLine();
            System.out.print("name: ");
            String name = obj.nextLine();
            System.out.print("major: ");
            String major = obj.nextLine();
            Student stud = new Student(name,id,major);
            System.out.print("gpa: ");
            double gpa = obj.nextDouble();
            System.out.print("credits: ");
            int credits = obj.nextInt();
            stud.updateGPA(gpa);
            stud.addCredits(credits);
            course.insertStudent(stud,i);
            obj.nextLine();
        }
        for(int i = 0; i < n; i++) {
            System.out.println(course.students[i].toString());
        }
        System.out.println("Highest credit Student: \n"+course.highestCreditStudent().toString());
        System.out.println("Avg gpa: " + course.courseAvarageGPA());
        System.out.println("Top Student:");
        Student topStudent = getTopStudent(course.students);
        System.out.println(topStudent.toString());
        System.out.println("Number of honored students: " + countHonors(course.students));
        System.out.println("Total credits: " + totalCredits(course.students));
        obj.close();
    }
}
