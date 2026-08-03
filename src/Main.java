import exception.EmployeeNotFoundException;
import model.Employee;
import service.EmployeeService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point and console UI for the Employee Management System.
 */
public class Main {
    private final EmployeeService employeeService;
    private final Scanner scanner;

    /**
     * Creates the application with required dependencies.
     */
    public Main() {
        this.employeeService = new EmployeeService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the application menu loop.
     */
    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter Choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> searchEmployee();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> {
                    System.out.println("Exiting Employee Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please select a value from 1 to 6.");
            }
        }
    }

    /**
     * Displays the main menu.
     */
    private void printMenu() {
        System.out.println();
        System.out.println("===== Employee Management System =====");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Exit");
    }

    /**
     * Handles add employee flow.
     */
    private void addEmployee() {
        try {
            int id = readInt("Enter Employee ID: ");
            String name = readText("Enter Employee Name: ");
            String department = readText("Enter Department: ");
            double salary = readDouble("Enter Salary: ");

            Employee employee = new Employee(id, name, department, salary);
            employeeService.addEmployee(employee);
            System.out.println("Employee added successfully.");
        } catch (IllegalArgumentException | SQLException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    /**
     * Handles view all employees flow.
     */
    private void viewAllEmployees() {
        try {
            List<Employee> employees = employeeService.getAllEmployees();
            if (employees.isEmpty()) {
                System.out.println("No employees found.");
                return;
            }

            printTableHeader();
            for (Employee employee : employees) {
                printEmployeeRow(employee);
            }
        } catch (SQLException exception) {
            System.out.println("Error: Unable to fetch employees. " + exception.getMessage());
        }
    }

    /**
     * Handles search employee by ID flow.
     */
    private void searchEmployee() {
        try {
            int id = readInt("Enter Employee ID to search: ");
            Employee employee = employeeService.getEmployeeById(id);

            printTableHeader();
            printEmployeeRow(employee);
        } catch (IllegalArgumentException | SQLException | EmployeeNotFoundException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    /**
     * Handles update employee flow.
     */
    private void updateEmployee() {
        try {
            int id = readInt("Enter Employee ID to update: ");
            String name = readText("Enter Updated Name: ");
            String department = readText("Enter Updated Department: ");
            double salary = readDouble("Enter Updated Salary: ");

            Employee employee = new Employee(id, name, department, salary);
            employeeService.updateEmployee(employee);
            System.out.println("Employee updated successfully.");
        } catch (IllegalArgumentException | SQLException | EmployeeNotFoundException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    /**
     * Handles delete employee flow.
     */
    private void deleteEmployee() {
        try {
            int id = readInt("Enter Employee ID to delete: ");
            employeeService.deleteEmployee(id);
            System.out.println("Employee deleted successfully.");
        } catch (IllegalArgumentException | SQLException | EmployeeNotFoundException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    /**
     * Reads and validates integer input.
     *
     * @param prompt prompt text
     * @return parsed integer
     */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }

    /**
     * Reads and validates decimal input.
     *
     * @param prompt prompt text
     * @return parsed double
     */
    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please enter a valid decimal value.");
            }
        }
    }

    /**
     * Reads text input from console.
     *
     * @param prompt prompt text
     * @return user input text
     */
    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Prints tabular header for employee data.
     */
    private void printTableHeader() {
        System.out.println();
        System.out.printf("%-8s %-25s %-20s %-12s%n", "ID", "Name", "Department", "Salary");
        System.out.println("---------------------------------------------------------------------");
    }

    /**
     * Prints one employee row in table format.
     *
     * @param employee employee to print
     */
    private void printEmployeeRow(Employee employee) {
        System.out.printf(
                "%-8d %-25s %-20s %-12.2f%n",
                employee.getId(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary());
    }

    /**
     * Program entry point.
     *
     * @param args CLI arguments
     */
    public static void main(String[] args) {
        new Main().start();
    }
}
