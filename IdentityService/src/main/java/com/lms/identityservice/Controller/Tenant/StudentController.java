package com.lms.identityservice.Controller.Tenant;

import com.LMS.DTOs.ProfileDTO.StudentProfileDTO;
import com.lms.identityservice.BatchProcessing.StudentTemplateColumns;
import com.lms.identityservice.Mapper.StudentMapper;
import com.lms.identityservice.Model.Tenant.StudentProfile;
import com.lms.identityservice.Service.Tenant.ExcelService;
import com.lms.identityservice.Service.Tenant.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/students")
public class StudentController {

    private final StudentService studentService;
    private final ExcelService excelService;

    @GetMapping("/all")
    public ResponseEntity<List<StudentProfileDTO>> getAllStudentProfiles() {
        List<StudentProfileDTO> profileDTOList = new ArrayList<>();
        List<StudentProfile> studentProfileList = studentService.getAllStudentProfiles();
        for (StudentProfile studentProfile : studentProfileList) {
            profileDTOList.add(StudentMapper.toResponseDTO(studentProfile));
        }
        return ResponseEntity.ok(profileDTOList);
    }

    @PutMapping
    public ResponseEntity<StudentProfileDTO> updateStudentProfile(
            @RequestParam String studentId,
            @RequestBody StudentProfileDTO studentProfileDTO) {
        return ResponseEntity.ok(
                StudentMapper.toResponseDTO(
                        studentService.updateStudentProfile(studentId, studentProfileDTO)
                )
        );
    }

    @PostMapping
    public ResponseEntity<StudentProfileDTO> addStudentProfile(@RequestBody StudentProfileDTO studentProfileDTO) {
        return ResponseEntity.ok(StudentMapper.toResponseDTO(studentService.addStudentProfile(studentProfileDTO)));
    }

    @GetMapping()
    public ResponseEntity<List<StudentProfileDTO>> searchStudentProfile(@RequestParam String query) {
        List<StudentProfileDTO> studentProfileDTOList = new ArrayList<>();
        List<StudentProfile> studentProfileList = studentService.searchStudentProfile(query);
        for (StudentProfile studentProfile : studentProfileList) {
            studentProfileDTOList.add(StudentMapper.toResponseDTO(studentProfile));
        }
        return ResponseEntity.ok(studentProfileDTOList);
    }

    @GetMapping("/template/download")
    public ResponseEntity<InputStreamResource> downloadTemplate() {

        // Call the implemented method from the service
        ByteArrayInputStream excelStream = excelService.generateStudentTemplate();

        HttpHeaders headers = new HttpHeaders();
        // Sets the filename and forces the browser to download (attachment)
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + StudentTemplateColumns.FILE_NAME);

        return ResponseEntity
                .ok()
                // Set the correct MIME type for .xlsx files
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(excelStream));
    }


}
