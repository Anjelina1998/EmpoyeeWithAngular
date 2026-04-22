package com.EmployeWithAngular.EmployeeWithAngular.Repository;

import com.EmployeWithAngular.EmployeeWithAngular.Entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee, Long> {
    Page<Employee> findByNameContainingIgnoreCase(Pageable pageable, String key);
}
