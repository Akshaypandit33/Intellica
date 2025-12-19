package com.lms.identityservice.Mapper;

import com.LMS.DTOs.ProfileDTO.StaffProfileRequestDto;
import com.LMS.DTOs.ProfileDTO.StaffProfileResponseDTO;
import com.LMS.DTOs.RolesDTO.RoleResponseDTO;
import com.lms.identityservice.Model.Tenant.Roles;
import com.lms.identityservice.Model.Tenant.StaffProfile;

import java.util.ArrayList;
import java.util.List;

public class StaffMapper {

    public static StaffProfile toStaffProfile(StaffProfileRequestDto staffProfileRequestDto) {
        StaffProfile profile = new StaffProfile();
        profile.setFirstName(staffProfileRequestDto.firstName());
        profile.setLastName(staffProfileRequestDto.lastName());
        profile.setEmail(staffProfileRequestDto.email());
        profile.setStatus(staffProfileRequestDto.status());
        profile.setPassword(staffProfileRequestDto.password());
        profile.setPhoneNumber(staffProfileRequestDto.phoneNumber());
        profile.setEmployeeId(staffProfileRequestDto.employeeId());
        profile.setDateOfHire(staffProfileRequestDto.dateOfHire());
        profile.setDepartment(staffProfileRequestDto.department());
        profile.setDesignations(staffProfileRequestDto.designations());
        profile.setEmploymentStatus(staffProfileRequestDto.employmentStatus());
        return profile;
    }

    public static StaffProfileResponseDTO toStaffProfileResponseDTO(StaffProfile staffProfile) {
        List<RoleResponseDTO> roles = new ArrayList<>();
        for(Roles role : staffProfile.getRoles()) {
            RoleResponseDTO roleResponseDTO = RoleMapper.toRoleResponseDTO(role);
        }
        return new StaffProfileResponseDTO(
                staffProfile.getId(),
                staffProfile.getFirstName(),
                staffProfile.getLastName(),
                staffProfile.getEmail(),
                staffProfile.getPhoneNumber(),
                staffProfile.getStatus(),
                staffProfile.getCreatedAt(),
                roles,
                staffProfile.getUpdatedAt(),
                staffProfile.getEmployeeId(),
                staffProfile.getDesignations(),
                staffProfile.getDepartment(),
                staffProfile.getDateOfHire(),
                staffProfile.getEmploymentStatus()
                );
    }
}
