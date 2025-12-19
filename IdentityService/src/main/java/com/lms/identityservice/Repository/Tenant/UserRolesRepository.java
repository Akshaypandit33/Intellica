package com.lms.identityservice.Repository.Tenant;

import com.lms.identityservice.Model.Tenant.UserRoles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRolesRepository extends JpaRepository<UserRoles, UUID> {
    boolean existsUserRolesByUser_IdAndRole_RoleName(UUID userId, String roleRoleName);
}
