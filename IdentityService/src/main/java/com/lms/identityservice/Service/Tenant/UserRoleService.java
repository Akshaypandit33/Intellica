package com.lms.identityservice.Service.Tenant;

import com.LMS.DTOs.UserService.UserResponseDTO;
import com.LMS.DTOs.UserService.UserRole.UserRoleRequestDTO;
import com.LMS.DTOs.UserService.UserRole.UserRoleResponseDTO;

public interface UserRoleService {
    UserRoleResponseDTO assignRole(UserRoleRequestDTO userRoleRequestDTO);

}
