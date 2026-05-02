package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import com.example.demo.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentRepository departmentRepo;

    // READ operation
    @GetMapping("/list")
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAll());
        return "employee-list"; // This MUST match the name of employee-list.jsp exactly
    }

    // CREATE operation (Show Form)
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("allDepts", departmentRepo.findAll());
        return "employee-form"; // matches employee-form.jsp
    }

    // UPDATE operation (Show Form with existing data)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("employee", employeeService.getEmployeeById(id));
        model.addAttribute("allDepts", departmentRepo.findAll());
        return "employee-form";
    }

    // POST handling for Create/Update
    @PostMapping("/save")
    public String save(@ModelAttribute("employee") Employee emp) {
        employeeService.saveEmployee(emp);
        return "redirect:/employees/list";
    }
}