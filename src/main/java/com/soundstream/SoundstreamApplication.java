package com.soundstream;

import com.soundstream.model.ERole;
import com.soundstream.model.Role;
import com.soundstream.model.User;
import com.soundstream.repository.RoleRepository;
import com.soundstream.repository.UserRepository;
import com.soundstream.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SoundstreamApplication implements CommandLineRunner {

    @Autowired
    FileStorageService storageService;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(SoundstreamApplication.class, args);
    }

    @Override
    public void run(String... arg) throws Exception {
        try {
            storageService.init();
            System.out.println("File storage initialized successfully");
        } catch (Exception e) {
            System.out.println("File storage initialization error: " + e.getMessage());
        }

        try {
            createTestData();
            System.out.println("Test data created successfully");
        } catch (Exception e) {
            System.out.println("Test data creation error: " + e.getMessage());
        }
    }

    private void createTestData() {
        // Create roles
        if (roleRepository.count() == 0) {
            roleRepository.save(new Role(ERole.ROLE_USER));
            roleRepository.save(new Role(ERole.ROLE_PREMIUM));
            roleRepository.save(new Role(ERole.ROLE_ADMIN));
            System.out.println("Default roles created");
        }

        // Create test user
        if (userRepository.count() == 0) {
            User user = new User("testuser", "test@example.com", passwordEncoder.encode("password123"));
            userRepository.save(user);
            System.out.println("Test user created: testuser / password123");
        }
    }
}