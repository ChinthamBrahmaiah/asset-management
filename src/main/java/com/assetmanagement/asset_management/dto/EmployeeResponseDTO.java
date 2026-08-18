package com.assetmanagement.asset_management.dto;

import java.time.LocalDate;

public record EmployeeResponseDTO(
        Long id,
        String employeeId,
        String firstName,
        String lastName,
        String email,
        String phone,
        String department,
        String designation,
        LocalDate joiningDate,
        String status
) {
}