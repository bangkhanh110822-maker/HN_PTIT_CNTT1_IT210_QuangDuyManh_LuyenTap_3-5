package com.example.luyentap_35.service;

import com.example.luyentap_35.model.Employee;
import com.example.luyentap_35.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Value("${upload.dir}")
    private String uploadDir;

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public Page<Employee> getEmployeesByPage(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }

    public Page<Employee> searchEmployeesByName(String name, Pageable pageable) {
        return employeeRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    public Page<Employee> searchByDepartment(Long departmentId, Pageable pageable) {
        return employeeRepository.findByDepartmentId(departmentId, pageable);
    }

    public Page<Employee> searchByAgeBetween(Integer minAge, Integer maxAge, Pageable pageable) {
        return employeeRepository.findByAgeBetween(minAge, maxAge, pageable);
    }

    public Page<Employee> dynamicSearch(String name, Long departmentId, Integer minAge, Integer maxAge, Pageable pageable) {
        return employeeRepository.findByDynamicQuery(name, departmentId, minAge, maxAge, pageable);
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    public String uploadAvatar(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return null;
        }

        byte[] fileBytes = file.getBytes();
        String base64Avatar = Base64.getEncoder().encodeToString(fileBytes);
        return "data:image/png;base64," + base64Avatar;
    }
}

