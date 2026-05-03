package com.example.luyentap_35.controller;

import com.example.luyentap_35.model.Department;
import com.example.luyentap_35.model.Employee;
import com.example.luyentap_35.service.DepartmentService;
import com.example.luyentap_35.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    private static final int PAGE_SIZE = 5;

    @GetMapping
    public String listEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction,
            Model model) {

        Sort.Direction sortDirection = Sort.Direction.fromString(direction.toUpperCase());
        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.by(sortDirection, sort));
        Page<Employee> employees = employeeService.getEmployeesByPage(pageable);

        model.addAttribute("employees", employees);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", employees.getTotalPages());
        model.addAttribute("sort", sort);
        model.addAttribute("direction", direction);

        return "employee/list";
    }

    @GetMapping("/search")
    public String searchEmployees(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id") String sort,
            Model model) {

        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.by(sort));
        Page<Employee> employees;

        // Dynamic Query tìm kiếm kết hợp
        employees = employeeService.dynamicSearch(name, departmentId, minAge, maxAge, pageable);

        List<Department> departments = departmentService.getAllDepartments();

        model.addAttribute("employees", employees);
        model.addAttribute("departments", departments);
        model.addAttribute("name", name);
        model.addAttribute("departmentId", departmentId);
        model.addAttribute("minAge", minAge);
        model.addAttribute("maxAge", maxAge);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", employees.getTotalPages());

        return "employee/search";
    }

    @GetMapping("/add")
    public String addEmployeeForm(Model model) {
        List<Department> departments = departmentService.getAllDepartments();
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departments);
        return "employee/form";
    }

    @PostMapping("/save")
    public String saveEmployee(
            @ModelAttribute Employee employee,
            @RequestParam("avatarFile") MultipartFile avatarFile) throws IOException {

        if (!avatarFile.isEmpty()) {
            String base64Avatar = employeeService.uploadAvatar(avatarFile);
            employee.setAvatar(base64Avatar);
        }

        employeeService.saveEmployee(employee);
        return "redirect:/employee";
    }

    @GetMapping("/edit/{id}")
    public String editEmployeeForm(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            List<Department> departments = departmentService.getAllDepartments();
            model.addAttribute("employee", employee.get());
            model.addAttribute("departments", departments);
            return "employee/form";
        }
        return "redirect:/employee";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employee";
    }

    @GetMapping("/{id}")
    public String viewEmployee(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            return "employee/view";
        }
        return "redirect:/employee";
    }
}

