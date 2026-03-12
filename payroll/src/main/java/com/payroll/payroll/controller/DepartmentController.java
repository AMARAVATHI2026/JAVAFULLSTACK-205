package com.payroll.payroll.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.payroll.payroll.Entities.Department;
import com.payroll.payroll.service.DepartmentService;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public String listDepartments(Model model){
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "departments";
    }

    @PostMapping("/save")
    public String saveDepartment(@ModelAttribute Department department){
        departmentService.saveDepartment(department);
        return "redirect:/departments";
    }

    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id){
        departmentService.deleteDepartment(id);
        return "redirect:/departments";
    }
}