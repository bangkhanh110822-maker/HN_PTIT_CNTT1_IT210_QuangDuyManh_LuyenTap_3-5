package com.example.luyentap_35.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long id;
    private String name;
    private Integer age;
    private String avatar;
    private String status;
    private Long departmentId;
    private String departmentName;
}

