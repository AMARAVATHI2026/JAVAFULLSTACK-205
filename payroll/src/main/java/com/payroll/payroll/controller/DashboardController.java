package com.payroll.payroll.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.payroll.payroll.service.EmployeeService;
import com.payroll.payroll.service.DepartmentService;
import com.payroll.payroll.service.AttendanceService;
import com.payroll.payroll.service.PayrollService;

@Controller
public class DashboardController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private PayrollService payrollService;

    @GetMapping("/")
    public String dashboard(Model model){

        model.addAttribute("employeesCount", employeeService.getAllEmployees().size());
        model.addAttribute("departmentsCount", departmentService.getAllDepartments().size());
        model.addAttribute("attendanceCount", attendanceService.getAllAttendance().size());
        model.addAttribute("payrollCount", payrollService.getAllPayrolls().size());

        return "index";
    }
}