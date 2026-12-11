package com.karthik.CloudSentry.AuthService.controllers;

import com.karthik.CloudSentry.AuthService.dtos.LoginRequest;
import com.karthik.CloudSentry.AuthService.dtos.RegisterRequest;
import com.karthik.CloudSentry.AuthService.services.RegisterLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RegisterLoginService registerLoginService;


    @PostMapping("/register")
    public ResponseEntity<RegisterRequest> getRegister(@RequestBody RegisterRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(registerLoginService.getRegister(req));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> getLogin(@RequestBody LoginRequest req){
        return ResponseEntity.status(HttpStatus.OK).body(registerLoginService.getLogin(req));
    }

    @GetMapping("/msg")
    public String getmsg(){
        return "Jwt validates successfully";
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {

        SecurityContextHolder.clearContext();

        return ResponseEntity.ok("Logged out successfully");
    }

}
