package com.lms.identityservice.Model.Tenant;

import com.LMS.Constants.AccountStatus;
import com.LMS.Constants.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@DiscriminatorValue("STAFF")
public class StaffProfile extends Users {

    @Column(nullable = false, unique = true)
    private String employeeId; // Formal staff/payroll ID

    @Column(name = "designation")
    private String designations;
    @Column(nullable = false)
    private String department;

    private ZonedDateTime dateOfHire;

    private String employmentStatus;

    public StaffProfile() {
        super();
    }

    public StaffProfile(UUID id,
                        String firstName,
                        String lastName,
                        String email,
                        String password,
                        String phoneNumber,
                        Gender gender,
                        AccountStatus status,
                        List<Roles> roles,
                        ZonedDateTime createdAt,
                        ZonedDateTime updatedAt,
                        String employeeId,
                        String designations,
                        String department,
                        ZonedDateTime dateOfHire,
                        String employmentStatus) {
        super(id, firstName, lastName, email, password, phoneNumber,gender, status, roles, createdAt, updatedAt);
        this.employeeId = employeeId;
        this.designations = designations;
        this.department = department;
        this.dateOfHire = dateOfHire;
        this.employmentStatus = employmentStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDesignations() {
        return designations;
    }

    public void setDesignations(String designations) {
        this.designations = designations;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public ZonedDateTime getDateOfHire() {
        return dateOfHire;
    }

    public void setDateOfHire(ZonedDateTime dateOfHire) {
        this.dateOfHire = dateOfHire;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public void setEmploymentStatus(String employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    @PrePersist
    @PreUpdate
    public void prePersistUpdate() {
        if (this.employeeId != null) {
            this.employeeId = employeeId.toUpperCase();
        }
    }

    public static final class Builder extends Users.Builder {
        private String employeeId;
        private String designations;
        private String department;
        private ZonedDateTime dateOfHire;
        private String employmentStatus;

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

        public Builder employeeId(String employeeId) {
            this.employeeId = employeeId;
            return this;
        }

        public Builder designations(String designations) {
            this.designations = designations;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder dateOfHire(ZonedDateTime dateOfHire) {
            this.dateOfHire = dateOfHire;
            return this;
        }

        public Builder employmentStatus(String employmentStatus) {
            this.employmentStatus = employmentStatus;
            return this;
        }

        public StaffProfile build() {
            return new StaffProfile(id, firstName, lastName, email, password, phoneNumber, gender,status, roles, createdAt, updatedAt, employeeId, designations, department, dateOfHire, employmentStatus);
        }
    }
}
