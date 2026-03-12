package com.payroll.payroll.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.payroll.payroll.Entities.Employee;
import com.payroll.payroll.Entities.Payroll;
import com.payroll.payroll.service.EmployeeService;
import com.payroll.payroll.service.PayrollService;

@Controller
@RequestMapping("/payroll")
public class PayrollController {

    @Autowired
    private PayrollService payrollService;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public String listPayroll(Model model){

        model.addAttribute("payrolls", payrollService.getAllPayrolls());
        model.addAttribute("employees", employeeService.getAllEmployees());

        return "payroll";
    }

    @PostMapping("/save")
    public String savePayroll(
            @RequestParam Long employeeId,
            @RequestParam double basicSalary,
            @RequestParam double bonus,
            @RequestParam double deduction,
            @RequestParam String payDate){

        Employee emp = employeeService.getEmployeeById(employeeId);

        Payroll payroll = new Payroll();

        payroll.setEmployee(emp);
        payroll.setBasicSalary(basicSalary);
        payroll.setBonus(bonus);
        payroll.setDeduction(deduction);
        payroll.setNetSalary(basicSalary + bonus - deduction);
        payroll.setPayDate(LocalDate.parse(payDate));

        payrollService.savePayroll(payroll);

        return "redirect:/payroll";
    }
}