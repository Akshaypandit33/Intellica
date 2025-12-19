package com.LMS.DTOs.AdminsDTO;


import com.LMS.Constants.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.UUID;

public record AdminMetadataDTO(UUID id, UUID userId, @NotNull @NotEmpty @NotBlank String schemaName,
                        @NotNull @NotEmpty @NotBlank String tenantName, String email, String full_name,
                        @NotNull Status status) implements Serializable {
}
