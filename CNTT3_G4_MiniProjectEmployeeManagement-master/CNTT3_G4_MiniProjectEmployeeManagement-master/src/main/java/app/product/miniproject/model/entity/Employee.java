package app.product.miniproject.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee implements Serializable {
    private Long id;
    private String fullName;
    private String department;
    private Double salary;


    public Employee(String fullName, String department, Double salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }
}

