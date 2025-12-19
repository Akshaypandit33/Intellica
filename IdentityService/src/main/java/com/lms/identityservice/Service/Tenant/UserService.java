package com.lms.identityservice.Service.Tenant;

import com.LMS.DTOs.UserService.UserRequestDTO;
import com.LMS.DTOs.UserService.UserResponseDTO;
import com.lms.identityservice.Model.Tenant.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO userRequestDTO);
    Page<UserResponseDTO> getAllUsers(Pageable pageable);
    UserResponseDTO getUserById(UUID id);
    UserResponseDTO getUserByEmail(String email);
    Boolean userExistsByEmail(String email);
    UserResponseDTO authenticateUser(String email, String password);
    Page<UserResponseDTO> searchUsers(Pageable pageable, String query);
    Boolean useExistByUserId(UUID id);
    Users getUserByUserId(UUID id);
}
