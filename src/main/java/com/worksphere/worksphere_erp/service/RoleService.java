package com.worksphere.worksphere_erp.service;

import com.worksphere.worksphere_erp.entity.Role;
import com.worksphere.worksphere_erp.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @PostConstruct
    public void initDefaultRoles() {
        if (roleRepository.count() == 0) {
            roleRepository.save(new Role(null, "ROLE_ADMIN", "Administrator", "Full access to all modules including configurations & database management."));
            roleRepository.save(new Role(null, "ROLE_HR", "HR Manager", "Manage employees, view access, onboard team members, and assign assets."));
            roleRepository.save(new Role(null, "ROLE_EMPLOYEE", "Employee", "Read-only profile access, asset tracking, and personal request submissions."));
        }
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public void saveRole(Role role) {
        if (role.getName() != null && !role.getName().startsWith("ROLE_")) {
            role.setName("ROLE_" + role.getName().toUpperCase().trim().replace(" ", "_"));
        } else if (role.getName() != null) {
            role.setName(role.getName().toUpperCase().trim().replace(" ", "_"));
        }

        if (role.getDisplayName() == null || role.getDisplayName().trim().isEmpty()) {
            role.setDisplayName(role.getName().replace("ROLE_", "").replace("_", " "));
        }

        if (role.getDescription() == null || role.getDescription().trim().isEmpty()) {
            role.setDescription("Custom system role with assigned module permissions.");
        }

        roleRepository.save(role);
    }

    public Optional<Role> getRoleById(Long id) {
        return roleRepository.findById(id);
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }
}