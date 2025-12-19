package com.lms.identityservice.Mapper;

import com.LMS.Constants.AccountStatus;
import com.LMS.DTOs.ProfileDTO.StudentProfileDTO;
import com.lms.identityservice.Model.Tenant.StudentProfile;

import java.time.ZonedDateTime;

public class StudentMapper {

    public static StudentProfileDTO toResponseDTO(StudentProfile studentProfile)
    {
        return new StudentProfileDTO(
                studentProfile.getId(),
                studentProfile.getFirstName(),
                studentProfile.getLastName(),
                studentProfile.getEmail(),
                studentProfile.getPhoneNumber(),
                studentProfile.getStatus().toString(),
                studentProfile.getStudentId(),
                studentProfile.getEnrollmentNumber(),
                studentProfile.getDepartmentName(),
                studentProfile.getBranchName(),
                studentProfile.getEnrollmentDate(),
                studentProfile.getCurrentSemester()

        );
    }

    public static StudentProfile toModel(StudentProfileDTO studentProfileDTO)
    {
        StudentProfile profile = new StudentProfile();
        profile.setFirstName(studentProfileDTO.firstName());
        profile.setLastName(studentProfileDTO.lastName());
        profile.setEmail(studentProfileDTO.email());
        profile.setPhoneNumber(studentProfileDTO.phoneNumber());
        profile.setStatus(AccountStatus.valueOf(studentProfileDTO.status()));
        profile.setStudentId(studentProfileDTO.studentId());
        profile.setEnrollmentNumber(studentProfileDTO.enrollmentNumber());
        profile.setEnrollmentDate(studentProfileDTO.enrollmentDate() != null ? studentProfileDTO.enrollmentDate() : ZonedDateTime.now());
        profile.setDepartmentName(studentProfileDTO.departmentName());
        profile.setBranchName(studentProfileDTO.branchName());
        profile.setCurrentSemester(studentProfileDTO.currentSemester());
        return profile;
    }
}
