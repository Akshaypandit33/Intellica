package com.lms.tenantmanagementservice.Repository;

import com.LMS.Constants.TenantStatus;
import com.lms.tenantmanagementservice.Model.Tenants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TenantRepository extends JpaRepository<Tenants, UUID> {
    void deleteTenantsById(UUID tenantId);

    Optional<Tenants> findByCollegeCode(String upperCase);

    int countTenantsByStatus(TenantStatus status);

    @Query("SELECT COUNT(*) from Tenants")
    int countAllTenants();

}

