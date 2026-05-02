package com.example.demo.repository;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Requirement: Custom query with an Inner Join
    // This fetches Employees AND their associated Department details at once
    @Query("SELECT e FROM Employee e INNER JOIN FETCH e.department")
    List<Employee> findAllEmployeesWithDept();
}