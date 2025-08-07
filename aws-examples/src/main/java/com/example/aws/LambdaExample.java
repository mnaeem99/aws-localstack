package com.example.aws;

import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.lambda.*;
import software.amazon.awssdk.services.lambda.model.*;
import software.amazon.awssdk.auth.credentials.*;
import software.amazon.awssdk.regions.Region;

public class LambdaExample {
    public static void main(String[] args) {
        LambdaClient lambda = LambdaClient.builder()
            .endpointOverride(java.net.URI.create("http://localhost:4566"))
            .region(Region.US_EAST_1)
            .credentialsProvider(StaticCredentialsProvider.create(
                AwsBasicCredentials.create("test", "test")))
            .build();

        InvokeRequest request = InvokeRequest.builder()
            .functionName("hello-java")
            .payload(SdkBytes.fromUtf8String("{\"key\":\"value\"}"))
            .build();

        InvokeResponse response = lambda.invoke(request);
        System.out.println("Response: " + response.payload().asUtf8String());
    }
}
