package com.lms.identityservice.Controller.Flyway;

import com.lms.identityservice.Kafka.Config.TenantEventListener;
import com.lms.identityservice.Seeder.TenantRolesSeeder;
import com.lms.tenantcore.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mg")
public class MigrationController {

    private final TenantEventListener tenantEventListener;
    private final TenantRolesSeeder  tenantRolesSeeder;
    @GetMapping("/{schemaName}")
    public void migrate(@PathVariable String schemaName) {
        tenantEventListener.createTableInSchema(schemaName);
    }

    @PostMapping("/seed/{schemaName}")
    public String seedRoles(@PathVariable String schemaName) {
        TenantContext.setCurrentTenant(schemaName);
        tenantRolesSeeder.addRoles();
        return "success";
    }
}
