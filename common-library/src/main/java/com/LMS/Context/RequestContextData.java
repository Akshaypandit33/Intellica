package com.LMS.Context;


import java.util.List;
import java.util.UUID;

public class RequestContextData {

    private UUID userId;
    private UUID tenantId;
    private String schemaName;
    private String tenantName;
    private String userName;
    private List<String> roles;
    private List<String> hasPermissions;

    public RequestContextData() {
    }

    public RequestContextData(UUID userId,
                              UUID tenantId,
                              String schemaName,
                              String tenantName,
                              String userName,
                              List<String> roles,
                              List<String> hasPermissions) {
        this.userId = userId;
        this.tenantId = tenantId;
        this.schemaName = schemaName;
        this.tenantName = tenantName;
        this.userName = userName;
        this.roles = roles;
        this.hasPermissions = hasPermissions;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UUID getTenantId() {
        return tenantId;
    }

    public void setTenantId(UUID tenantId) {
        this.tenantId = tenantId;
    }

    public String getSchemaName() {
        return schemaName;
    }

    public void setSchemaName(String schemaName) {
        this.schemaName = schemaName;
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public List<String> getHasPermissions() {
        return hasPermissions;
    }

    public void setHasPermissions(List<String> hasPermissions) {
        this.hasPermissions = hasPermissions;
    }
}
