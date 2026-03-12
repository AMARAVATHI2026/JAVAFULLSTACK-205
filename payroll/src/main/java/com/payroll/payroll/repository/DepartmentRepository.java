package com.payroll.payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.payroll.payroll.Entities.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}