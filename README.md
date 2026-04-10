# S3 Delete Service

A simple Spring Boot service for deleting files from AWS S3.

## Project Structure

```
src/
├── main/
│   ├── java/com/example/
│   │   ├── S3DeleteServiceApplication.java    # Main application class
│   │   ├── config/
│   │   │   └── S3Config.java                  # S3 client configuration
│   │   ├── controller/
│   │   │   └── S3Controller.java              # REST API endpoints
│   │   └── service/
│   │       └── S3DeleteService.java           # Business logic
│   └── resources/
│       └── application.yml                    # Application configuration
└── test/
    └── java/com/example/
        └── service/
            └── S3DeleteServiceTest.java       # Unit tests
```

## Requirements

- Java 17 or higher
- Maven 3.6 or higher
- AWS credentials configured in `~/.aws/credentials` or via `AWS_PROFILE` environment variable

## Setup

### 1. Build the Project

```bash
mvn clean package
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Usage

### Delete a File from S3

**Endpoint:** `DELETE /api/s3/delete`

**Query Parameters:**
- `bucket` (required): S3 bucket name
- `key` (required): Object key (file path in the bucket)

**Example Request:**

```bash
curl -X DELETE "http://localhost:8080/api/s3/delete?bucket=my-bucket&key=path/to/file.txt"
```

**Success Response (200 OK):**

```json
{
  "success": true,
  "message": "File deleted successfully",
  "bucket": "my-bucket",
  "key": "path/to/file.txt"
}
```

**Error Response (500 Internal Server Error):**

```json
{
  "success": false,
  "message": "Failed to delete file",
  "bucket": "my-bucket",
  "key": "path/to/file.txt"
}
```

## Testing

Run the unit tests:

```bash
mvn test
```

## Dependencies

- Spring Boot 3.2.0
- AWS SDK for Java 2.24.0
- Lombok (optional, for reducing boilerplate)

## Notes

- The service uses AWS SDK v2 for Java
- Credentials are automatically loaded from the default AWS credential provider chain (e.g., `~/.aws/credentials`, environment variables, or IAM roles)
- Errors are logged with detailed information for debugging
