import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeFileHandler {

    private static final String FILE_NAME = "employees.txt";

    // Appends a single employee record to the file
    public void saveEmployee(Employee emp) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(emp.toFileString());
            fw.write(System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Error while saving employee: " + e.getMessage());
        }
    }

    // Reads all employee records from the file
    public List<Employee> loadEmployees() {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    employees.add(Employee.fromFileString(line));
                }
            }
        } catch (IOException e) {
            // No file yet means no employees have been added
        }
        return employees;
    }
}
