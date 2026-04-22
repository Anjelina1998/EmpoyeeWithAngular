package com.EmployeWithAngular.EmployeeWithAngular.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    private String email;
    private String password;
    private String name;
    private Integer age;
    private String department;
    private Long salary;
}
