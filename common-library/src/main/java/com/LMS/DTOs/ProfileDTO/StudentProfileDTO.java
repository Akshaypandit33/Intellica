package com.LMS.DTOs.ProfileDTO;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

public record StudentProfileDTO(
        // --- Inherited User Fields ---
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        // Assuming AccountStatus is an Enum, using String for transport
        String status,

        // --- Student-Specific Fields ---
        String studentId,
        String enrollmentNumber,
        String departmentName,
        String branchName,
        ZonedDateTime enrollmentDate,
        int currentSemester

) {
}
