# GenBoot Email Service - Help & Documentation

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Dependencies](#dependencies)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Configuration](#configuration)
  - [Required Properties](#required-properties)
  - [Example `application.yml`](#example-applicationyml)
- [Environment Variables](#environment-variables)
- [Building & Running](#building--running)
- [API Endpoints](#api-endpoints)
  - [Send Simple Email](#send-simple-email)
  - [Send Email with Attachment](#send-email-with-attachment)
  - [API Documentation](#api-documentation)
- [Testing](#testing)
- [Swagger & API Documentation](#swagger--api-documentation)
- [Extending & Customizing](#extending--customizing)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)
- [License](#license)
- [Contact](#contact)

---

## Overview

GenBoot Email Service is a robust Spring Boot microservice that exposes RESTful APIs for sending emails. It supports attachments, OAuth2 authentication (e.g., Gmail), and can be used standalone or integrated into larger systems.

---

## Features

- **Send Emails:** Plain text or HTML, to single or multiple recipients.
- **Attachments:** Support for file attachments.
- **OAuth2 Authentication:** Secure email sending (Gmail, etc.).
- **Swagger/OpenAPI:** Interactive API documentation.
- **Configurable:** SMTP and OAuth2 settings via config/environment.
- **Validation & Error Handling:** Robust input validation.
- **Testing:** Unit and integration tests included.

---

## Dependencies

Main dependencies (see [`pom.xml`](pom.xml) for details):

| Dependency                      | Usage & Explanation                                                                 |
|----------------------------------|------------------------------------------------------------------------------------|
| **spring-boot-starter-web**      | Provides RESTful web services and embedded Tomcat server.                          |
| **spring-boot-starter-mail**     | Enables email sending via SMTP, supports attachments and templates.                |
| **spring-boot-starter-validation** | Adds bean validation (JSR-380) for request DTOs.                                 |
| **spring-boot-starter-security** | Provides basic security features (used for securing endpoints if needed).          |
| **spring-boot-starter-test**     | Includes JUnit, Mockito, and Spring Test for unit/integration testing.             |
| **spring-boot-starter-actuator** | Exposes operational endpoints for monitoring and management.                       |
| **springdoc-openapi-ui**         | Generates Swagger UI and OpenAPI documentation for REST APIs.                      |
| **javax.mail**                   | Core JavaMail API for sending emails.                                              |
| **OAuth2 Client (spring-security-oauth2-client)** | Enables OAuth2 authentication for SMTP (e.g., Gmail).           |
| **Lombok**                       | Reduces boilerplate code (getters/setters, constructors) in Java classes.          |

**Note:** Some dependencies may be transitive or version-specific. See your `pom.xml` for exact versions.

---

## Project Structure

```
gb-email-service/
├── src/
│   ├── main/
│   │   ├── java/com/genboot/emailservice/   # Source code
│   │   └── resources/
│   │       └── application.yml              # Main config
│   └── test/
│       └── java/com/genboot/emailservice/   # Tests
│       └── resources/application-test.yml   # Test config
├── pom.xml                                  # Maven build file
├── HELP.md                                  # Documentation
```

---

## Prerequisites

- **Java 21+** (Spring Boot 3.x requirement)
- **Maven 3.9+** (build tool)
- **SMTP Credentials:** (e.g., Gmail OAuth2 client ID/secret, refresh token)
- **Internet Access:** For dependencies and SMTP

---

## Configuration

All settings are managed via [`src/main/resources/application.yml`](src/main/resources/application.yml) or environment variables.

### Required Properties

To start the service, you must configure the following properties (either in `application.yml` or as environment variables):

| Property Name                | Description                                         | Example Value                |
|------------------------------|-----------------------------------------------------|------------------------------|
| `EMAIL_CLIENT_ID`            | OAuth2 client ID for email provider                 | `your-google-client-id`      |
| `EMAIL_CLIENT_SECRET`        | OAuth2 client secret                               | `your-google-client-secret`  |
| `EMAIL_ACCESS_TOKEN`         | OAuth2 refresh token for SMTP access                | `your-refresh-token`         |
| `EMAIL_FROM_EMAIL`           | Sender email address                               | `your@email.com`             |
| `MAIL_SMTP_HOST`             | SMTP server host                                   | `smtp.gmail.com`             |
| `MAIL_SMTP_PORT`             | SMTP server port                                   | `587`                        |
| `MAIL_SMTP_AUTH_MECHANISMS`  | SMTP authentication mechanisms (e.g., XOAUTH2)      | `XOAUTH2`                    |

### Example `application.yml`

```yaml
email:
  client-id: ${EMAIL_CLIENT_ID}
  client-secret: ${EMAIL_CLIENT_SECRET}
  refresh-token: ${EMAIL_ACCESS_TOKEN}
  from-email: ${EMAIL_FROM_EMAIL}

mail:
  smtp:
    host: ${MAIL_SMTP_HOST}
    port: ${MAIL_SMTP_PORT}
    auth: true
    starttls:
      enable: true
    auto.mechanisms: ${MAIL_SMTP_AUTH_MECHANISMS}
    connectiontimeout: 10000
    timeout: 10000
    writetimeout: 10000

server:
  port: 8080
```

---

## Environment Variables

Set these before running the service:

- `EMAIL_CLIENT_ID`
- `EMAIL_CLIENT_SECRET`
- `EMAIL_ACCESS_TOKEN`
- `EMAIL_FROM_EMAIL`
- `MAIL_SMTP_HOST`
- `MAIL_SMTP_PORT`
- `MAIL_SMTP_AUTH_MECHANISMS`

---

## Building & Running

### Build

```sh
./mvnw clean package
```

### Run

```sh
java -jar target/email-service-0.0.1-SNAPSHOT.jar
```

Or run directly from your IDE using the main class.

---

## API Endpoints

### Send Simple Email

- **POST** `/api/email/send`
- **Content-Type:** `application/json`
- **Request Body:**
  ```json
  {
    "to": ["recipient@example.com"],
    "subject": "Test Email",
    "body": "This is a test email body.",
    "cc": ["cc@example.com"],
    "bcc": ["bcc@example.com"]
  }
  ```
- **Response:** `200 OK`  
  `"Email sent successfully."`

### Send Email with Attachment

- **POST** `/api/email/send-with-attachment`
- **Content-Type:** `multipart/form-data`
- **Form Data:**
  - `request` (JSON): Email metadata
  - `attachment` (file): File to attach
- **Response:** `200 OK`  
  `"Email with attachment sent successfully"`

### API Documentation

- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **OpenAPI JSON:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

---

## Testing

- **Run all tests:**
  ```sh
  ./mvnw test
  ```
- **Test config:** [`src/test/resources/application-test.yml`](src/test/resources/application-test.yml)

---

## Swagger & API Documentation

Interactive API docs are auto-generated using springdoc-openapi and Swagger.

- **Swagger UI:** `/swagger-ui.html`
- **OpenAPI JSON:** `/v3/api-docs`

---

## Extending & Customizing

- **Add Features:** Extend service/controller classes.
- **Change SMTP Provider:** Update SMTP settings in `application.yml`.
- **Customize Docs:** Edit Swagger config.

---

## Troubleshooting

| Issue                | Solution/Tip                                              |
|----------------------|----------------------------------------------------------|
| OAuth2 Issues        | Check credentials and scopes                             |
| SMTP Errors          | Verify host/port/auth mechanisms                         |
| Attachment Errors    | Ensure files are valid and not empty                     |
| Validation Errors    | API returns `400 Bad Request` for missing/invalid fields |

---

## Contributing

Pull requests and issues are welcome!  
Follow Java/Spring conventions and ensure all tests pass before submitting.

---

## License

Licensed under the Apache 2.0 License.

---

## Contact

- **API Support Team:** [support@genboot.com](mailto:support@genboot.com)

---

