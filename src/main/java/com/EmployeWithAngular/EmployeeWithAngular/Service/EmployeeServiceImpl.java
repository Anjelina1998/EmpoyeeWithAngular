package com.EmployeWithAngular.EmployeeWithAngular.Service;

import com.EmployeWithAngular.EmployeeWithAngular.Dto.EmployeeDto;
import com.EmployeWithAngular.EmployeeWithAngular.Dto.EmployeeViewAllDto;
import com.EmployeWithAngular.EmployeeWithAngular.Entity.Employee;
import com.EmployeWithAngular.EmployeeWithAngular.Repository.EmployeeRepository;
import org.hibernate.annotations.SQLDeleteAll;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service

public class EmployeeServiceImpl implements EmployeeService{
    @Autowired
    EmployeeRepository employeeRepository;


    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        Employee e=new Employee();
        BeanUtils.copyProperties(employeeDto,e);
        Employee edb= employeeRepository.save(e);
        EmployeeDto edto =new EmployeeDto();
        BeanUtils.copyProperties(edb,edto);
        return edto;
    }


    @Transactional
    @Override
    public List<EmployeeViewAllDto> getAllEmployee() {
        List<Employee> e=employeeRepository.findAll();
        List<EmployeeViewAllDto> list=new ArrayList<>();
        for(Employee i:e){
            EmployeeViewAllDto ed=new EmployeeViewAllDto();
            BeanUtils.copyProperties(i,ed);
            list.add(ed);
        }
        return list;
    }

    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        if (employeeDto.getEmail() != null) {
            employee.setEmail(employeeDto.getEmail());
        }

        if (employeeDto.getPassword() != null) {
            employee.setPassword(employeeDto.getPassword());
        }

        if (employeeDto.getName() != null) {
            employee.setName(employeeDto.getName());
        }

        if (employeeDto.getAge() != null) {
            employee.setAge(employeeDto.getAge());
        }

        if (employeeDto.getDepartment() != null) {
            employee.setDepartment(employeeDto.getDepartment());
        }

        if (employeeDto.getSalary() != null) {
            employee.setSalary(employeeDto.getSalary());
        }


        Employee updatedemp=employeeRepository.save(employee);
        EmployeeDto edto=new EmployeeDto();
        BeanUtils.copyProperties(updatedemp,edto);
        return edto;
    }

    @Override
    public String deleteEmployee(Long id) {
        Employee emp=employeeRepository.findById(id).orElseThrow(()->new RuntimeException("employee not found"));
        employeeRepository.delete(emp);
        return "deleted successfully";
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        EmployeeDto edto=new EmployeeDto();
        Employee e=employeeRepository.findById(id).orElseThrow(()->new RuntimeException("employee not found"));
        BeanUtils.copyProperties(e,edto);
        return edto;
    }

    @Override
    public List<EmployeeDto> getAllPaginatedEmployee( Integer pageNo, Integer size,String sortBy,String direction,String key) {
        Sort sort=null;
        if(direction.equalsIgnoreCase("asc")){
            sort=Sort.by(sortBy).ascending();
        }else {
            sort=Sort.by(sortBy).descending();
        }
        Page<Employee> page=null;
      Pageable pageable=  PageRequest.of(pageNo,size, sort);
        if(key==null){
         page=employeeRepository.findAll(pageable) ;
        }else{
         page   =employeeRepository.findByNameContainingIgnoreCase(pageable,key);
        }


      List<Employee> emp=page.getContent();
      List<EmployeeDto> ldto=new ArrayList<>();
      for(Employee e:emp){
          EmployeeDto ed=new EmployeeDto();
          BeanUtils.copyProperties(e,ed);
          ldto.add(ed);
      }
      return ldto;
    }


}
