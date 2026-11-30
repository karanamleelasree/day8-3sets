import java.util.Scanner;

class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        int choice;

        do {
            System.out.println("1.Add Employee");
            System.out.println("2.View Employees");
            System.out.println("3.Update Employee");
            System.out.println("4.Delete Employee");
            System.out.println("5.Exit");
            choice = sc.nextInt();

            switch(choice) {
                case 1: dao.insertEmployee(); break;
                case 2: dao.displayEmployees(); break;
                case 3: dao.updateEmployee(); break;
                case 4: dao.deleteEmployee(); break;
                case 5: System.out.println("Exit"); break;
                default: System.out.println("Invalid Choice");
            }
        } while(choice != 5);
    }
}