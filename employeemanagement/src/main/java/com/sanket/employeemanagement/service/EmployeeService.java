package com.sanket.employeemanagement.service;

import com.sanket.employeemanagement.entity.Employee;
import com.sanket.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

 private final EmployeeRepository repository;

 public EmployeeService(EmployeeRepository repository) {
  this.repository = repository;
 }

 public List<Employee> getAllEmployees() {
  return repository.findAll();
 }

 public Employee saveEmployee(Employee employee) {
  return repository.save(employee);
 }

}