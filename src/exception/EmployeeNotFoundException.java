package exception;

/**
 * Thrown when an employee is not found for a given identifier.
 */
public class EmployeeNotFoundException extends Exception {
    /**
     * Creates an exception with a custom message.
     *
     * @param message error message
     */
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
