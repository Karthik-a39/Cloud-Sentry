package com.karthik.CloudSentry.AwsService.services;

import com.karthik.CloudSentry.AuthService.entities.UserEntity;
import com.karthik.CloudSentry.AwsService.dtos.AwsConnectionResponse;
import com.karthik.CloudSentry.AwsService.dtos.ConnectAwsRequest;
import com.karthik.CloudSentry.AwsService.dtos.ConnectionStatus;
import com.karthik.CloudSentry.AwsService.entities.AwsAccountConnection;
import com.karthik.CloudSentry.AwsService.repos.AwsAccountConnectionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sts.StsClient;
import software.amazon.awssdk.services.sts.model.AssumeRoleRequest;
import software.amazon.awssdk.services.sts.model.AssumeRoleResponse;
import software.amazon.awssdk.services.sts.model.GetCallerIdentityRequest;
import software.amazon.awssdk.services.sts.model.GetCallerIdentityResponse;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AwsConnectionService {

    private final AwsAccountConnectionRepo repository;
    private final StsClient stsClient;

    public AwsConnectionResponse connectAwsAccount(
            UserEntity user,
            ConnectAwsRequest request) {

        String externalId =
                "cloudsentry-" + UUID.randomUUID();

        if (request.getRoleArn() == null ||
                request.getRoleArn().isBlank()) {

            throw new RuntimeException("Invalid Role ARN");
        }

        try {

            AssumeRoleRequest roleRequest =
                    AssumeRoleRequest.builder()
                            .roleArn(request.getRoleArn())
                            .externalId(externalId)
                            .roleSessionName(
                                    "cloudsentry-session-" + user.getId()
                            )
                            .build();

            AssumeRoleResponse assumeRoleResponse =
                    stsClient.assumeRole(roleRequest);

            GetCallerIdentityResponse identityResponse =
                    stsClient.getCallerIdentity();

            AwsAccountConnection connection =
                    AwsAccountConnection.builder()
                            .user(user)
                            .awsAccountId(identityResponse.account())
                            .roleArn(request.getRoleArn())
                            .externalId(externalId)
                            .region(request.getRegion())
                            .status(ConnectionStatus.CONNECTED)
                            .connectedAt(LocalDateTime.now())
                            .build();

            repository.save(connection);

            return AwsConnectionResponse.builder()
                    .connectionId(connection.getId())
                    .awsAccountId(connection.getAwsAccountId())
                    .roleArn(connection.getRoleArn())
                    .region(connection.getRegion())
                    .status(connection.getStatus())
                    .message(
                            "AWS account connected successfully"
                    )
                    .build();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to connect AWS account : "
                            + e.getMessage()
            );
        }
    }

//    public AwsAccountConnection getConnection(
//            Long userId) {
//
//    }
//
//    public void disconnect(
//            Long connectionId) {
//
//    }
}