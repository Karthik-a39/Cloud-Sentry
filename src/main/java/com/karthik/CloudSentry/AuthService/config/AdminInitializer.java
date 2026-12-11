package com.karthik.CloudSentry.AuthService.config;

import com.karthik.CloudSentry.AuthService.entities.UserEntity;
import com.karthik.CloudSentry.AuthService.dtos.Role;
import com.karthik.CloudSentry.AuthService.repos.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class AdminInitializer {

    private final UserRepo userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initAdmin() {
        return args -> {

            if (userRepository.count() == 0) {

                UserEntity admin = new UserEntity();

                admin.setFullName("Administrator");
                admin.setEmail("karthik123@gmail.com");
                admin.setPassword(
                        passwordEncoder.encode("Karthik@123")
                );
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("✅ Default Admin Created");
            }
        };
    }
}