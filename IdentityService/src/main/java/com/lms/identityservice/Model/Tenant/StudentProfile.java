package com.lms.identityservice.Model.Tenant;

import com.LMS.Constants.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import com.LMS.Constants.AccountStatus;

@Entity
@DiscriminatorValue("STUDENT")
public class StudentProfile extends Users {

    @Column(nullable = false)
    private String studentId;

    @Column(nullable = false, unique = true)
    private String enrollmentNumber;
    @Column(nullable = false)
    private String departmentName;
    private String branchName;
    private ZonedDateTime enrollmentDate;
    private int currentSemester;

    public StudentProfile() {
        super();
    }

    public StudentProfile(UUID id,
                          String firstName,
                          String lastName,
                          String email,
                          String password,
                          String phoneNumber,
                          Gender gender,
                          AccountStatus status,
                          java.util.List<Roles> roles,
                          ZonedDateTime createdAt,
                          ZonedDateTime updatedAt,
                          String studentId,
                          String enrollmentNumber,
                          String departmentName,
                          String branchName,
                          ZonedDateTime enrollmentDate,
                          int currentSemester) {
        super(id, firstName, lastName, email, password, phoneNumber,gender, status, roles, createdAt, updatedAt);
        this.studentId = studentId;
        this.enrollmentNumber = enrollmentNumber;
        this.departmentName = departmentName;
        this.branchName = branchName;
        this.enrollmentDate = enrollmentDate;
        this.currentSemester = currentSemester;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getEnrollmentNumber() {
        return enrollmentNumber;
    }

    public void setEnrollmentNumber(String enrollmentNumber) {
        this.enrollmentNumber = enrollmentNumber;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public ZonedDateTime getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(ZonedDateTime enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public int getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(int currentSemester) {
        this.currentSemester = currentSemester;
    }

    public static final class Builder extends Users.Builder {
        private String studentId;
        private String enrollmentNumber;
        private String departmentName;
        private String branchName;
        private ZonedDateTime enrollmentDate;
        private int currentSemester;

        @Override
        public Builder id(UUID id) {
            super.id(id);
            return this;
        }

        @Override
        public Builder firstName(String firstName) {
            super.firstName(firstName);
            return this;
        }

        @Override
        public Builder lastName(String lastName) {
            super.lastName(lastName);
            return this;
        }

        @Override
        public Builder email(String email) {
            super.email(email);
            return this;
        }

        @Override
        public Builder password(String password) {
            super.password(password);
            return this;
        }

        @Override
        public Builder phoneNumber(String phoneNumber) {
            super.phoneNumber(phoneNumber);
            return this;
        }

        @Override
        public Builder status(AccountStatus status) {
            super.status(status);
            return this;
        }

        @Override
        public Builder roles(List<Roles> roles) {
            super.roles(roles);
            return this;
        }

        @Override
        public Builder createdAt(ZonedDateTime createdAt) {
            super.createdAt(createdAt);
            return this;
        }

        @Override
        public Builder updatedAt(ZonedDateTime updatedAt) {
            super.updatedAt(updatedAt);
            return this;
        }

        public Builder studentId(String studentId) {
            this.studentId = studentId;
            return this;
        }

        public Builder enrollmentNumber(String enrollmentNumber) {
            this.enrollmentNumber = enrollmentNumber;
            return this;
        }

        public Builder departmentName(String departmentName) {
            this.departmentName = departmentName;
            return this;
        }

        public Builder branchName(String branchName) {
            this.branchName = branchName;
            return this;
        }

        public Builder enrollmentDate(ZonedDateTime enrollmentDate) {
            this.enrollmentDate = enrollmentDate;
            return this;
        }

        public Builder currentSemester(int currentSemester) {
            this.currentSemester = currentSemester;
            return this;
        }

        public StudentProfile build() {
            return new StudentProfile(id, firstName, lastName, email, password, phoneNumber, gender, status, roles, createdAt, updatedAt, studentId, enrollmentNumber, departmentName, branchName, enrollmentDate, currentSemester);
        }
    }
}