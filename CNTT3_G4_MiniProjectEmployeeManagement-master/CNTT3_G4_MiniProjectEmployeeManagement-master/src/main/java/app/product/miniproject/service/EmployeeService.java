package app.product.miniproject.service;

import app.product.miniproject.model.entity.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * EmployeeService handles all business logic for employee management
 */
@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    // In-memory storage for employees
    private final List<Employee> employees = new ArrayList<>();

    // Auto-increment ID generator
    private final AtomicLong idGenerator = new AtomicLong(5);

    /**
     * Initialize service with sample data
     */
    public EmployeeService() {
        // Initialize with sample data
        employees.add(new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0));
        employees.add(new Employee(2L, "Tran Thi B", "Human Resources", 12000000.0));
        employees.add(new Employee(3L, "Le Van C", "Finance", 13500000.0));
        employees.add(new Employee(4L, "Pham Thi D", "Marketing", 11000000.0));
        employees.add(new Employee(5L, "Hoang Van E", "Engineering", 18000000.0));
    }

    /**
     * Get all employees
     * @return List of all employees
     */
    public List<Employee> getAllEmployees() {
        logger.info("Retrieving all employees from memory");
        return new ArrayList<>(employees);
    }

    /**
     * Get employee by ID
     * @param id Employee ID
     * @return Employee if found
     * @throws RuntimeException if employee not found
     */
    public Employee getEmployeeById(Long id) {
        logger.info("Searching for employee with id: {}", id);
        Optional<Employee> employee = employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();

        if (employee.isEmpty()) {
            logger.warn("Employee not found with id: {}", id);
            throw new RuntimeException("Employee not found with id: " + id);
        }

        return employee.get();
    }

    /**
     * Add a new employee
     * @param fullName Employee full name
     * @param department Employee department
     * @param salary Employee salary
     * @return Created employee with auto-generated ID
     * @throws IllegalArgumentException if validation fails
     */
    public Employee addEmployee(String fullName, String department, Double salary) {
        logger.info("Adding new employee with name: {}, department: {}, salary: {}", fullName, department, salary);

        // Validate input
        if (fullName == null || fullName.trim().isEmpty()) {
            logger.error("Invalid employee name: fullName is empty");
            throw new IllegalArgumentException("Employee full name cannot be empty");
        }

        if (department == null || department.trim().isEmpty()) {
            logger.error("Invalid department: department is empty");
            throw new IllegalArgumentException("Department cannot be empty");
        }

        if (salary == null || salary <= 0) {
            logger.error("Invalid salary: salary must be greater than 0");
            throw new IllegalArgumentException("Salary must be greater than 0");
        }

        // Generate ID and create employee
        Long newId = idGenerator.incrementAndGet();
        Employee employee = new Employee(newId, fullName, department, salary);
        employees.add(employee);

        logger.info("Employee added successfully with id: {}", newId);
        return employee;
    }

    /**
     * Update employee information
     * @param id Employee ID
     * @param fullName New full name
     * @param department New department
     * @param salary New salary
     * @return Updated employee
     * @throws RuntimeException if employee not found
     * @throws IllegalArgumentException if validation fails
     */
    public Employee updateEmployee(Long id, String fullName, String department, Double salary) {
        logger.info("Updating employee with id: {}", id);

        Employee employee = getEmployeeById(id);

        // Validate input
        if (fullName == null || fullName.trim().isEmpty()) {
            logger.error("Invalid employee name: fullName is empty");
            throw new IllegalArgumentException("Employee full name cannot be empty");
        }

        if (department == null || department.trim().isEmpty()) {
            logger.error("Invalid department: department is empty");
            throw new IllegalArgumentException("Department cannot be empty");
        }

        if (salary == null || salary <= 0) {
            logger.error("Invalid salary: salary must be greater than 0");
            throw new IllegalArgumentException("Salary must be greater than 0");
        }

        // Update employee information
        employee.setFullName(fullName);
        employee.setDepartment(department);
        employee.setSalary(salary);

        logger.info("Employee with id: {} updated successfully", id);
        return employee;
    }

    /**
     * Delete employee by ID
     * @param id Employee ID
     * @throws RuntimeException if employee not found
     */
    public void deleteEmployee(Long id) {
        logger.info("Deleting employee with id: {}", id);

        Employee employee = getEmployeeById(id);
        employees.remove(employee);

        logger.info("Employee with id: {} deleted successfully", id);
    }
}

