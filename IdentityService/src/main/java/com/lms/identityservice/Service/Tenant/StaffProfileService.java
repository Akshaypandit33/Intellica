package com.lms.identityservice.Service.Tenant;

import com.LMS.DTOs.ProfileDTO.StaffProfileRequestDto;
import com.LMS.DTOs.ProfileDTO.StaffProfileResponseDTO;

import java.util.UUID;

public interface StaffProfileService {
    StaffProfileResponseDTO findByEmployeeId(String employeeId);
    StaffProfileResponseDTO addStaff(StaffProfileRequestDto staffProfileRequestDto);
}
