package app.product.miniproject.service;

import app.product.miniproject.model.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTests {

    @InjectMocks
    private EmployeeService employeeService;

    @BeforeEach
    public void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    public void getAllEmployees_ReturnList() {
        // Act
        List<Employee> employees = employeeService.getAllEmployees();

        // Assert
        assertNotNull(employees);
        assertFalse(employees.isEmpty());
        assertEquals(5, employees.size());
    }

    @Test
    public void getById_Found() {
        // Arrange
        Long employeeId = 1L;
        String expectedName = "Nguyen Van A";

        // Act
        Employee employee = employeeService.getEmployeeById(employeeId);

        // Assert
        assertNotNull(employee);
        assertEquals(employeeId, employee.getId());
        assertEquals(expectedName, employee.getFullName());
    }

    @Test
    public void getById_NotFound_ThrowException() {
        // Arrange
        Long nonExistentId = 999L;

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            employeeService.getEmployeeById(nonExistentId);
        });
    }

    @Test
    public void addEmployee_Success() {
        // Arrange
        String fullName = "Nguyen Van F";
        String department = "IT";
        Double salary = 20000000.0;

        // Act
        Employee createdEmployee = employeeService.addEmployee(fullName, department, salary);

        // Assert
        assertNotNull(createdEmployee);
        assertNotNull(createdEmployee.getId());
        assertEquals(fullName, createdEmployee.getFullName());
        assertEquals(department, createdEmployee.getDepartment());
        assertEquals(salary, createdEmployee.getSalary());

        // Verify the employee can be retrieved
        Employee retrievedEmployee = employeeService.getEmployeeById(createdEmployee.getId());
        assertEquals(createdEmployee.getId(), retrievedEmployee.getId());
    }

    @Test
    public void deleteEmployee_RemovesCorrectElement() {
        // Arrange
        Long employeeId = 1L;
        List<Employee> beforeDelete = employeeService.getAllEmployees();
        int initialSize = beforeDelete.size();

        // Act
        employeeService.deleteEmployee(employeeId);

        // Assert
        List<Employee> afterDelete = employeeService.getAllEmployees();
        assertEquals(initialSize - 1, afterDelete.size());

        // Verify the deleted employee cannot be found
        assertThrows(RuntimeException.class, () -> {
            employeeService.getEmployeeById(employeeId);
        });
    }
}

