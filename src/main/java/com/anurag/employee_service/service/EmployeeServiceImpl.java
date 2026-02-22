package com.anurag.employee_service.service;

import com.anurag.employee_service.entity.Employee;
import com.anurag.employee_service.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{
    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);
    private final JdbcTemplate jdbcTemplate;
    private final EmployeeRepository employeeRepository;

    @Override
    public Employee createEmployee(Employee employee){
        log.info("Creating employee: {}", employee.getName());
        Long empCode = getNextEmployeeCode();
        employee.setEmployee_code(empCode);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees(){
        log.info("Fetching all employees");
        return employeeRepository.findAll();
    }

    @Transactional
    public Long getNextEmployeeCode(){

        Long current = jdbcTemplate.queryForObject("SELECT next_val FROM employee_sequence WHERE seq_name='EMPLOYEE_CODE' FOR UPDATE", Long.class);

        jdbcTemplate.update("UPDATE employee_sequence SET next_val = next_val + 1 WHERE seq_name='EMPLOYEE_CODE'");

        return current;
    }
}
