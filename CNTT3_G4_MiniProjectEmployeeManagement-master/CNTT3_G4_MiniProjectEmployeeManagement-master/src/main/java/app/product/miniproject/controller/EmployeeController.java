package app.product.miniproject.controller;

import app.product.miniproject.model.entity.Employee;
import app.product.miniproject.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * EmployeeController handles HTTP requests for employee management
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * GET /api/employees - Retrieve all employees
     * @return List of all employees with HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        logger.info("GET /api/employees called");
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    /**
     * GET /api/employees/{id} - Retrieve employee by ID
     * @param id Employee ID
     * @return Employee details with HTTP 200 OK, or 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        logger.info("GET /api/employees/{} called", id);
        try {
            Employee employee = employeeService.getEmployeeById(id);
            return ResponseEntity.ok(employee);
        } catch (RuntimeException e) {
            logger.error("Error retrieving employee with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * POST /api/employees - Create a new employee
     * @param employee Employee data (without ID)
     * @return Created employee with HTTP 201 Created, or 400 Bad Request
     */
    @PostMapping
    public ResponseEntity<?> createEmployee(@RequestBody Employee employee) {
        logger.info("POST /api/employees called");
        try {
            Employee createdEmployee = employeeService.addEmployee(
                    employee.getFullName(),
                    employee.getDepartment(),
                    employee.getSalary()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid employee data: {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    /**
     * PUT /api/employees/{id} - Update existing employee
     * @param id Employee ID
     * @param employee Updated employee data
     * @return Updated employee with HTTP 200 OK, or 404 Not Found / 400 Bad Request
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        logger.info("PUT /api/employees/{} called", id);
        try {
            Employee updatedEmployee = employeeService.updateEmployee(
                    id,
                    employee.getFullName(),
                    employee.getDepartment(),
                    employee.getSalary()
            );
            return ResponseEntity.ok(updatedEmployee);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid employee data: {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (RuntimeException e) {
            logger.error("Error updating employee with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/employees/{id} - Delete employee
     * @param id Employee ID
     * @return HTTP 204 No Content on success, or 404 Not Found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        logger.info("DELETE /api/employees/{} called", id);
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            logger.error("Error deleting employee with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Simple error response class
     */
    public static class ErrorResponse {
        public String message;

        public ErrorResponse(String message) {
            this.message = message;
        }
    }
}

