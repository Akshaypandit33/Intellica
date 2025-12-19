package com.lms.identityservice.Controller.Tenant;

import com.LMS.DTOs.LoginRequestDTO;
import com.LMS.DTOs.UserService.UserRequestDTO;
import com.LMS.DTOs.UserService.UserResponseDTO;
import com.lms.identityservice.Service.Tenant.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/user")
public class UserController {

    private final UserService userService;

    @RequestMapping("/authenticate")
    public ResponseEntity<UserResponseDTO> authenticateUser(@RequestBody LoginRequestDTO loginRequestDTO) {
        return ResponseEntity.ok(userService.authenticateUser(loginRequestDTO.email(),  loginRequestDTO.password()));
    }
}
