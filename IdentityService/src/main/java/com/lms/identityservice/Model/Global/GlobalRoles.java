package com.lms.identityservice.Model.Global;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
        schema = "global_metadata",
        name = "global_roles",
        indexes = {
                @Index(name = "idx_global_roles_name", columnList = "name", unique = true)
        }
)
public class GlobalRoles {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String name;

    private String description;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "global_role_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    private Set<GlobalPermissions> permissions = new HashSet<>();

    private boolean isTemplate = false;

    @CreationTimestamp
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    private ZonedDateTime updatedAt;

    public GlobalRoles() {
    }

    public GlobalRoles(UUID id, String name, String description, Set<GlobalPermissions> permissions, boolean isTemplate, ZonedDateTime createdAt, ZonedDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        if (permissions != null) {
            this.permissions = permissions;
        }
        this.isTemplate = isTemplate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<GlobalPermissions> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<GlobalPermissions> permissions) {
        this.permissions = permissions;
    }

    public boolean isTemplate() {
        return isTemplate;
    }

    public void setTemplate(boolean template) {
        isTemplate = template;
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

    @PrePersist
    @PreUpdate
    private void prePersist() {
        if (this.name != null) {
            this.setName(this.getName().toUpperCase());
        }
    }

    public static final class Builder {
        private UUID id;
        private String name;
        private String description;
        private Set<GlobalPermissions> permissions = new HashSet<>();
        private boolean isTemplate;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;

        private Builder() {
        }

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder permissions(Set<GlobalPermissions> permissions) {
            this.permissions = permissions;
            return this;
        }

        public Builder isTemplate(boolean isTemplate) {
            this.isTemplate = isTemplate;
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

        public GlobalRoles build() {
            return new GlobalRoles(id, name, description, permissions, isTemplate, createdAt, updatedAt);
        }
    }
}
