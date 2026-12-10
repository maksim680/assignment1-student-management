public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, int id, String major) {
        gpa = 0.0;
        credits = 0;
        this.name = name;
        this.id = id;
        this.major = major;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }
    public int getCredits() { return credits; }

    public void setCredits(int credits) { this.credits = credits; }
    public void setName(String name) { this.name = name; }
    public void setId(int id) { this.id = id; }
    public void setMajor(String major) { this.major = major; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public void addCredits(int c) {
        this.credits += c;
    }

    public void updateGPA(double newGPA) {
        this.gpa = newGPA;
    }

    public boolean isHonors() {
        return this.gpa >= 3.5;
    }

    @Override
    public String toString() {
        return " id: " + this.id + "  name: " + this.name
                + "  major: " + this.major + "  gpa: " + this.gpa
                + "  credits: " + this.credits;
    }
}
