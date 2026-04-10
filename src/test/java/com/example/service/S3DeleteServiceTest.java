package com.example.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.DeleteObjectResponse;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class S3DeleteServiceTest {

    @Mock
    private S3Client s3Client;

    private S3DeleteService s3DeleteService;

    @BeforeEach
    void setUp() {
        s3DeleteService = new S3DeleteService(s3Client);
    }

    @Test
    void testDeleteObjectSuccess() {
        // Arrange
        String bucketName = "test-bucket";
        String key = "test-file.txt";

        DeleteObjectResponse mockResponse = DeleteObjectResponse.builder().build();
        when(s3Client.deleteObject(any(DeleteObjectRequest.class)))
                .thenReturn(mockResponse);

        // Act
        boolean result = s3DeleteService.deleteObject(bucketName, key);

        // Assert
        assertTrue(result);
    }

    @Test
    void testDeleteObjectFailure() {
        // Arrange
        String bucketName = "test-bucket";
        String key = "test-file.txt";

        when(s3Client.deleteObject(any(DeleteObjectRequest.class)))
                .thenThrow(new RuntimeException("S3 Error"));

        // Act
        boolean result = s3DeleteService.deleteObject(bucketName, key);

        // Assert
        assertTrue(!result);
    }
}
