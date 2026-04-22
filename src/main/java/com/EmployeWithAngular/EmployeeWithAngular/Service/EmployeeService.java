package com.EmployeWithAngular.EmployeeWithAngular.Service;

import com.EmployeWithAngular.EmployeeWithAngular.Dto.EmployeeDto;
import com.EmployeWithAngular.EmployeeWithAngular.Dto.EmployeeViewAllDto;
import com.EmployeWithAngular.EmployeeWithAngular.Entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {
     EmployeeDto saveEmployee(EmployeeDto employeeDto);

     List<EmployeeViewAllDto> getAllEmployee();

     

     EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

     String deleteEmployee(Long id);

     EmployeeDto getEmployeeById(Long id);

     List<EmployeeDto> getAllPaginatedEmployee(Integer pageNo,Integer size,String sortyBy,String direction,String key);
}
