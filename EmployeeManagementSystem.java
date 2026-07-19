import java.util.List;
import java.util.Scanner;

public class EmployeeManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        boolean running = true;

        while (running) {
            System.out.println("Main Menu");
            System.out.println("1. Add an Employee");
            System.out.println("2. Display All");
            System.out.println("3. Exit");

            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1:
                    addEmployee(sc, fileHandler);
                    break;
                case 2:
                    displayAll(fileHandler);
                    break;
                case 3:
                    System.out.println("Exiting the System");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1, 2 or 3.");
            }
        }
        sc.close();
    }

    private static void addEmployee(Scanner sc, EmployeeFileHandler fileHandler) {
        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Employee Age: ");
        int age = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Enter Employee Salary: ");
        double salary = Double.parseDouble(sc.nextLine().trim());

        Employee emp = new Employee(id, name, age, salary);
        fileHandler.saveEmployee(emp);
    }

    private static void displayAll(EmployeeFileHandler fileHandler) {
        List<Employee> employees = fileHandler.loadEmployees();
        System.out.println("----Report-----");
        for (Employee emp : employees) {
            System.out.println(emp.toString());
        }
        System.out.println("----End of Report-----");
    }
}
