package com.payroll.payroll.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.payroll.payroll.Entities.Attendance;
import com.payroll.payroll.Entities.Employee;
import com.payroll.payroll.service.AttendanceService;
import com.payroll.payroll.service.EmployeeService;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public String listAttendance(Model model){

        model.addAttribute("attendances", attendanceService.getAllAttendance());
        model.addAttribute("employees", employeeService.getAllEmployees());

        return "attendance";
    }

    @PostMapping("/save")
    public String saveAttendance(
            @RequestParam Long employeeId,
            @RequestParam String date,
            @RequestParam String status){

        Employee emp = employeeService.getEmployeeById(employeeId);

        Attendance attendance = new Attendance();

        attendance.setEmployee(emp);
        attendance.setDate(LocalDate.parse(date));
        attendance.setStatus(status);

        attendanceService.saveAttendance(attendance);

        return "redirect:/attendance";
    }
}