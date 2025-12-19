package com.lms.identityservice.Mapper;


import com.LMS.DTOs.UserService.UserRole.UserRoleResponseDTO;
import com.lms.identityservice.Model.Tenant.UserRoles;

public class UserRoleMapper {

    public static UserRoleResponseDTO toUserRoleResponseDTO(UserRoles userRoles, String assignedBy) {
        return new UserRoleResponseDTO(
                userRoles.getId(),
                userRoles.getUser().getId(),
                userRoles.getUser().getFirstName()+" "+userRoles.getUser().getLastName(),
                userRoles.getRole().getId(),
                userRoles.getRole().getRoleName(),
                userRoles.getStatus(),
                assignedBy,
                userRoles.getUpdatedAt()
                );
    }
}
