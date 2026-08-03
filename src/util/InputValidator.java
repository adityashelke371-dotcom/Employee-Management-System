package util;

/**
 * Provides validation rules for employee input data.
 */
public final class InputValidator {
    private InputValidator() {
    }

    /**
     * Validates employee ID.
     *
     * @param id employee ID
     * @throws IllegalArgumentException when ID is invalid
     */
    public static void validateEmployeeId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Employee ID must be a positive number.");
        }
    }

    /**
     * Validates employee name.
     *
     * @param name employee name
     * @throws IllegalArgumentException when name is invalid
     */
    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }
    }

    /**
     * Validates employee department.
     *
     * @param department employee department
     * @throws IllegalArgumentException when department is invalid
     */
    public static void validateDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
    }

    /**
     * Validates employee salary.
     *
     * @param salary employee salary
     * @throws IllegalArgumentException when salary is invalid
     */
    public static void validateSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
    }
}
