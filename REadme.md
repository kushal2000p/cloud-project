# JobTrack Cloud

A Java Spring Boot REST API for managing job applications, developed as a hands-on backend and cloud engineering learning project.

## Technologies
- Java 21
- Spring Boot
- Gradle
- Postman
- Git and GitHub

## Features
- Create job applications
- Retrieve all job applications
- Retrieve an application by ID
- Update job applications
- Delete job applications
- Application health monitoring

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/jobs | Retrieve all jobs |
| GET | /api/jobs/{id} | Retrieve a specific job |
| POST | /api/jobs | Create a job |
| PUT | /api/jobs/{id} | Update a job |
| DELETE | /api/jobs/{id} | Delete a job |

## Architecture

Controller → Service → Model

## Run Locally

Run `./gradlew bootRun` from the project directory.

The API runs at http://localhost:8080.

## Current Limitations

Job application data is stored in memory and resets when the application restarts. Production-grade validation, concurrency handling, authentication and persistent storage are not yet implemented.

## Upcoming Features

- PostgreSQL database integration
- Spring Data JPA and Hibernate
- Input validation and exception handling
- Authentication and authorization
- Docker and CI/CD
- AWS cloud deployment

## Day 3 — Database Integration

### Implemented Features
- Migrated the project from Gradle to Maven.
- Configured Java 21.
- Integrated MySQL with Spring Boot.
- Configured Spring Data JPA and Hibernate.
- Converted JobApplication into a JPA entity.
- Implemented JobRepository using JpaRepository.
- Replaced in-memory storage with persistent database storage.
- Maintained Controller, Service and Repository layered architecture.
- Configured database credentials using environment variables.
- Tested CRUD operations using Postman.
- Verified data persistence after application restart.

### Technology Stack

- Java 21
- Spring Boot 4.2.1
- Maven
- Spring Data JPA
- Hibernate
- MySQL
- Postman
- Git and GitHub

### Database Schema

Table: `job_applications`

| Column | Type |
|---|---|
| id | BIGINT, Primary Key, Auto Increment |
| company | VARCHAR(255) |
| job_title | VARCHAR(255) |
| status | VARCHAR(255) |

### REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/jobs | Retrieve all jobs |
| GET | /api/jobs/{id} | Retrieve a specific job |
| POST | /api/jobs | Create a job application |
| PUT | /api/jobs/{id} | Update a job application |
| DELETE | /api/jobs/{id} | Delete a job application |

### Database Configuration

Create a MySQL database named `jobtrack_db` and configure the `DB_PASSWORD` environment variable before starting the application.

Database passwords are not stored in the source code.

# JobTrack Cloud

A RESTful backend application for managing and tracking job
applications, built using Java, Spring Boot and MySQL.

## Features

- Create, retrieve, update and delete job applications
- Track job application status
- Persistent data storage using MySQL
- Request validation using Jakarta Bean Validation
- Custom exception handling
- Centralized error responses
- Layered backend architecture

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Bean Validation
- Postman
- Git and GitHub

## Project Architecture

Client → Controller → Service → Repository → MySQL

The project follows a layered architecture to maintain
separation of concerns and improve maintainability.

## REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/jobs | Retrieve all jobs |
| GET | /api/jobs/{id} | Retrieve a specific job |
| POST | /api/jobs | Create a job application |
| PUT | /api/jobs/{id} | Update a job application |
| DELETE | /api/jobs/{id} | Delete a job application |

## Example Request

POST /api/jobs

```json
{
    "company": "SAP",
    "jobTitle": "Java Backend Developer",
    "status": "APPLIED"
}
```

## Supported Job Statuses

- APPLIED
- INTERVIEW
- OFFERED
- REJECTED

## HTTP Status Codes

| Status | Description |
|--------|-------------|
| 200 | Successful request |
| 201 | Resource created |
| 204 | Resource deleted |
| 400 | Invalid request |
| 404 | Resource not found |

## Validation and Exception Handling

The application validates incoming requests and provides
meaningful error messages using custom exceptions and
global exception handling.

Example validation error:

```json
{
    "company": "Company name is required"
}
```

Example resource not found error:

```json
{
    "error": "Job application not found with ID: 9999"
}
```

## Getting Started

### Prerequisites

- JDK compatible with the project's pom.xml
- Maven
- MySQL
- IntelliJ IDEA or another Java IDE

### Installation

Clone the repository:

```bash
git clone https://github.com/kushal2000p/cloud-project.git
cd cloud-project
```

Create a local MySQL database and configure the database
connection in application.properties.

Do not commit database credentials to GitHub.

Run the application:

```bash
./mvnw spring-boot:run
```

The API is available at:

http://localhost:8080/api/jobs

## Development Roadmap

- [x] Day 1 - Spring Boot and REST API setup
- [x] Day 2 - CRUD operations
- [x] Day 3 - MySQL and Spring Data JPA integration
- [x] Day 4 - Validation and exception handling
- [ ] DTOs and entity mapping
- [ ] Unit and integration testing
- [ ] Spring Security and JWT authentication
- [ ] Docker containerization
- [ ] CI/CD pipeline
- [ ] Cloud deployment

## Author

Kushal

GitHub: https://github.com/kushal2000p

## Project Status

Under active development.
## Day 5 — Advanced REST API Features

### Implemented Features
- Filter job applications by status.
- Search by company name with partial and case-insensitive matching.
- Search by job title.
- Bulk creation of job applications.
- Dynamic ascending and descending sorting.
- Database-level pagination using Spring Data JPA.
- Combined pagination and sorting.
- Validation of pagination and sorting parameters.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/jobs` | Retrieve all jobs |
| GET | `/api/jobs/{id}` | Retrieve a job by ID |
| POST | `/api/jobs` | Create a job |
| PUT | `/api/jobs/{id}` | Update a job |
| DELETE | `/api/jobs/{id}` | Delete a job |
| GET | `/api/jobs?status=APPLIED` | Filter by status |
| GET | `/api/jobs/search?company=SAP` | Search by company |
| GET | `/api/jobs/search/title?jobTitle=Java` | Search by job title |
| POST | `/api/jobs/bulk` | Create multiple jobs |
| GET | `/api/jobs/sort` | Retrieve sorted jobs |
| GET | `/api/jobs/page` | Retrieve paginated and sorted jobs |

### Pagination and Sorting Parameters

| Parameter | Default | Description |
|---|---|---|
| `page` | `0` | Zero-based page number |
| `size` | `5` | Records per page (1–100) |
| `sortBy` | `id` | Entity field used for sorting |
| `direction` | `asc` | Ascending or descending order |

Example:

`GET /api/jobs/page?page=0&size=5&sortBy=company&direction=asc`

### Technical Concepts Learned

- Spring Data JPA Derived Query Methods
- JpaRepository and saveAll()
- Request Parameters
- Pageable and PageRequest
- Page and Sort
- Input Validation
- Database-Level Pagination
- REST API Design
- API Testing with Postman

### Outcome

JobTrack Cloud now supports advanced data retrieval, searching, filtering, sorting and pagination using Spring Boot, Hibernate and MySQL.