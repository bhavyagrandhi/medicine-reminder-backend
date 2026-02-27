package com.medicine.reminder.config;

import com.medicine.reminder.model.User;
import com.medicine.reminder.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // Check if admin already exists
        if (userRepository.findByEmail("admin@meditrack.com").isEmpty()) {

            User admin = new User();

            admin.setName("System Admin");
            admin.setEmail("admin@meditrack.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setAge(30);
            admin.setRole("ADMIN");

            userRepository.save(admin);

            System.out.println("Admin user created successfully!");
        }
    }
}