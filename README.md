# Employee-Management-System

## Project Description
Employee-Management-System is a Java 17 console-based CRUD application that manages employee records using MySQL and JDBC.  
It follows a layered architecture with model, DAO, service, utility, and exception packages for clean separation of concerns.

## Features
1. Add Employee
2. View All Employees
3. Search Employee by ID
4. Update Employee
5. Delete Employee
6. Exit Menu Loop

## Folder Structure
```text
Employee-Management-System/
|
|-- src/
|   |-- Main.java
|   |-- db/
|   |   `-- DBConnection.java
|   |-- model/
|   |   `-- Employee.java
|   |-- dao/
|   |   `-- EmployeeDAO.java
|   |-- service/
|   |   `-- EmployeeService.java
|   |-- util/
|   |   `-- InputValidator.java
|   `-- exception/
|       `-- EmployeeNotFoundException.java
|
|-- database/
|   `-- employee_db.sql
|
|-- screenshots/
|-- lib/
|   `-- mysql-connector-j.jar
|
|-- README.md
|-- .gitignore
`-- LICENSE
```

## Technologies Used
- Java 17
- MySQL 8+
- JDBC (PreparedStatement only)
- VS Code

## Database Setup
1. Open MySQL and run:
   - `database\employee_db.sql`
2. Ensure database `employee_db` and table `employee` are created.
3. Put MySQL Connector/J jar in `lib\mysql-connector-j.jar`.
4. Configure database credentials:
   - Option A: Update defaults in `src\db\DBConnection.java`
   - Option B (recommended): set environment variables  
     `DB_URL`, `DB_USER`, `DB_PASSWORD`

## How to Run
From project root (`Employee-Management-System`):

1. Compile:
   ```bash
   javac -cp "lib\mysql-connector-j.jar" -d out src\Main.java src\db\DBConnection.java src\model\Employee.java src\dao\EmployeeDAO.java src\service\EmployeeService.java src\util\InputValidator.java src\exception\EmployeeNotFoundException.java
   ```
2. Run:
   ```bash
   java -cp "out;lib\mysql-connector-j.jar" Main
   ```

## Screenshots
Add console screenshots in the `screenshots/` folder, for example:
- main-menu.png
- add-employee.png
- view-employees.png

## Future Improvements
1. Add pagination and sorting for employee listing.
2. Add role-based authentication (admin/user).
3. Export data to CSV or Excel.
4. Add unit tests with JUnit and Mockito.
5. Convert to REST API with Spring Boot.

## Interview Questions
1. Why is PreparedStatement preferred over Statement in JDBC?
2. How does DAO pattern improve maintainability?
3. What is the role of the service layer in layered architecture?
4. Why should try-with-resources be used for JDBC resources?
5. How is custom exception handling implemented in this project?
