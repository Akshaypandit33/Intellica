package com.lms.identityservice.Mapper;

import com.LMS.Constants.AccountStatus;
import com.LMS.Constants.Gender;
import com.LMS.DTOs.RolesDTO.RoleResponseDTO;
import com.LMS.DTOs.UserService.UserRequestDTO;
import com.LMS.DTOs.UserService.UserResponseDTO;
import com.lms.identityservice.Model.Tenant.Roles;
import com.lms.identityservice.Model.Tenant.Users;

import java.util.ArrayList;
import java.util.List;

public class UserMapper {

    public static UserResponseDTO userToUserResponseDTO(Users user) {
        List<RoleResponseDTO> roles = new ArrayList<>();
        for(Roles role : user.getRoles()) {

            roles.add(RoleMapper.toRoleResponseDTO(role));
        }
        return new UserResponseDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getGender().toString(),
                user.getStatus(),roles);
    }

    public static Users userDTOToUser(UserRequestDTO userRequestDTO) {

       return Users.builder()
                .email(userRequestDTO.email())
                .firstName(userRequestDTO.firstName())
                .lastName(userRequestDTO.lastName())
                .phoneNumber(userRequestDTO.phoneNumber())
                .gender(Gender.valueOf(userRequestDTO.gender()))
                .status(AccountStatus.valueOf(userRequestDTO.accountStatus()))
                .build();
    }
}
