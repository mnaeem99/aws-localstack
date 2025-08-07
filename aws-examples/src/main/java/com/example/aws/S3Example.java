package com.example.aws;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.*;
import software.amazon.awssdk.services.s3.model.*;

public class S3Example {
    public static void main(String[] args) {
        S3Client s3 = S3Client.builder()
                .endpointOverride(java.net.URI.create("http://localhost:4566"))
                .region(Region.US_EAST_1)
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create("test", "test")))
                .build();

        String bucket = "my-local-bucket";

        // Create bucket
        s3.createBucket(CreateBucketRequest.builder().bucket(bucket).build());

        // Upload file
        s3.putObject(PutObjectRequest.builder()
                        .bucket(bucket)
                        .key("hello.txt")
                        .build(),
                software.amazon.awssdk.core.sync.RequestBody.fromString("Hello from Java"));

        // List objects
        s3.listObjects(ListObjectsRequest.builder().bucket(bucket).build())
                .contents()
                .forEach(obj -> System.out.println("Object: " + obj.key()));
    }
}
