package com.LMS.DTOs.ProfileDTO;

import com.LMS.Constants.AccountStatus;
import com.LMS.Constants.DefaultRoles;
import com.LMS.DTOs.RolesDTO.RoleResponseDTO;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

public record StaffProfileRequestDto(String firstName, String lastName, String email, String password,
                              String phoneNumber, AccountStatus status,
                              DefaultRoles role,
                              String employeeId, String designations, String department,
                              ZonedDateTime dateOfHire, String employmentStatus) implements Serializable {
}