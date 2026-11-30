import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;
        do {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1: dao.insertStudent(); break;
                case 2: dao.displayStudents(); break;
                case 3: dao.updateStudent(); break;
                case 4: dao.deleteStudent(); break;
                case 5: System.out.println("Exit"); break;
                default: System.out.println("Invalid Choice");
            }
        } while (choice != 5);
    }
}