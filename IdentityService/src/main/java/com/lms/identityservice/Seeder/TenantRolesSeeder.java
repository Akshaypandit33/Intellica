package com.lms.identityservice.Seeder;

import com.LMS.Constants.DefaultRoles;
import com.lms.identityservice.Model.Tenant.Roles;
import com.lms.identityservice.Repository.Tenant.RolesRepository;
import com.lms.identityservice.Service.Tenant.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TenantRolesSeeder {

    List<Roles> rolesList = new ArrayList<>();
    private final RolesRepository rolesRepository;
    private final RoleService roleService;
    public void addRoles()
    {
            for(DefaultRoles role : DefaultRoles.values())
            {
                Roles newRole = Roles.builder()
                        .roleName(role.toString())
                        .roleDescription("Default description for "+role.toString())
                        .build();
                if(!rolesRepository.existsByRoleNameIgnoreCase(newRole.getRoleName()))
                {
                    rolesList.add(newRole);
                }

            }
            rolesRepository.saveAll(rolesList);
    }
}
