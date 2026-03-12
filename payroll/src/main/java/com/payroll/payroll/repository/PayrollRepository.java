package com.payroll.payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.payroll.payroll.Entities.Payroll;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

}