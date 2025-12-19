package com.lms.identityservice.Service.Tenant.ServiceImpl;

import com.LMS.Constants.AccountStatus;
import com.LMS.DTOs.ProfileDTO.StudentProfileDTO;
import com.LMS.Exceptions.StudentService.StudentNotFoundException;
import com.lms.identityservice.Mapper.StudentMapper;
import com.lms.identityservice.Model.Tenant.Roles;
import com.lms.identityservice.Model.Tenant.StudentProfile;
import com.lms.identityservice.Model.Tenant.UserRoles;
import com.lms.identityservice.Model.Tenant.Users;
import com.lms.identityservice.Repository.Tenant.StudentProfileRepository;
import com.lms.identityservice.Repository.Tenant.UserRepository;
import com.lms.identityservice.Repository.Tenant.UserRolesRepository;
import com.lms.identityservice.Service.Tenant.RoleService;
import com.lms.identityservice.Service.Tenant.StudentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final static String studentDefaultPassword = "student@123";
    private final StudentProfileRepository studentProfileRepository;
    private final UserRolesRepository userRolesRepository;
    private final UserRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public StudentProfile addStudentProfile(StudentProfileDTO studentProfileDTO) {
        StudentProfile studentProfile = StudentMapper.toModel(studentProfileDTO);
        try
        {
            studentProfile.setPassword(passwordEncoder.encode(studentDefaultPassword));
            StudentProfile savedProfile = studentProfileRepository.save(studentProfile);
            Users user = userRepository.findById(savedProfile.getId()).orElse(null);
            if (user != null) {
                Roles roles = roleService.getRolesByName("STUDENT");
                UserRoles userRoles = UserRoles.builder()
                        .role(roles)
                        .user(user)
                        .assignedBy(null)
                        .build();
                userRolesRepository.save(userRoles);
            }
            return savedProfile;
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<StudentProfile> getAllStudentProfiles() {
        return studentProfileRepository.findAll();
    }

    @Override
    public StudentProfile updateStudentProfile(String studentId,StudentProfileDTO studentProfileDTO) {

        StudentProfile existingProfile = getStudentProfileByStudentID(studentId);
        if (studentProfileDTO.firstName() != null && !studentProfileDTO.firstName().isBlank()) {
            existingProfile.setFirstName(studentProfileDTO.firstName());
        }
        if (studentProfileDTO.lastName() != null && !studentProfileDTO.lastName().isBlank()) {
            existingProfile.setLastName(studentProfileDTO.lastName());
        }
        if (studentProfileDTO.email() != null && !studentProfileDTO.email().isBlank()) {
            existingProfile.setEmail(studentProfileDTO.email());
        }
        if (studentProfileDTO.phoneNumber() != null && !studentProfileDTO.phoneNumber().isBlank()) {
            existingProfile.setPhoneNumber(studentProfileDTO.phoneNumber());
        }

        // Handle Status (must be a valid Enum value if present)
        if (studentProfileDTO.status() != null && !studentProfileDTO.status().isBlank()) {
            existingProfile.setStatus(AccountStatus.valueOf(studentProfileDTO.status().toUpperCase()));
    }


        if (studentProfileDTO.studentId() != null && !studentProfileDTO.studentId().isBlank()) {
            existingProfile.setStudentId(studentProfileDTO.studentId());
        }
        if (studentProfileDTO.enrollmentNumber() != null && !studentProfileDTO.enrollmentNumber().isBlank()) {
            existingProfile.setEnrollmentNumber(studentProfileDTO.enrollmentNumber());
        }
        if (studentProfileDTO.departmentName() != null && !studentProfileDTO.departmentName().isBlank()) {
            existingProfile.setDepartmentName(studentProfileDTO.departmentName());
        }
        if (studentProfileDTO.branchName() != null && !studentProfileDTO.branchName().isBlank()) {
            existingProfile.setBranchName(studentProfileDTO.branchName());
        }

        if (studentProfileDTO.currentSemester() > 0) {
            existingProfile.setCurrentSemester(studentProfileDTO.currentSemester());
        }

        return studentProfileRepository.save(existingProfile);
    }

    @Override
    public StudentProfile getStudentProfileByStudentID(String studentID) {
        Optional<StudentProfile> studentProfile = studentProfileRepository.findByStudentIdIgnoreCase(studentID);
        return studentProfile.orElseThrow(
                () -> new StudentNotFoundException("Student with studentId " + studentID + " not found")
        );
    }

    @Override
    public StudentProfile getStudentProfileByEmail(String email) {
        return studentProfileRepository.findByEmailIgnoreCase((email)).orElseThrow(
                () -> new StudentNotFoundException("Student with email " + email + " not found")
        );
    }

    @Override
    public List<StudentProfile> searchStudentProfile(String query) {
        return studentProfileRepository.searchStudentsByQuery(query);
    }
}
