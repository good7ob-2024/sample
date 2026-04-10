package com.example.controller;

import com.example.service.S3DeleteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/s3")
public class S3Controller {

    private final S3DeleteService s3DeleteService;

    public S3Controller(S3DeleteService s3DeleteService) {
        this.s3DeleteService = s3DeleteService;
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Map<String, Object>> deleteFile(
            @RequestParam String bucket,
            @RequestParam String key) {

        Map<String, Object> response = new HashMap<>();

        boolean success = s3DeleteService.deleteObject(bucket, key);

        if (success) {
            response.put("success", true);
            response.put("message", "File deleted successfully");
            response.put("bucket", bucket);
            response.put("key", key);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Failed to delete file");
            response.put("bucket", bucket);
            response.put("key", key);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
