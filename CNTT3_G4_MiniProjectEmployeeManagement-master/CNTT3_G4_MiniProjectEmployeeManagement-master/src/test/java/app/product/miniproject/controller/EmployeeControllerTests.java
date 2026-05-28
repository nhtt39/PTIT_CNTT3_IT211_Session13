package app.product.miniproject.controller;

import app.product.miniproject.model.entity.Employee;
import app.product.miniproject.service.EmployeeService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private EmployeeService employeeService;

    @Test
    public void testGetAllEmployees_ReturnHttp200() throws Exception {
        // Arrange
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0),
                new Employee(2L, "Tran Thi B", "HR", 12000000.0)
        );
        when(employeeService.getAllEmployees()).thenReturn(employees);

        // Act & Assert
        mockMvc.perform(get("/api/employees")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].fullName").value("Nguyen Van A"));
    }

    @Test
    public void testGetEmployeeById_Found_ReturnHttp200() throws Exception {
        // Arrange
        Long employeeId = 1L;
        Employee employee = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);
        when(employeeService.getEmployeeById(employeeId)).thenReturn(employee);

        // Act & Assert
        mockMvc.perform(get("/api/employees/{id}", employeeId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Nguyen Van A"))
                .andExpect(jsonPath("$.department").value("Engineering"));
    }

    @Test
    public void testGetEmployeeById_NotFound_ReturnHttp404() throws Exception {
        // Arrange
        Long employeeId = 999L;
        when(employeeService.getEmployeeById(employeeId))
                .thenThrow(new RuntimeException("Employee not found"));

        // Act & Assert
        mockMvc.perform(get("/api/employees/{id}", employeeId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testCreateEmployee_Success_ReturnHttp201() throws Exception {
        // Arrange
        Employee newEmployee = new Employee("Nguyen Van F", "IT", 20000000.0);
        Employee createdEmployee = new Employee(6L, "Nguyen Van F", "IT", 20000000.0);
        
        when(employeeService.addEmployee(anyString(), anyString(), anyDouble()))
                .thenReturn(createdEmployee);

        // Act & Assert
        mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newEmployee)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(6))
                .andExpect(jsonPath("$.fullName").value("Nguyen Van F"))
                .andExpect(jsonPath("$.department").value("IT"))
                .andExpect(jsonPath("$.salary").value(20000000.0));
    }
}

