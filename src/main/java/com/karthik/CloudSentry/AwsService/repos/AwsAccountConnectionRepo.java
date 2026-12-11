package com.karthik.CloudSentry.AwsService.repos;

import com.karthik.CloudSentry.AwsService.entities.AwsAccountConnection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AwsAccountConnectionRepo extends JpaRepository<AwsAccountConnection, Long> {
}
