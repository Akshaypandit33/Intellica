package com.lms.identityservice.Model.Global;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(
        schema = "global_metadata",
        name = "global_role_permissions",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_role_permission", columnNames = {"role_id", "permission_id"})
        },
        indexes = {
                @Index(name = "idx_global_roles_id", columnList = "role_id"),
                @Index(name = "idx_global_permissions_id", columnList = "permission_id")
        }
)
public class GlobalRolePermissions {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id")
    private GlobalRoles roles;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_id")
    private GlobalPermissions permissions;

    @CreationTimestamp
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    private ZonedDateTime updatedAt;

    // -------------------------
    //   Constructors
    // -------------------------

    public GlobalRolePermissions() {
    }

    public GlobalRolePermissions(UUID id, GlobalRoles roles, GlobalPermissions permissions,
                                 ZonedDateTime createdAt, ZonedDateTime updatedAt) {
        this.id = id;
        this.roles = roles;
        this.permissions = permissions;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // -------------------------
    //   Getters and Setters
    // -------------------------

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public GlobalRoles getRoles() {
        return roles;
    }

    public void setRoles(GlobalRoles roles) {
        this.roles = roles;
    }

    public GlobalPermissions getPermissions() {
        return permissions;
    }

    public void setPermissions(GlobalPermissions permissions) {
        this.permissions = permissions;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public ZonedDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(ZonedDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // -------------------------
    //   Builder Implementation
    // -------------------------

    public static class Builder {
        private UUID id;
        private GlobalRoles roles;
        private GlobalPermissions permissions;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder roles(GlobalRoles roles) {
            this.roles = roles;
            return this;
        }

        public Builder permissions(GlobalPermissions permissions) {
            this.permissions = permissions;
            return this;
        }

        public Builder createdAt(ZonedDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(ZonedDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public GlobalRolePermissions build() {
            return new GlobalRolePermissions(id, roles, permissions, createdAt, updatedAt);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
