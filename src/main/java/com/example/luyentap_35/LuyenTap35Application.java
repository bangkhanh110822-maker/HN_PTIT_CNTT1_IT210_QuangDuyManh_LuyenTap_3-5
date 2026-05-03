package com.example.luyentap_35;

import com.example.luyentap_35.model.Department;
import com.example.luyentap_35.model.Employee;
import com.example.luyentap_35.repository.DepartmentRepository;
import com.example.luyentap_35.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class LuyenTap35Application {

    public static void main(String[] args) {
        SpringApplication.run(LuyenTap35Application.class, args);
    }

    @Bean
    public CommandLineRunner init(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        return args -> {
            // Xóa dữ liệu cũ
            employeeRepository.deleteAll();
            departmentRepository.deleteAll();

            // Tạo các phòng ban
            Department dept1 = new Department();
            dept1.setName("IT");
            dept1.setLocation("Hà Nội");
            departmentRepository.save(dept1);

            Department dept2 = new Department();
            dept2.setName("HR");
            dept2.setLocation("Hồ Chí Minh");
            departmentRepository.save(dept2);

            Department dept3 = new Department();
            dept3.setName("Finance");
            dept3.setLocation("Đà Nẵng");
            departmentRepository.save(dept3);

            // Tạo các nhân viên cho IT
            Employee emp1 = new Employee();
            emp1.setName("Nguyễn Văn A");
            emp1.setAge(25);
            emp1.setStatus("Active");
            emp1.setDepartment(dept1);
            emp1.setCreatedAt(LocalDateTime.now());
            emp1.setUpdatedAt(LocalDateTime.now());
            employeeRepository.save(emp1);

            Employee emp2 = new Employee();
            emp2.setName("Trần Thị B");
            emp2.setAge(28);
            emp2.setStatus("Active");
            emp2.setDepartment(dept1);
            emp2.setCreatedAt(LocalDateTime.now());
            emp2.setUpdatedAt(LocalDateTime.now());
            employeeRepository.save(emp2);

            // Tạo các nhân viên cho HR
            Employee emp3 = new Employee();
            emp3.setName("Phạm Văn C");
            emp3.setAge(30);
            emp3.setStatus("Active");
            emp3.setDepartment(dept2);
            emp3.setCreatedAt(LocalDateTime.now());
            emp3.setUpdatedAt(LocalDateTime.now());
            employeeRepository.save(emp3);

            // Tạo các nhân viên cho Finance
            Employee emp4 = new Employee();
            emp4.setName("Lê Thị D");
            emp4.setAge(26);
            emp4.setStatus("Active");
            emp4.setDepartment(dept3);
            emp4.setCreatedAt(LocalDateTime.now());
            emp4.setUpdatedAt(LocalDateTime.now());
            employeeRepository.save(emp4);

            System.out.println("Data initialized successfully!");
        };
    }
}
