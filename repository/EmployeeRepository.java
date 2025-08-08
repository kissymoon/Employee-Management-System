package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    // 根据邮箱查询员工
    Optional<Employee> findByEmail(String email);
    
    // 根据部门ID查询员工
    List<Employee> findByDepartmentId(Long departmentId);
    
    // 根据职位查询员工
    List<Employee> findByJobTitle(String jobTitle);
    
    // 自定义查询：查询薪资大于指定值的员工
    @Query("SELECT e FROM Employee e WHERE e.salary > :salary")
    List<Employee> findEmployeesWithSalaryGreaterThan(@Param("salary") Double salary);
}
    