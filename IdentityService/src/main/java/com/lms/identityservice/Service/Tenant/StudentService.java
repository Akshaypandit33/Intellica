package com.lms.identityservice.Service.Tenant;

import com.LMS.DTOs.ProfileDTO.StudentProfileDTO;
import com.lms.identityservice.Model.Tenant.StudentProfile;

import java.util.List;

public interface StudentService {

    StudentProfile addStudentProfile(StudentProfileDTO studentProfileDTO);
    StudentProfile updateStudentProfile(String studentId, StudentProfileDTO studentProfileDTO);
    StudentProfile getStudentProfileByStudentID(String studentID);
    StudentProfile getStudentProfileByEmail(String email);
    List<StudentProfile> searchStudentProfile(String query);
    List<StudentProfile> getAllStudentProfiles();

}
