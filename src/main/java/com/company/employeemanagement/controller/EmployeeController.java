package com.company.employeemanagement.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;

import com.company.employeemanagement.entity.Employee;
import com.company.employeemanagement.service.EmployeeService;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerEmployee(@ModelAttribute Employee employee) {

        employee.setCreatedDate(LocalDate.now());

        employeeService.registerEmployee(employee);

        return "redirect:/login";
    }

}