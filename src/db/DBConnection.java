package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Provides MySQL database connections for the application.
 */
public final class DBConnection {
    private static final String URL = getEnvOrDefault(
            "DB_URL",
            "jdbc:mysql://localhost:3306/employee_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
    private static final String USER = getEnvOrDefault("DB_USER", "root");
    private static final String PASSWORD = getEnvOrDefault("DB_PASSWORD", "root");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException exception) {
            throw new IllegalStateException(
                    "MySQL JDBC Driver not found. Add mysql-connector-j.jar to the lib folder.",
                    exception);
        }
    }

    private DBConnection() {
    }

    /**
     * Returns a new JDBC connection.
     *
     * @return database connection
     * @throws SQLException when connection fails
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Reads an environment variable with a fallback value.
     *
     * @param key environment variable name
     * @param defaultValue fallback value
     * @return configured value
     */
    private static String getEnvOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }
}
