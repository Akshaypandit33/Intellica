package com.lms.identityservice.ExceptionHandler;

import com.LMS.Exceptions.ErrorResponse;
import com.LMS.Exceptions.InvalidCredentialsException;
import com.LMS.Exceptions.StaffService.StaffAlreadyExistsExceptions;
import com.LMS.Exceptions.StaffService.StaffProfileNotFoundExceptions;
import com.LMS.Exceptions.StudentService.StudentAlreadyExistsException;
import com.LMS.Exceptions.StudentService.StudentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStudentNotFoundException(StudentNotFoundException e) {
        return handleNotFound(e.getMessage());
    }

    @ExceptionHandler(StudentAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleStudentAlreadyExistsException(StudentAlreadyExistsException e) {
        return handleAlreadyExists(e.getMessage());
    }

    @ExceptionHandler(StaffAlreadyExistsExceptions.class)
    public ResponseEntity<ErrorResponse> handleStaffAlreadyExistsExceptions(StaffAlreadyExistsExceptions ex)
    {
        return handleAlreadyExists(ex.getMessage());
    }

    @ExceptionHandler(StaffProfileNotFoundExceptions.class)
    public ResponseEntity<ErrorResponse> handleStaffProfileNotFOundException(StaffProfileNotFoundExceptions ex)
    {
        return handleNotFound(ex.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredentialsException(InvalidCredentialsException e) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setErrorMessage(e.getMessage());
        errorResponse.setStatus(HttpStatus.UNAUTHORIZED);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }

    private ResponseEntity<ErrorResponse> handleNotFound(String message)
    {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(HttpStatus.NOT_FOUND)
                .errorMessage(message)
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    private ResponseEntity<ErrorResponse> handleAlreadyExists(String message)
    {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(HttpStatus.CONFLICT)
                .errorMessage(message)
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }
}
