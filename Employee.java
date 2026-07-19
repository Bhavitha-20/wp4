import java.io.Serializable;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private int empId;
    private String empName;
    private int empAge;
    private double empSalary;

    public Employee(int empId, String empName, int empAge, double empSalary) {
        this.empId = empId;
        this.empName = empName;
        this.empAge = empAge;
        this.empSalary = empSalary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public int getEmpAge() {
        return empAge;
    }

    public double getEmpSalary() {
        return empSalary;
    }

    // Format used when writing to / reading from the text file
    public String toFileString() {
        return empId + "," + empName + "," + empAge + "," + empSalary;
    }

    public static Employee fromFileString(String line) {
        String[] parts = line.split(",");
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        int age = Integer.parseInt(parts[2].trim());
        double salary = Double.parseDouble(parts[3].trim());
        return new Employee(id, name, age, salary);
    }

    // Matches the required report line format: "120 Sudhir 33 90000.0"
    @Override
    public String toString() {
        return empId + " " + empName + " " + empAge + " " + empSalary;
    }
}
