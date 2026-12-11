package com.example.employee.entity;
import jakarta.persistence.*;
import jakarta.validation.*;
import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
@Entity
public class Employee {
@ManyToOne
@JoinColumn(name = "department_id")
private Department department;
    public Department getDepartment() {
    return department;
}

public void setDepartment(Department department) {
    this.department = department;
}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is mandatory")
    private String name;

@NotBlank(message = "Email is mandatory")
    private String email;
    @PositiveOrZero(message = "Salary must be a non-negative value")
    private double salary;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
