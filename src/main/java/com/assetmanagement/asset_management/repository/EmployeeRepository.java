package com.assetmanagement.asset_management.repository;
import com.assetmanagement.asset_management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
