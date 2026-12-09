package com.karthik.CloudSentry.auth.services;

import com.karthik.CloudSentry.auth.dtos.LoginRequest;
import com.karthik.CloudSentry.auth.dtos.RegisterRequest;
import com.karthik.CloudSentry.auth.dtos.Role;
import com.karthik.CloudSentry.auth.entities.UserEntity;
import com.karthik.CloudSentry.auth.repos.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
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

    public RegisterRequest getRegister(RegisterRequest req){
        UserEntity user= toEntity(req);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.VIEWER);
        userRepo.save(user);
        return toDto(user);

    }


    public Map<String,String> getLogin(LoginRequest req){
        Authentication auth=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(),req.getPassword()));
        if(auth==null){
            throw new RuntimeException("Do Registration First!!");
        }
        Map<String,String> loginDetails=new HashMap<>();
        loginDetails.put("msg","Login Successfully");
        loginDetails.put("email",auth.getName());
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
