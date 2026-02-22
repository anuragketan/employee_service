package com.anurag.employee_service.controller;

import com.anurag.employee_service.entity.Employee;
import com.anurag.employee_service.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

//logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Slf4j
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController{
    //private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);
    // Since @Slf4j annotation given so no need to write this line
    private final EmployeeService employeeService;

    @PostMapping("/create")
    public Employee createEmployee(@RequestBody Employee employee){
        log.info("POST Request received to create employee");
        return employeeService.createEmployee(employee);
    }

    @GetMapping
    public Object getAllEmployees() { //List<Employee>
        log.info("GET Request received to get all employees");
        return employeeService.getAllEmployees();
    }
}
