package com.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long>{

}
