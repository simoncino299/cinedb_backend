package org.example.cinedatabase.config;

import org.example.cinedatabase.roles.Role;
import org.example.cinedatabase.roles.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== DATA INITIALIZER RUNNING ===");

        createRoleIfNotExists("ROLE_USER");
        createRoleIfNotExists("ROLE_MODERATOR");
        createRoleIfNotExists("ROLE_ADMIN");
    }

    private void createRoleIfNotExists(String name) {
        roleRepository.findByName(name)
                .orElseGet(() -> {
                    System.out.println("Saving role: " + name);
                    return roleRepository.save(
                            Role.builder()
                                    .name(name)
                                    .build()
                    );
                });
    }
}