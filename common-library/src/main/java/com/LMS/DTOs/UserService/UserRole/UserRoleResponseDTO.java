package com.LMS.DTOs.UserService.UserRole;

import com.LMS.Constants.AccountStatus;
import com.LMS.Constants.Status;

import java.time.ZonedDateTime;
import java.util.UUID;

public record UserRoleResponseDTO(
        UUID userRoleId,
        UUID userId,
        String fullName,
        UUID roleId,
        String roleName,
        Status status,
        String assignedBy,
        ZonedDateTime assignedAt
) {
}
