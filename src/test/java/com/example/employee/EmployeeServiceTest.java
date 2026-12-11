package com.example.employee;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.repository.DepartmentRepository;
import com.example.employee.service.EmployeeService;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Test
    void shouldCreateEmployee() {

        // Create fake repositories
        EmployeeRepository employeeRepository = mock(EmployeeRepository.class);
        DepartmentRepository departmentRepository = mock(DepartmentRepository.class);

        // Create the service
        EmployeeService employeeService =
                new EmployeeService(employeeRepository, departmentRepository);

        // Create an employee
        Employee employee = new Employee();
        employee.setName("Rahul");
        employee.setEmail("rahul@example.com");
        employee.setSalary(35000);

        // Tell Mockito what to return
        when(employeeRepository.save(employee)).thenReturn(employee);

        // Call the method being tested
        Employee result = employeeService.createEmployee(employee);

        // Check the result
        assertEquals("Rahul", result.getName());
        assertEquals("rahul@example.com", result.getEmail());
        assertEquals(35000, result.getSalary());

        // Verify that the repository was called
        verify(employeeRepository).save(employee);
    }
}