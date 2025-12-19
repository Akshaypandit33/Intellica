package com.lms.identityservice.Model.Global;

import com.LMS.Constants.Status;
import com.LMS.Constants.TenantStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class AdminsMetadata {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private UUID userId;
    private String schemaName;
    private String tenantName;
    private String email;
    private String full_name;
    private Status status = Status.ACTIVE;
}
