package com.LMS.Exceptions.StaffService;

public class StaffAlreadyExistsExceptions extends RuntimeException {
    public StaffAlreadyExistsExceptions(String message) {
        super(message);
    }
}
