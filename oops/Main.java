class Student {
    int studentId;
    String studentName;
    Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }
}
class ScholarshipStudent extends Student {
    double scholarshipAmount;
    ScholarshipStudent(int studentId, String studentName, double scholarshipAmount) {
        super(studentId, studentName);
        this.scholarshipAmount = scholarshipAmount;
    }
    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Scholarship Amount: " + scholarshipAmount);
    }
}
public class Main {
    public static void main(String[] args) {
        ScholarshipStudent s = new ScholarshipStudent(101, "Ravi", 10000);
        s.displayDetails();
    }
}