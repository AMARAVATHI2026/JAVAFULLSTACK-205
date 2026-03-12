package com.payroll.payroll.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payroll.payroll.Entities.Payroll;
import com.payroll.payroll.repository.PayrollRepository;

@Service
public class PayrollService {

    @Autowired
    private PayrollRepository payrollRepository;

    public List<Payroll> getAllPayrolls(){
        return payrollRepository.findAll();
    }

    public void savePayroll(Payroll payroll){
        payrollRepository.save(payroll);
    }
}