package com.karthik.CloudSentry.AwsService.dtos;

import lombok.Data;

@Data
public class ConnectAwsRequest {

    private String roleArn;

    private String region;
}