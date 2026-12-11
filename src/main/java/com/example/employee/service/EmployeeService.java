package com.example.employee.service;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.data.domain.Sort;

import com.example.employee.entity.Department;
import com.example.employee.entity.Employee;
import com.example.employee.repository.DepartmentRepository;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.dto.EmployeeRequest;
import com.example.employee.dto.EmployeeResponse;
import com.example.employee.service.DepartmentService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository=departmentRepository;
    }
    private static final Logger log =
        LoggerFactory.getLogger(EmployeeService.class);

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
      public List<Employee> getAllEmployeesSorted(String field) {
        Sort sort = Sort.by(field).ascending();
        return employeeRepository.findAll(sort);
       
      }
    public Employee createEmployee(Employee employee) {
        if(employee.getDepartment()!=null){
            long departmentId=employee.getDepartment().getId();
            Department department=departmentRepository.findById(departmentId)
                    .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Department not found with id: "+departmentId));
                    employee.setDepartment(department);
        }
        log.info("Creating employee: {}", employee);
        return employeeRepository.save(employee);
    }
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setName(updatedEmployee.getName());
                    employee.setEmail(updatedEmployee.getEmail());
                    employee.setSalary(updatedEmployee.getSalary());
                    return employeeRepository.save(employee);
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found with id: " + id));
    }
    // public void deleteEmployee(Long id) {
    //     if (!employeeRepository.existsById(id)) {
    //         throw new ResponseStatusException(
    //                 HttpStatus.NOT_FOUND, "Employee not found with id: " + id);
    //     }
    //     employeeRepository.deleteById(id);
    // }
    public void deleteEmployee(Long id) {
    employeeRepository.deleteById(id);
}
public EmployeeResponse createEmployeefromRequest(EmployeeRequest request){
    Employee employee=new Employee();
    employee.setName(request.getName());
    employee.setEmail(request.getEmail());
    employee.setSalary(request.getSalary());

    Employee savedEmployee = employeeRepository.save(employee);

    return new EmployeeResponse(
            savedEmployee.getId(),
            savedEmployee.getName(),
            savedEmployee.getEmail(),
            savedEmployee.getSalary()
    );
}
public Employee getEmployeeByEmail(String email){
    Employee employee=employeeRepository.findByEmail(email);
    if (employee == null) {
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Employee not found with email: " + email);
    }
    return employee;
}
public Page<Employee> getEmployeesPage(Pageable pageable) {
    return employeeRepository.findAll(pageable);
}

}
