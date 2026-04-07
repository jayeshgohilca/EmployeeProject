package com.employeeDemo.employeeProject.controller;

import com.employeeDemo.employeeProject.entity.Employee;
import com.employeeDemo.employeeProject.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Initialize SLF4J logger
    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @PostMapping("/employee")
    public Employee writeEmployee(@RequestBody Employee employee){
        return employeeService.saveEmployee(employee);
    }

    @PostMapping("/employees")
    public List<Employee> writeEmployees(@RequestBody List<Employee> employees){
        return employeeService.saveEmployees(employees);
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable("id") Long employeeId){
        return employeeService.getEmployeeById(employeeId);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        List<Employee> resultEmployees = null;

        // Log before calling service
        logger.info("Calling EmployeeService.getAllEmployees()");

        try {
            resultEmployees = employeeService.getAllEmployees();

            // Log after successful service call
            logger.info("EmployeeService.getAllEmployees() returned {} employees",
                    resultEmployees != null ? resultEmployees.size() : 0);

        } catch (Exception e) {
            // Log exception
            logger.error("Exception occurred while fetching all employees", e);
        }

        return resultEmployees;
    }
}