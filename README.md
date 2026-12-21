
# ShramBazar – Backend

**A Flexible Workforce Marketplace | Connecting Job Seekers with Job Providers**

ShramBazar is a web-based workforce marketplace designed to connect individuals seeking flexible employment opportunities with businesses and individuals looking for temporary or short-term workers.

The platform makes employment more accessible by allowing job seekers to discover opportunities based on their skills and availability, while enabling job providers to publish vacancies and manage applications.

This repository contains the **backend implementation** of ShramBazar, developed using Java and Spring Boot.

## Key Features

- **Authentication & Authorization:** Secure user authentication using JWT and role-based access control.
- **Role Management:** Separate functionality for Job Seekers, Job Providers, and Administrators.
- **Job Management:** Job providers can create and manage job postings with relevant details and requirements.
- **Job Applications:** Job seekers can apply for opportunities and track application statuses.
- **Application Management:** Job providers can review applications and select suitable candidates.
- **User Profiles:** Support for user information, skills, experience, and availability.
- **Messaging:** Communication functionality between job seekers and providers.
- **Reviews & Ratings:** Feedback functionality following job completion.
- **Account Management:** User account operations with appropriate authorization.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming language |
| Spring Boot | Backend application framework |
| Spring Security | Authentication and authorization |
| Spring Data JPA / Hibernate | Database interaction and ORM |
| PostgreSQL | Relational database |
| JWT | Stateless authentication |
| Maven | Dependency and build management |
| REST APIs | Client-server communication |

## Application Roles

| Role | Responsibilities |
|---|---|
| JOB_SEEKER | Create a profile, explore opportunities, apply for jobs, and manage applications. |
| JOB_PROVIDER | Publish job opportunities, review applications, and manage hiring decisions. |
| ADMIN | Manage and oversee platform operations. |

## Application Workflow

1. Users register and authenticate with the platform.
2. Job providers publish opportunities with job descriptions, requirements, and schedules.
3. Job seekers explore available opportunities and submit applications.
4. Job providers review applications and make selection decisions.
5. Application statuses are updated throughout the recruitment process.
6. Communication between relevant users facilitates coordination.
7. Once a job is completed, users can provide reviews and ratings.

## Backend Architecture

The backend follows a layered architecture to maintain separation of concerns, improve maintainability, and organize application logic.

- **Controller Layer:** Handles incoming HTTP requests and API responses.
- **Service Layer:** Contains business logic and application operations.
- **Repository Layer:** Manages database operations using Spring Data JPA.
- **Entity Layer:** Defines database entities and their relationships.
- **DTO Layer:** Handles structured data transfer between the client and server.
- **Security Layer:** Manages authentication, authorization, JWT validation, and protected endpoints.

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java Development Kit (JDK)
- PostgreSQL
- Maven
- Git
- Postman (for API testing)

### 1. Clone the Repository

```bash
git clone <repository-url>
cd shrambazar
```

### 2. Create the Database

Create a PostgreSQL database:

```sql
CREATE DATABASE shrambazar;
```

### 3. Configure Database Credentials

Update your `application.properties` or `application.yml` file with your PostgreSQL connection details.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/shrambazar
spring.datasource.username=your_username
spring.datasource.password=your_password
```

Configure the remaining application properties and JWT secret according to your local environment.

### 4. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Alternatively, run the main Spring Boot application class from your IDE.

The backend runs on:

```text
http://localhost:8080
```

## Project Context

ShramBazar was developed as part of a **Social Innovation Project** at IIMS College, with a focus on **SDG 8 – Decent Work and Economic Growth**.

The project addresses the challenges of finding flexible employment opportunities and accessing short-term workforce services by providing a centralized platform for job seekers and job providers.

### Backend Contribution

Design and implementation of backend functionality, REST APIs, database integration, authentication, authorization, and application business logic using Java, Spring Boot, and PostgreSQL.

---

**ShramBazar – Making Flexible Work Opportunities More Accessible.**
