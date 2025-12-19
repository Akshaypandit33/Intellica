package com.lms.identityservice.FeignClients;

import com.LMS.DTOs.TenantDTO.TenantResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "TENANT-MANAGEMENT-SERVICE", contextId = "tenant-management-service-identity-service", path = "/api/v1/tenants")
public interface TenantService {

    @GetMapping
    public ResponseEntity<Page<TenantResponseDTO>> getAllTenants(Pageable pageable);
}
