package com.karthik.CloudSentry.AuthService.services;

import com.karthik.CloudSentry.AuthService.dtos.LoginRequest;
import com.karthik.CloudSentry.AuthService.dtos.RegisterRequest;
import com.karthik.CloudSentry.AuthService.dtos.Role;
import com.karthik.CloudSentry.AuthService.entities.UserEntity;
import com.karthik.CloudSentry.AuthService.repos.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RegisterLoginService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public RegisterRequest getRegister(RegisterRequest req){
        UserEntity user= toEntity(req);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.VIEWER);
        userRepo.save(user);
        return toDto(user);

    }


    public Map<String, String> getLogin(LoginRequest req) {

        Authentication auth =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                req.getEmail(),
                                req.getPassword()
                        )
                );

        UserDetails userDetails =
                (UserDetails) auth.getPrincipal();

        String token =
                jwtService.generateToken(userDetails);

        Map<String, String> loginDetails =
                new HashMap<>();

        loginDetails.put("msg", "Login Successfully");
        loginDetails.put("email", userDetails.getUsername());
        loginDetails.put("token", token);

        return loginDetails;
    }

    private RegisterRequest toDto(UserEntity user) {
        return RegisterRequest.builder()
                .fullName(user.getFullName())
                .email(user.getEmail())
                .organizationName(user.getOrganization())
                .build();
    }

    private UserEntity toEntity(RegisterRequest req) {
        return UserEntity.builder().
                fullName(req.getFullName())
                .email(req.getEmail())
                .password(req.getPassword())
                .Organization(req.getOrganizationName())
                .build();
    }
}
