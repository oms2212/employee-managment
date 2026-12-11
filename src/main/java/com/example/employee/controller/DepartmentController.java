package com.example.employee.controller;
import com.example.employee.service.DepartmentService;
import com.example.employee.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.employee.entity.Department;
import com.example.employee.entity.Employee;
@RestController
@RequestMapping("/departments")
public class DepartmentController {
 private final DepartmentService departmentService ;
  public DepartmentController(DepartmentService departmentService){
     this.departmentService=departmentService;
  }
  @PostMapping
  public Department Createdepartment(@Valid @RequestBody Department department) {
        return departmentService.createDepartment(department);
}
 @GetMapping
 public List<Department>getAllDepartments(){
    return  departmentService.getAllDepartments();

 }
}