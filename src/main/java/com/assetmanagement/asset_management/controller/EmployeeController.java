package com.assetmanagement.asset_management.controller;

import com.assetmanagement.asset_management.dto.EmployeeResponseDTO;
import com.assetmanagement.asset_management.service.EmployeeService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;
import java.util.List;




@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    @GetMapping("/{id}")
public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
        @PathVariable Long id) {

    Optional<EmployeeResponseDTO> employee =
            employeeService.getEmployeeById(id);

    if (employee.isPresent()) {
        return ResponseEntity.ok(employee.get());
    }

    return ResponseEntity.notFound().build();
}
}