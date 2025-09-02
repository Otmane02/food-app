package com.aababou.FoodApp.aws;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

/*
author otman
    */
@Configuration
public class AwsConfig {
    @Value("aws.s3.region")
    private String awsRegion;

    @Value("aws.s3.accessKeyId")
    private String awsAccessKeyId;

    @Value("aws.secretKeyId")
    private String awsSecretKeyId;

    @Bean
    public StaticCredentialsProvider staticCredentialsProvider() {
        return StaticCredentialsProvider.create(AwsBasicCredentials.create(awsAccessKeyId, awsSecretKeyId));
    }

    @Bean
    public S3Client s3Client(StaticCredentialsProvider credentialsProvider) {
        return  S3Client.builder()
                .region(Region.of(awsRegion))
                .credentialsProvider(credentialsProvider)
                .build();
    }
}
