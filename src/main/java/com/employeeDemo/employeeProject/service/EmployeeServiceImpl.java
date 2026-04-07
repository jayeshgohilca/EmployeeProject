package com.employeeDemo.employeeProject.service;

import com.employeeDemo.employeeProject.entity.Employee;
import com.employeeDemo.employeeProject.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public Employee getEmployeeById(Long employeeId) {
        Optional<Employee> emp=employeeRepository.findById(employeeId);
        Employee mockEmployee = new Employee();
        mockEmployee.setEmployeeId(0L);
        mockEmployee.setFirstName("Not Found");
        mockEmployee.setLastName("Not Found");
        mockEmployee.setDepartmentName("Not Found");
        return emp.orElse(mockEmployee);
    }
//Save Employee
    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() throws Exception{
        return (List<Employee>) employeeRepository.findAll();
    }

    @Override
    public List<Employee> saveEmployees(List<Employee> empList) {
        return (List<Employee>) employeeRepository.saveAll(empList);
    }


}
