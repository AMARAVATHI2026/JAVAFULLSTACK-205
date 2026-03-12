package com.payroll.payroll.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payroll.payroll.Entities.Employee;
import com.payroll.payroll.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Get all employees
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    // Save employee
    public void saveEmployee(Employee employee){
        employeeRepository.save(employee);
    }

    // Delete employee
    public void deleteEmployee(Long id){
        employeeRepository.deleteById(id);
    }

    // Get employee by ID (Used in Payroll & Attendance)
    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElse(null);
    }

}