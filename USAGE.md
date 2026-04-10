# Usage Guide

## Quick Start

### 1. Build and Run

```bash
# Navigate to the project directory
cd /Users/yangjian/Documents/sample

# Build the project
mvn clean package

# Run the application
mvn spring-boot:run
```

### 2. Test the Deletion Endpoint

Once the application is running, test the S3 delete functionality:

```bash
# Delete a file from S3
curl -X DELETE "http://localhost:8080/api/s3/delete?bucket=your-bucket-name&key=path/to/your/file.txt"
```

### 3. Expected Response

If successful:
```json
{
  "success": true,
  "message": "File deleted successfully",
  "bucket": "your-bucket-name",
  "key": "path/to/your/file.txt"
}
```

If failed:
```json
{
  "success": false,
  "message": "Failed to delete file",
  "bucket": "your-bucket-name",
  "key": "path/to/your/file.txt"
}
```

## Configuration

本项目使用本机配置的 AWS Profile，无需额外配置。确保你的 AWS credentials 已配置在：

- `~/.aws/credentials` - AWS credential文件
- `~/.aws/config` - AWS配置文件
- 或设置环境变量 `AWS_PROFILE` 指定要使用的profile

```bash
# 查看配置的profiles
cat ~/.aws/credentials

# 如果需要指定特定的profile
export AWS_PROFILE=your-profile-name
```

## Common Issues

### Issue: "Invalid access key" error
- Verify AWS credentials are correctly set
- Check if the credentials have S3 permissions

### Issue: "Access Denied" error
- Ensure the IAM user has DeleteObject permission for the S3 bucket
- Check the bucket policy allows deletion

### Issue: "The specified bucket does not exist"
- Verify the bucket name is correct
- Ensure the bucket exists in the specified AWS region

## Logging

Enable debug logging by setting in `application.yml`:

```yaml
logging:
  level:
    com.example: DEBUG
    software.amazon.awssdk: DEBUG
```

## Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=S3DeleteServiceTest

# Run with coverage
mvn test jacoco:report
```
