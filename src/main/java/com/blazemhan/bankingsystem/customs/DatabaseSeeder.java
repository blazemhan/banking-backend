package com.blazemhan.bankingsystem.customs;

import com.blazemhan.bankingsystem.entity.User;
import com.blazemhan.bankingsystem.enums.Role;
import com.blazemhan.bankingsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    public DatabaseSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        if (userRepository.findByEmail("admin@bank.com").isEmpty()) {

            User admin = new User();
            admin.setFirstName("System");
            admin.setLastName("Admin");
            admin.setEmail("admin@bank.com");
            admin.setPassword(passwordEncoder.encode("Admin@123"));

            // If single role:
            admin.setRole(Role.ADMIN);


            userRepository.save(admin);

            System.out.println("✅ Admin user seeded successfully.");
        }
    }


    }

