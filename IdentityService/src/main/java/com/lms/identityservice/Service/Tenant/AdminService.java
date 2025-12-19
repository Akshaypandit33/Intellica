package com.lms.identityservice.Service.Tenant;


import com.LMS.DTOs.UserService.UserResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface AdminService {
    Page<UserResponseDTO> getAllUsers(Pageable pageable);
    UserResponseDTO getUserById(UUID id);
    UserResponseDTO getUserByEmail(String email);
}
