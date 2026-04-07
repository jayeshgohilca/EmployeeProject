package com.employeeDemo.employeeProject.service;

import com.employeeDemo.employeeProject.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee getEmployeeById(Long employeeId);
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees() throws Exception;
    List<Employee> saveEmployees(List<Employee> empList);
}
