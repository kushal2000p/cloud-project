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