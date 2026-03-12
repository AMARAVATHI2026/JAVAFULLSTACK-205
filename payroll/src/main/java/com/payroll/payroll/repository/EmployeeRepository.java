package com.payroll.payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.payroll.payroll.Entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}