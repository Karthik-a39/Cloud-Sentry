package com.karthik.CloudSentry.AwsService.controllers;

import com.karthik.CloudSentry.AuthService.entities.UserEntity;
import com.karthik.CloudSentry.AuthService.repos.UserRepo;
import com.karthik.CloudSentry.AwsService.dtos.AwsConnectionResponse;
import com.karthik.CloudSentry.AwsService.dtos.ConnectAwsRequest;
import com.karthik.CloudSentry.AwsService.services.AwsConnectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/aws")
@RequiredArgsConstructor


public class AwsConnectionController {

    private final AwsConnectionService awsConnectionService;
    private final UserRepo userRepo;

    @PostMapping("/connect")
    public ResponseEntity<AwsConnectionResponse> connectAccount(
            @RequestBody ConnectAwsRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        UserEntity user =
                userRepo.findByEmail(email)
                        .orElseThrow(
                                () -> new RuntimeException("User not found")
                        );
        AwsConnectionResponse response =
                awsConnectionService.connectAwsAccount(
                        user,
                        request
                );

        return ResponseEntity.ok(response);
    }
}