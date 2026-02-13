# Journal Application

A Spring Boot application for managing personal journal entries. This application provides a RESTful API for creating, reading, updating, and deleting journal entries, along with user authentication and external API integrations for weather and quotes.

## Features

*   **User Authentication:** Secure registration and login using JWT (JSON Web Tokens).
*   **Journal Management:**
    *   Create new journal entries.
    *   View a list of journal entries with pagination and search support.
    *   Get details of a specific journal entry.
    *   Update existing journal entries.
    *   Soft-delete (archive) and hard-delete journal entries.
*   **External Integrations:**
    *   Fetches current weather information for a default location (Mumbai).
    *   Provides inspirational quotes.
*   **Security:** Role-based access control (though currently focused on user-level access).
*   **Database:** Uses MongoDB for data storage.
*   **Caching:** Redis integration (configured in dependencies).
*   **Scheduling:** Quartz scheduler integration.
*   **Email:** SendGrid integration for email services.

## Tech Stack

*   **Java:** 17
*   **Framework:** Spring Boot 3.2.7
*   **Database:** MongoDB
*   **Security:** Spring Security, JWT (jjwt)
*   **Build Tool:** Maven
*   **Other Libraries:**
    *   Lombok (for reducing boilerplate code)
    *   SpringDoc OpenAPI (Swagger UI for API documentation)
    *   Quartz Scheduler
    *   Redis (Spring Data Redis)
    *   SendGrid

## Getting Started

### Prerequisites

*   Java 17 or higher
*   Maven
*   MongoDB (running locally or a cloud instance like MongoDB Atlas)
*   Redis (optional, if caching features are enabled)

### Configuration

The application uses `application.yaml` and profile-specific configuration files (`application-dev.yaml`, `application-prod.yaml`).

**Environment Variables:**

You may need to set the following environment variables or update `src/main/resources/application-dev.yaml` with your own credentials for full functionality:

*   `PROFILE`: Active Spring profile (e.g., `dev`).
*   `QUOTE_API_KEY`: API key for the quote service.
*   `WEATHER_API_KEY`: API key for the weather service.
*   `SENDGRID_API_KEY`: API key for SendGrid email service.
*   Database credentials in `application-dev.yaml` (currently contains placeholder/example values).

### Installation

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd JournalApplication-clean
    ```

2.  **Build the project:**
    ```bash
    mvn clean install
    ```

3.  **Run the application:**
    ```bash
    mvn spring-boot:run -Dspring-boot.run.profiles=dev
    ```
    Or using the wrapper:
    ```bash
    ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
    ```

The application will start on port `8080` (defined in `application-dev.yaml`).

## API Documentation

Once the application is running, you can access the Swagger UI documentation at:

```
http://localhost:8080/swagger-ui.html
```

## API Endpoints

### Authentication (`/api/auth`)

*   `POST /register`: Register a new user.
*   `POST /login`: Login and receive a JWT token.

### Journal Entries (`/api/journals`)

*   `POST /`: Create a new journal entry.
*   `GET /`: List journal entries (supports pagination and search).
*   `GET /{id}`: Get a specific journal entry.
*   `PUT /{id}`: Update a journal entry.
*   `DELETE /{id}`: Hard delete a journal entry.
*   `DELETE /{id}/archive`: Soft delete (archive) a journal entry.

### User (`/user`)

*   `GET /greet`: Get a greeting message with weather and a quote.

## Project Structure

*   `src/main/java/com/anurag/journalapp`: Root package.
    *   `controller`: REST controllers.
    *   `dto`: Data Transfer Objects.
    *   `entity`: MongoDB entities.
    *   `repository`: Spring Data MongoDB repositories.
    *   `service`: Business logic services.
    *   `security`: Security configuration and utilities.
    *   `config`: Application configuration.
