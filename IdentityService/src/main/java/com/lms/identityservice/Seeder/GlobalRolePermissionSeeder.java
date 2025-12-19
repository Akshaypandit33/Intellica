package com.lms.identityservice.Seeder;

import com.LMS.Constants.ACTIONS;
import com.LMS.Constants.DefaultRoles;
import com.LMS.Constants.ResourcesName;
import com.lms.identityservice.Kafka.Config.TenantEventListener;
import com.lms.identityservice.Model.Global.*;
import com.lms.identityservice.Repository.Global.*;
import com.lms.tenantcore.TenantContext;
import com.lms.tenantcore.TenantSchemaInitializer;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Configuration
@RequiredArgsConstructor
@Transactional
public class GlobalRolePermissionSeeder implements CommandLineRunner {

    private final TenantSchemaInitializer tenantSchemaInitializer;
    private final TenantEventListener tenantEventListener;
    private final DataSource dataSource;

    private final GlobalActionsRepository globalActionsRepository;
    private final GlobalResourceRepository globalResourceRepository;
    private final GlobalPermissionRepository globalPermissionRepository;
    private final GlobalRoleRepository globalRoleRepository;
    private final GlobalRolePermissionRepository globalRolePermissionRepository;

    String schemaName = "global_metadata";
    @Override
    public void run(String... args) throws Exception {
        flywayMigration("public");
        flywayMigration(schemaName);
        TenantContext.setCurrentTenant(schemaName);
        actionSeeder();
        resourceSeeder();
        permissionSeeder();
    }


    private void flywayMigration(String name)
    {
        // create schema

        tenantSchemaInitializer.createTenantSchema(name);
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .locations("classpath:db/migration/Global")
                .schemas(name)
                .baselineOnMigrate(true)
                .load();
        flyway.repair();
        flyway.migrate();
    }

    private void actionSeeder()
    {
        List<GlobalActions> globalActions = new ArrayList<>();
        for(ACTIONS action : ACTIONS.values())
        {
            if(!globalActionsRepository.existsByNameIgnoreCase(action.name()))
            {
                GlobalActions globalActions1 = GlobalActions.builder()
                        .name(action.name())
                        .description("Description for action " + action.name())
                        .build();
                globalActions.add(globalActions1);
            }
        }
        globalActionsRepository.saveAll(globalActions);
    }

    private void resourceSeeder()
    {
        List<GlobalResources> resources = new ArrayList<>();
        for(ResourcesName resourcesName : ResourcesName.values())
        {
            if(!globalResourceRepository.existsByName(resourcesName.name()))
            {
                GlobalResources resources1 = GlobalResources.builder()
                        .name(resourcesName.name())
                        .description("Description for resource " + resourcesName.name())
                        .resourceType(resourcesName.name())
                        .build();
                resources.add(resources1);
            }
        }
        globalResourceRepository.saveAll(resources);
    }

    private void permissionSeeder()
    {
        List<GlobalPermissions> globalPermissions = new ArrayList<>();

        List<GlobalActions> globalActionsList = globalActionsRepository.findAll();
        List<GlobalResources> globalResourcesList = globalResourceRepository.findAll();

        for(GlobalActions globalActions : globalActionsList)
        {
            for(GlobalResources globalResources : globalResourcesList)
            {
                if(globalActions.getId() != null &&
                        globalResources.getId() != null &&
                        !globalPermissionRepository.existsByActionIdAndResourcesId(
                                globalActions.getId(), globalResources.getId())
                )
                {
                    GlobalPermissions permissions = GlobalPermissions.builder()
                            .name(globalActions.getName() + " "+globalResources.getName()                )
                            .action(globalActions)
                            .resources(globalResources)
                            .description("Allow "+globalActions.getName()+" on resource "+globalResources.getName())
                            .build();
                    globalPermissions.add(permissions);
                }
            }
            globalPermissionRepository.saveAll(globalPermissions);
        }

    }

    private void roleSeed()
    {
        List<GlobalRoles> globalRoles = new ArrayList<>();
        for(DefaultRoles roles : DefaultRoles.values())
        {
            if(!globalRoleRepository.existsByName(roles.name()))
            {
                GlobalRoles roles1 = GlobalRoles.builder()
                        .name(roles.name())
                        .description("Description for role " + roles.name())
                        .build();
                globalRoles.add(roles1);
            }
        }
        globalRoleRepository.saveAll(globalRoles);
    }

}
