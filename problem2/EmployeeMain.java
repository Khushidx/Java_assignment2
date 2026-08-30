package constructorstatic.problem2;

public class EmployeeMain {

    public static void main(String[] args) {

        // Set company name
        Employee.setCompanyName("Microsoft");

        // Create employees using parameterized constructor
        Employee employee1 = new Employee(
                "E101",
                "Cookie",
                50000.0
        );

        Employee employee2 = new Employee(
                "E102",
                "Alex",
                60000.0
        );

        // Create employee using no-argument constructor
        Employee employee3 = new Employee();

        // Raise salary of employee1
        employee1.raiseSalary(5000.0);

        // Create an array of employees
        Employee[] employees = {
                employee1,
                employee2,
                employee3
        };

        System.out.println("===== ALL EMPLOYEE DETAILS =====");
        System.out.println();

        // Print all employees
        Employee.printAllEmployees(employees);

        // Print total employee count
        Employee.printEmployeeCount();
    }
}