package com.example.employee.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
public class EmployeeRequest {
 @NotBlank(message = "enter a name ")
 private String name;
public String getName() {
    return name;
}
 public void setName(String name) {
    this.name = name;
 }
@NotBlank(message = "not nyll")
@Email(message = "enter a email")
 private String email;
public String getEmail() {
    return email;
}
public void setEmail(String email) {
    this.email = email;
}
@PositiveOrZero(message = "sal must positive")
 private double salary;
public double getSalary() {
    return salary;
}
public void setSalary(double salary) {
    this.salary = salary;
}

}
