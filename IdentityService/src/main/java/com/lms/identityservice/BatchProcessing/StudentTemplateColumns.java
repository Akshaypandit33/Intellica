package com.lms.identityservice.BatchProcessing;

public  class StudentTemplateColumns {
        public static final String[] HEADERS = {
                "Student ID", "First Name", "Last Name", "Email Address","Phone Number", "Enrollment Number",
                "Current semester"
        };
        public static final String SHEET_NAME = "Student Data";
        public static final String FILE_NAME = "student_profile_template.xlsx";
    }