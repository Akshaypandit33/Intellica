package com.lms.identityservice.Model.Tenant;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.UUID;

/**
 * DTO for {@link Roles}
 */
public record RolesDto(UUID id, String roleName, String roleDescription, ZonedDateTime createdAt,
                       ZonedDateTime updatedAt) implements Serializable {
}