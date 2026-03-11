package com.sanket.employeemanagement.controller;

import com.sanket.employeemanagement.entity.Employee;
import com.sanket.employeemanagement.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

 private final EmployeeService service;

 public EmployeeController(EmployeeService service) {
  this.service = service;
 }

 @GetMapping
 public List<Employee> getEmployees() {
  return service.getAllEmployees();
 }

 @PostMapping
 public Employee createEmployee(@RequestBody Employee employee) {
  return service.saveEmployee(employee);
 }

}
