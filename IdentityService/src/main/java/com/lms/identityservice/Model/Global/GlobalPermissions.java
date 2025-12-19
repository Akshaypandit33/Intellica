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
        name = "global_permissions",
        indexes = {
                @Index(name = "idx_global_permissions_action_id", columnList = "action_id"),
                @Index(name = "idx_global_permissions_resource_id", columnList = "resource_id")
        }
)
public class GlobalPermissions {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "action_id", nullable = false)
    private GlobalActions action;

    @ManyToOne
    @JoinColumn(name = "resource_id", nullable = false)
    private GlobalResources resources;

    @Column(unique = true)
    private String name;

    private String description;

    @ManyToMany(mappedBy = "permissions", fetch = FetchType.LAZY)
    private Set<GlobalRoles> globalRoles = new HashSet<>();

    @CreationTimestamp
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    private ZonedDateTime updatedAt;

    public GlobalPermissions() {
    }

    public GlobalPermissions(UUID id, GlobalActions action, GlobalResources resources, String name, String description, Set<GlobalRoles> globalRoles, ZonedDateTime createdAt, ZonedDateTime updatedAt) {
        this.id = id;
        this.action = action;
        this.resources = resources;
        this.name = name;
        this.description = description;
        if (globalRoles != null) {
            this.globalRoles = globalRoles;
        }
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

    public GlobalActions getAction() {
        return action;
    }

    public void setAction(GlobalActions action) {
        this.action = action;
    }

    public GlobalResources getResources() {
        return resources;
    }

    public void setResources(GlobalResources resources) {
        this.resources = resources;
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

    public Set<GlobalRoles> getGlobalRoles() {
        return globalRoles;
    }

    public void setGlobalRoles(Set<GlobalRoles> globalRoles) {
        this.globalRoles = globalRoles;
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
    public void prePersist() {
        if (this.action != null && this.action.getName() != null && this.resources != null && this.resources.getName() != null) {
            this.setName(this.action.getName() + "_" + this.resources.getName());
        }
        if (this.description == null && this.action != null && this.resources != null) {
            this.setDescription("Allows " + this.getAction().getName() + " on " + this.getResources().getName());
        }
    }

    public static final class Builder {
        private UUID id;
        private GlobalActions action;
        private GlobalResources resources;
        private String name;
        private String description;
        private Set<GlobalRoles> globalRoles = new HashSet<>();
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;

        private Builder() {
        }

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder action(GlobalActions action) {
            this.action = action;
            return this;
        }

        public Builder resources(GlobalResources resources) {
            this.resources = resources;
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

        public Builder globalRoles(Set<GlobalRoles> globalRoles) {
            this.globalRoles = globalRoles;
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

        public GlobalPermissions build() {
            return new GlobalPermissions(id, action, resources, name, description, globalRoles, createdAt, updatedAt);
        }
    }
}
