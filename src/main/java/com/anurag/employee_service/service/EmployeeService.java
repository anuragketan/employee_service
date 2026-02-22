package com.anurag.employee_service.service;

import com.anurag.employee_service.entity.Employee;

import java.util.List;

public interface EmployeeService{
    Employee createEmployee(Employee employee);
    List<Employee> getAllEmployees();
}
