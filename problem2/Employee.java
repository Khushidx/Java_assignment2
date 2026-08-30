package constructorstatic.problem2;

public class Employee {

    // Instance variables
    String employeeId;
    String employeeName;
    double salary;

    // Static variables
    static String companyName = "Default Company";
    static int employeeCount = 0;

    // Parameterized constructor
    public Employee(String employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;

        employeeCount++;
    }

    // No-argument constructor
    public Employee() {
        employeeId = "Unknown";
        employeeName = "Unknown";
        salary = 0.0;

        employeeCount++;
    }

    // Method to raise salary
    public void raiseSalary(double amount) {
        salary = salary + amount;
    }

    // Method to print employee details
    public void printEmployeeDetails() {
        System.out.println("Company Name: " + companyName);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }

    // Static method to set company name
    public static void setCompanyName(String name) {
        companyName = name;
    }

    // Static method to print employee count
    public static void printEmployeeCount() {
        System.out.println("Total Employees: " + employeeCount);
    }

    // Static method to print all employees
    public static void printAllEmployees(Employee[] employees) {

        for (Employee employee : employees) {
            employee.printEmployeeDetails();
            System.out.println();
        }
    }
}