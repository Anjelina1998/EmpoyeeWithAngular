package com.EmployeWithAngular.EmployeeWithAngular.Controller;

import com.EmployeWithAngular.EmployeeWithAngular.Dto.EmployeeDto;
import com.EmployeWithAngular.EmployeeWithAngular.Dto.EmployeeViewAllDto;
import com.EmployeWithAngular.EmployeeWithAngular.Entity.Employee;
import com.EmployeWithAngular.EmployeeWithAngular.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;
    @PostMapping("/registerEmployee")
    public EmployeeDto register(@RequestBody  EmployeeDto employeeDto){
        return employeeService.saveEmployee(employeeDto);
    }
    @GetMapping("/getEmployeeByID")
    public EmployeeDto getEmployeeById(@RequestParam Long id){
        return employeeService.getEmployeeById(id);
    }
    @GetMapping("/getAllEmployee")
    public List<EmployeeViewAllDto> getAllEmployee(){
        return  employeeService.getAllEmployee();
    }
    @PatchMapping("/update/{id}")
    public EmployeeDto updateEmployee(@PathVariable Long id, @RequestBody EmployeeDto employeeDto ){
        return employeeService.updateEmployee(id,employeeDto);
    }
    @DeleteMapping("/delete")
    public String deleteEmployee(@RequestParam Long id){
        return employeeService.deleteEmployee(id);
    }

    @GetMapping("/getAllPaginatedEmployee")
    public List<EmployeeDto> getAllPaginatedEmployee(@RequestParam(value="pageNo",defaultValue="0",required = false) Integer pageNo,
                                                     @RequestParam (value="size",defaultValue = "2",required = false)Integer size,
                                                     @RequestParam(value="sortBy",defaultValue = "id",required = false)String sortBy,
                                                     @RequestParam(value="direction",defaultValue = "asc",required = false) String direction ,
    @RequestParam(value="key") String key){
        return  employeeService.getAllPaginatedEmployee(pageNo,size,sortBy,direction,key);
    }

}
