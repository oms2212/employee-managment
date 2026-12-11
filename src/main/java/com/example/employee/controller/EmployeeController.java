package com.example.employee.controller;
import com.example.employee.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.employee.entity.Employee;
@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService ;
     public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
     }
     @PostMapping
    public Employee addEmployee(@Valid @RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    // Get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee updatedEmployee) {
        return employeeService.updateEmployee(id, updatedEmployee);
    }  
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable("id") long id ){
        employeeService.deleteEmployee(id);
        return "employee deleted successfully";
    }
    @GetMapping("/email/{email}")
    public Employee getEmployeeByEmail(@PathVariable("email") String email) {
        return employeeService.getEmployeeByEmail(email);
    }
    
    @GetMapping("/page")
public Page<Employee> getEmployeesPage(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    Pageable pageable = PageRequest.of(page, size);

    return employeeService.getEmployeesPage(pageable);
}
    @GetMapping("/sort")
    public List<Employee> getAllEmployeesSorted(@RequestParam(defaultValue = "name")  String field ) {
        return employeeService.getAllEmployeesSorted(field);
    }
}
