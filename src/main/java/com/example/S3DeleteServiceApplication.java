package com.example;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.DeleteObjectResponse;

@Slf4j
@SpringBootApplication
public class S3DeleteServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(S3DeleteServiceApplication.class, args);
        log.info("app run");

        boolean ret = deleteObject("168-platform","tian/icon.png");
        log.info("ret = " + ret);

    }

    public static boolean deleteObject(String bucketName, String key) {
        S3Client s3Client = S3Client.builder().build();
        try {
            DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            DeleteObjectResponse response = s3Client.deleteObject(deleteObjectRequest);
            log.info("Successfully deleted file. Bucket: {}, Key: {}, Status: {}",
                    bucketName, key, response.sdkHttpResponse().statusCode());
            return true;
        } catch (Exception e) {
            log.error("Failed to delete file from S3. Bucket: {}, Key: {}, Error: {}",
                    bucketName, key, e.getMessage(), e);
            return false;
        }
    }
}
