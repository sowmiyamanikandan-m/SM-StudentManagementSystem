
package com.sowmiya.studentmanagementsystem;

import com.sowmiya.studentmanagementsystem.entity.Admin;
import com.sowmiya.studentmanagementsystem.repository.AdminRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminDataInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            if (adminRepository.findByUsername("admin").isEmpty()) {

                Admin admin = new Admin(
                        "admin",
                        passwordEncoder.encode("Admin@123"),
                        "ADMIN"
                );

                adminRepository.save(admin);
                System.out.println("Admin account created successfully!");
            }
        };
    }
}
