package com.ms.employee_app.controller;

import com.ms.employee_app.entity.Employee;
import com.ms.employee_app.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

@RestController
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee>  getAllEmployees() {
        List<Employee> employeeList = Arrays.asList(
                new Employee("Mayur"),
                new Employee("Nisha"),
                new Employee("Rihan")
        );
        employeeService.saveAllEmployees(employeeList);
        return employeeService.getAllEmployees();
    }
}
