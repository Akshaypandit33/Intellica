package com.lms.identityservice.Repository.Tenant;

import com.LMS.DTOs.ProfileDTO.StaffProfileResponseDTO;
import com.lms.identityservice.Model.Tenant.StaffProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StaffProfileRepository extends JpaRepository<StaffProfile, UUID> {
    StaffProfileResponseDTO findByEmployeeId(String employeeId);

    Boolean existsByEmailIgnoreCase(String email);
}
