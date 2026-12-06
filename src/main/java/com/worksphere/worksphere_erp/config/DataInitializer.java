package com.worksphere.worksphere_erp.config;

import com.worksphere.worksphere_erp.entity.Role;
import com.worksphere.worksphere_erp.entity.User;
import com.worksphere.worksphere_erp.repository.RoleRepository;
import com.worksphere.worksphere_erp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // 1. Create Roles if not present
        Role adminRole = createRoleIfNotFound("ROLE_ADMIN");
        createRoleIfNotFound("ROLE_HR");
        createRoleIfNotFound("ROLE_MANAGER");
        createRoleIfNotFound("ROLE_EMPLOYEE");

        // 2. Create Default Admin User
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@worksphere.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEnabled(true);

            // Modifiable set pass kar rahe hain transaction ke andar
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            admin.setRoles(roles);

            userRepository.save(admin);
            System.out.println(">>> Default Admin User Created: admin / admin123");
        }
    }

    private Role createRoleIfNotFound(String name) {
        return roleRepository.findByName(name)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName(name);
                    return roleRepository.save(role);
                });
    }
}