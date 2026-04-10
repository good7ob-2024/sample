package com.example.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.DeleteObjectResponse;

@Slf4j
@Service
public class S3DeleteService {

    private final S3Client s3Client;

    public S3DeleteService(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    /**
     * Delete a file from S3 bucket
     *
     * @param bucketName the S3 bucket name
     * @param key        the object key (file path)
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteObject(String bucketName, String key) {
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
