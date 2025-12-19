package com.lms.identityservice.Service.Tenant.ServiceImpl;

import com.LMS.DTOs.UserService.UserRole.UserRoleRequestDTO;
import com.LMS.DTOs.UserService.UserRole.UserRoleResponseDTO;
import com.LMS.Exceptions.RoleService.RoleNotFoundException;
import com.LMS.Exceptions.UserRoleService.DuplicateRoleAssignmentException;
import com.LMS.Exceptions.UserService.UserNotFoundException;
import com.lms.identityservice.Mapper.UserRoleMapper;
import com.lms.identityservice.Model.Tenant.UserRoles;
import com.lms.identityservice.Repository.Tenant.UserRolesRepository;
import com.lms.identityservice.Service.Tenant.RoleService;
import com.lms.identityservice.Service.Tenant.UserRoleService;
import com.lms.identityservice.Service.Tenant.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class UserRoleServiceImpl implements UserRoleService {

    private final UserService userService;
    private final RoleService roleService;
    private final UserRolesRepository userRolesRepository;

    @Override
    public UserRoleResponseDTO assignRole(UserRoleRequestDTO userRoleRequestDTO) {
        if(userRoleRequestDTO.userId() != null && !userRoleRequestDTO.roleName().isEmpty())
        {
            if(userService.useExistByUserId(userRoleRequestDTO.userId()))
            {
                throw new UserNotFoundException("User with this id does not exist");
            }
            if(roleService.existsRolesByName(userRoleRequestDTO.roleName()))
            {
                throw new RoleNotFoundException("Role with this name does not exist");
            }

            if(userRolesRepository.existsUserRolesByUser_IdAndRole_RoleName(userRoleRequestDTO.userId(), userRoleRequestDTO.roleName().toUpperCase()))
            {
                throw new DuplicateRoleAssignmentException("User have the same role as the role assigned");
            }

             UserRoles userRoles = UserRoles.builder()
                     .user(userService.getUserByUserId(userRoleRequestDTO.userId()))
                     .role(roleService.getRolesByName(userRoleRequestDTO.roleName().toUpperCase()))
                     .build();
            UserRoles savedUserRole = userRolesRepository.save(userRoles);
            return UserRoleMapper.toUserRoleResponseDTO(savedUserRole, "");
        }
        return null;
    }
}
