package dao;

import db.DBConnection;
import model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Handles all employee-related database operations.
 */
public class EmployeeDAO {
    private static final String INSERT_EMPLOYEE =
            "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL_EMPLOYEES =
            "SELECT id, name, department, salary FROM employee ORDER BY id";
    private static final String SELECT_EMPLOYEE_BY_ID =
            "SELECT id, name, department, salary FROM employee WHERE id = ?";
    private static final String UPDATE_EMPLOYEE =
            "UPDATE employee SET name = ?, department = ?, salary = ? WHERE id = ?";
    private static final String DELETE_EMPLOYEE =
            "DELETE FROM employee WHERE id = ?";

    /**
     * Inserts a new employee record.
     *
     * @param employee employee to insert
     * @return true if inserted
     * @throws SQLException when query execution fails
     */
    public boolean addEmployee(Employee employee) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_EMPLOYEE)) {
            statement.setInt(1, employee.getId());
            statement.setString(2, employee.getName());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Fetches all employees.
     *
     * @return list of employees
     * @throws SQLException when query execution fails
     */
    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> employees = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_EMPLOYEES);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                employees.add(mapEmployee(resultSet));
            }
        }

        return employees;
    }

    /**
     * Finds an employee by ID.
     *
     * @param id employee ID
     * @return optional employee
     * @throws SQLException when query execution fails
     */
    public Optional<Employee> getEmployeeById(int id) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_EMPLOYEE_BY_ID)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapEmployee(resultSet));
                }
                return Optional.empty();
            }
        }
    }

    /**
     * Updates an employee record.
     *
     * @param employee employee with updated data
     * @return true if updated
     * @throws SQLException when query execution fails
     */
    public boolean updateEmployee(Employee employee) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_EMPLOYEE)) {
            statement.setString(1, employee.getName());
            statement.setString(2, employee.getDepartment());
            statement.setDouble(3, employee.getSalary());
            statement.setInt(4, employee.getId());
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Deletes an employee by ID.
     *
     * @param id employee ID
     * @return true if deleted
     * @throws SQLException when query execution fails
     */
    public boolean deleteEmployee(int id) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_EMPLOYEE)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    /**
     * Checks if an employee ID already exists.
     *
     * @param id employee ID
     * @return true if ID exists
     * @throws SQLException when query execution fails
     */
    public boolean existsById(int id) throws SQLException {
        return getEmployeeById(id).isPresent();
    }

    /**
     * Maps the current row in ResultSet to an Employee object.
     *
     * @param resultSet query result set
     * @return mapped employee
     * @throws SQLException when mapping fails
     */
    private Employee mapEmployee(ResultSet resultSet) throws SQLException {
        return new Employee(
                resultSet.getInt("id"),
                resultSet.getString("name"),
                resultSet.getString("department"),
                resultSet.getDouble("salary"));
    }
}
