package service;

import dao.EmployeeDAO;
import exception.EmployeeNotFoundException;
import model.Employee;
import util.InputValidator;

import java.sql.SQLException;
import java.util.List;

/**
 * Contains employee business logic and validation rules.
 */
public class EmployeeService {
    private final EmployeeDAO employeeDAO;

    /**
     * Creates service with default DAO dependency.
     */
    public EmployeeService() {
        this.employeeDAO = new EmployeeDAO();
    }

    /**
     * Adds a new employee after validation.
     *
     * @param employee employee to add
     * @throws SQLException when database operation fails
     */
    public void addEmployee(Employee employee) throws SQLException {
        validateEmployee(employee);

        if (employeeDAO.existsById(employee.getId())) {
            throw new IllegalArgumentException("Employee ID already exists. Please use a unique ID.");
        }

        boolean inserted = employeeDAO.addEmployee(employee);
        if (!inserted) {
            throw new SQLException("Unable to add employee. Please try again.");
        }
    }

    /**
     * Returns all employees.
     *
     * @return list of employees
     * @throws SQLException when database operation fails
     */
    public List<Employee> getAllEmployees() throws SQLException {
        return employeeDAO.getAllEmployees();
    }

    /**
     * Returns employee details by ID.
     *
     * @param id employee ID
     * @return employee object
     * @throws SQLException when database operation fails
     * @throws EmployeeNotFoundException when employee does not exist
     */
    public Employee getEmployeeById(int id) throws SQLException, EmployeeNotFoundException {
        InputValidator.validateEmployeeId(id);

        return employeeDAO.getEmployeeById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee with ID " + id + " was not found."));
    }

    /**
     * Updates an existing employee.
     *
     * @param employee employee with updated details
     * @throws SQLException when database operation fails
     * @throws EmployeeNotFoundException when employee does not exist
     */
    public void updateEmployee(Employee employee) throws SQLException, EmployeeNotFoundException {
        validateEmployee(employee);

        if (!employeeDAO.existsById(employee.getId())) {
            throw new EmployeeNotFoundException(
                    "Cannot update. Employee with ID " + employee.getId() + " does not exist.");
        }

        boolean updated = employeeDAO.updateEmployee(employee);
        if (!updated) {
            throw new SQLException("Unable to update employee. Please try again.");
        }
    }

    /**
     * Deletes an employee by ID.
     *
     * @param id employee ID
     * @throws SQLException when database operation fails
     * @throws EmployeeNotFoundException when employee does not exist
     */
    public void deleteEmployee(int id) throws SQLException, EmployeeNotFoundException {
        InputValidator.validateEmployeeId(id);

        if (!employeeDAO.existsById(id)) {
            throw new EmployeeNotFoundException(
                    "Cannot delete. Employee with ID " + id + " does not exist.");
        }

        boolean deleted = employeeDAO.deleteEmployee(id);
        if (!deleted) {
            throw new SQLException("Unable to delete employee. Please try again.");
        }
    }

    /**
     * Validates all employee fields.
     *
     * @param employee employee to validate
     */
    private void validateEmployee(Employee employee) {
        InputValidator.validateEmployeeId(employee.getId());
        InputValidator.validateName(employee.getName());
        InputValidator.validateDepartment(employee.getDepartment());
        InputValidator.validateSalary(employee.getSalary());
    }
}
