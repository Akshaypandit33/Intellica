package com.lms.identityservice.Service.Tenant.ServiceImpl;

import com.LMS.DTOs.ProfileDTO.StaffProfileRequestDto;
import com.LMS.DTOs.ProfileDTO.StaffProfileResponseDTO;
import com.LMS.Exceptions.StaffService.StaffAlreadyExistsExceptions;
import com.LMS.Exceptions.StaffService.StaffProfileNotFoundExceptions;
import com.lms.identityservice.Mapper.StaffMapper;
import com.lms.identityservice.Model.Tenant.Roles;
import com.lms.identityservice.Model.Tenant.StaffProfile;
import com.lms.identityservice.Model.Tenant.UserRoles;
import com.lms.identityservice.Repository.Tenant.StaffProfileRepository;
import com.lms.identityservice.Repository.Tenant.UserRolesRepository;
import com.lms.identityservice.Service.Tenant.RoleService;
import com.lms.identityservice.Service.Tenant.StaffProfileService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;

@RequiredArgsConstructor
@Service
@Transactional
public class StaffProfileServiceImpl implements StaffProfileService {

    private final StaffProfileRepository staffProfileRepository;
    private final UserRolesRepository userRolesRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final String StaffDefaultPassword = "Staff@123";
    @Override
    public StaffProfileResponseDTO findByEmployeeId(String employeeId) {
        return staffProfileRepository.findByEmployeeId(employeeId);
    }

    @Override
    public StaffProfileResponseDTO addStaff(StaffProfileRequestDto staffProfileRequestDto) {
        if(!staffProfileRequestDto.email().isEmpty() && existsByEmail(staffProfileRequestDto.email()))
        {
            throw new StaffAlreadyExistsExceptions("Email already registered");
        }
        try {
            StaffProfile staffProfile = StaffMapper.toStaffProfile(staffProfileRequestDto);
            staffProfile.setPassword(passwordEncoder.encode(StaffDefaultPassword));
            StaffProfile savedProfile = staffProfileRepository.save(staffProfile);
            if(savedProfile.getId() != null && staffProfileRequestDto.role() != null)
            {
                Roles role = roleService.getRolesByName(staffProfileRequestDto.role().name());
                UserRoles userRoles = UserRoles.builder()
                        .user(savedProfile)
                        .role(role)
                        .build();
                userRolesRepository.save(userRoles);
            }
            else {
                throw new StaffProfileNotFoundExceptions("Staff Profile Not Found");
            }
            return StaffMapper.toStaffProfileResponseDTO(savedProfile);
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public Boolean existsByEmail(String email) {
        return staffProfileRepository.existsByEmailIgnoreCase(email);
    }
}
