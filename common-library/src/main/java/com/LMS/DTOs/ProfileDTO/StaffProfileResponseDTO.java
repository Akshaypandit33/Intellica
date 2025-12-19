package com.LMS.DTOs.ProfileDTO;

import com.LMS.Constants.AccountStatus;
import com.LMS.DTOs.RolesDTO.RoleResponseDTO;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

public record StaffProfileResponseDTO(UUID id, String firstName, String lastName, String email,
                                      String phoneNumber, AccountStatus status, ZonedDateTime createdAt, List<RoleResponseDTO> roles,
                                      ZonedDateTime updatedAt, String employeeId, String designations, String department,
                                      ZonedDateTime dateOfHire, String employmentStatus) implements Serializable {
}
