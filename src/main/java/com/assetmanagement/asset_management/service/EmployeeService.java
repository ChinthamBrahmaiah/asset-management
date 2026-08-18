package com.assetmanagement.asset_management.service;

import com.assetmanagement.asset_management.dto.EmployeeResponseDTO;
import com.assetmanagement.asset_management.entity.Employee;
import com.assetmanagement.asset_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeResponseDTO> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        return employees.stream()
                .map(employee -> new EmployeeResponseDTO(
                        employee.getId(),
                        employee.getEmployeeId(),
                        employee.getFirstName(),
                        employee.getLastName(),
                        employee.getEmail(),
                        employee.getPhone(),
                        employee.getDepartment(),
                        employee.getDesignation(),
                        employee.getJoiningDate(),
                        employee.getStatus()
                ))
                .toList();
    }
    public Optional<EmployeeResponseDTO> getEmployeeById(Long id) {

    return employeeRepository.findById(id)
            .map(employee -> new EmployeeResponseDTO(
                    employee.getId(),
                    employee.getEmployeeId(),
                    employee.getFirstName(),
                    employee.getLastName(),
                    employee.getEmail(),
                    employee.getPhone(),
                    employee.getDepartment(),
                    employee.getDesignation(),
                    employee.getJoiningDate(),
                    employee.getStatus()
            ));
}
}