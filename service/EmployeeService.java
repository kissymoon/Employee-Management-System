package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    
    List<Employee> getAllEmployees();
    
    Optional<Employee> getEmployeeById(Long id);
    
    Employee createEmployee(Employee employee);
    
    Employee updateEmployee(Long id, Employee employeeDetails);
    
    void deleteEmployee(Long id);
    
    List<Employee> getEmployeesByDepartment(Long departmentId);
    
    List<Employee> getEmployeesByJobTitle(String jobTitle);
    
    List<Employee> getEmployeesWithSalaryGreaterThan(Double salary);
}
    