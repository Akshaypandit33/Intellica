package com.lms.identityservice.Service.Tenant.ServiceImpl;

import com.LMS.DTOs.UserService.UserRequestDTO;
import com.LMS.DTOs.UserService.UserResponseDTO;
import com.LMS.Exceptions.InvalidCredentialsException;
import com.LMS.Exceptions.UserService.EmailAlreadyExistsException;
import com.LMS.Exceptions.UserService.UserNotFoundException;
import com.lms.identityservice.Mapper.UserMapper;
import com.lms.identityservice.Model.Tenant.Users;
import com.lms.identityservice.Repository.Tenant.RolesRepository;
import com.lms.identityservice.Repository.Tenant.UserRepository;
import com.lms.identityservice.Service.Tenant.RoleService;
import com.lms.identityservice.Service.Tenant.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;

    @Override
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {

        // first check whether the user already exists or not
        if(userExistsByEmail(userRequestDTO.email()))
        {
            throw new EmailAlreadyExistsException("Email already exists");
        }
        Users user = UserMapper.userDTOToUser(userRequestDTO);
        user.setPassword(passwordEncoder.encode(userRequestDTO.password()));
        if(!userRequestDTO.roles().isEmpty())
        {

//            roleService.existsRolesByName();
        }

        return null;
    }

    @Override
    public Page<UserResponseDTO> getAllUsers(Pageable pageable) {
        Page<Users> usersPage = userRepository.findAll(pageable);
        return usersPage.map(UserMapper::userToUserResponseDTO);
    }

    @Override
    public UserResponseDTO getUserById(UUID id) {
        return UserMapper.userToUserResponseDTO(userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("User not found")
        ));
    }
    @Override
    public Users getUserByUserId(UUID id) {
        return userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("User not found")
        );
    }


    private Users findByEmailForAuth(String email) {
        return userRepository.findByEmailIgnoreCase(email).orElseThrow(
                () -> new InvalidCredentialsException("User not found")
        );
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {

        return UserMapper.userToUserResponseDTO(userRepository.findByEmailIgnoreCase(email).orElseThrow(
                () -> new UserNotFoundException("User not found")
        ));
    }

    @Override
    public Boolean userExistsByEmail(String email) {
        return userRepository.existsUsersByEmailIgnoreCase(email);
    }

    @Override
    public UserResponseDTO authenticateUser(String email, String password) {
        Users user = findByEmailForAuth(email);
        if(!user.getPassword().equals(passwordEncoder.encode(password)))
        {
            throw new InvalidCredentialsException("Invalid Credentials");
        }
        return UserMapper.userToUserResponseDTO(user);
    }

    @Override
    public Page<UserResponseDTO> searchUsers(Pageable pageable, String query) {
        Page<Users> usersPage = userRepository.searchUsers(query, pageable);
        return usersPage.map(UserMapper::userToUserResponseDTO);
    }

    @Override
    public Boolean useExistByUserId(UUID id) {
        return userRepository.existsUsersByIdIs(id);
    }
}
