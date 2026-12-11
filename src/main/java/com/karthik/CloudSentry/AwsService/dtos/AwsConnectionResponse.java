package com.karthik.CloudSentry.AwsService.dtos;


import com.karthik.CloudSentry.AwsService.dtos.ConnectionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AwsConnectionResponse {

    private Long connectionId;

    private String awsAccountId;

    private String roleArn;

    private String region;

    private ConnectionStatus status;

    private String message;
}