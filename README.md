
# ShramBazar – Backend

**A Flexible Workforce Marketplace | Connecting Job Seekers with Job Providers**

[![Java](https://img.shields.io/badge/Java-21-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Backend-6DB33F)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-336791)](https://www.postgresql.org/)
[![Security](https://img.shields.io/badge/Security-JWT-blue)](https://jwt.io/)

**Repository:** [github.com/anchal-joshi/shrambazar-backend](https://github.com/anchal-joshi/shrambazar-backend)

## Overview

ShramBazar is a flexible workforce marketplace designed to connect people looking for short-term employment with businesses and individuals who need temporary workers.

Unlike traditional job portals that primarily focus on permanent positions and lengthy recruitment processes, ShramBazar focuses on flexible work opportunities lasting a few hours, days, or weeks.

For example:
- A shop looking for additional sales staff during the Dashain or Tihar shopping season.
- An event organizer needing temporary workers for a one-day event.
- A restaurant requiring extra staff during weekends or busy periods.
- A business looking for temporary helpers for a few days.
- Students or individuals seeking part-time opportunities alongside their studies or regular employment.

The platform provides a centralized space where job providers can publish opportunities and job seekers can share their skills and availability.

This repository contains the **backend implementation** of ShramBazar, developed using Java and Spring Boot.

## Key Features

### 1. Authentication & Role-Based Authorization
- Secure user authentication using JWT.
- Role-based access control.
- Separate permissions for Job Seekers, Job Providers, and Administrators.
- Protected endpoints for authenticated users.

### 2. Job Seeker Management
- Create and manage personal profiles.
- Add skills and relevant work experience.
- Set and update availability based on specific dates and time slots.
- Manage availability as schedules change.
- Discover opportunities that match their availability and skills.
- Apply for suitable short-term jobs.

### 3. Job Posting & Management
- Job providers can create, update, and manage job postings.
- Specify job descriptions, requirements, and work schedules.
- Publish opportunities lasting a few hours, days, or weeks.
- Reach individuals looking for temporary and flexible employment.

### 4. Job Application Management
- Job seekers can apply for available opportunities.
- Track application progress through different statuses.
- Job providers can review applications and select suitable candidates.
- Manage application decisions, including selected, not selected, withdrawn, and cancelled applications.

### 5. Messaging & Communication
- Communication functionality to facilitate interaction between job seekers and providers.
- Supports coordination between users during the hiring process.

### 6. Reviews & Ratings
- Users can provide feedback after a job is completed.
- Helps establish trust and accountability within the marketplace.

### 7. Administrative Management
- Dedicated administrator role.
- Administrative access to platform management functionality.

## How ShramBazar Works

The platform follows a straightforward workflow:

1. **Register:** Users create an account as a Job Seeker or Job Provider.
2. **Set Up Profile:** Job seekers provide their skills, experience, and other relevant information.
3. **Set Availability:** Job seekers specify the dates and time slots when they are available to work. They can update their availability whenever their schedules change.
4. **Post Opportunities:** Job providers publish temporary or short-term job opportunities with relevant details and schedules.
5. **Apply for Jobs:** Job seekers explore opportunities and apply for jobs that suit their availability.
6. **Review Applications:** Job providers review applications and select suitable candidates.
7. **Coordinate & Complete:** Selected users coordinate with providers, complete the job, and exchange feedback.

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
| JOB_SEEKER | Manage profiles, skills, experience, availability, and job applications. |
| JOB_PROVIDER | Publish job opportunities, review applications, and manage selections. |
| ADMIN | Oversee and manage platform operations. |

## Backend Architecture

The backend follows a layered architecture to maintain separation of concerns, improve maintainability, and organize application logic.

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and API responses. |
| Service | Implements business logic and application operations. |
| Repository | Handles database operations using Spring Data JPA. |
| Entity | Defines database entities and relationships. |
| DTO | Manages structured data transfer between the client and server. |
| Security | Handles JWT authentication, authorization, and protected endpoints. |

## Getting Started

### Prerequisites

Ensure that the following are installed:

- Java JDK 21
- PostgreSQL
- Maven
- Git
- Postman (for API testing)

### 1. Clone the Repository

```bash
git clone https://github.com/anchal-joshi/shrambazar-backend.git
cd shrambazar-backend
```

### 2. Create the Database

Create a PostgreSQL database:

```sql
CREATE DATABASE shrambazar;
```

### 3. Configure Application Properties

Update your `application.properties` or `application.yml` file with your local PostgreSQL credentials.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/shrambazar
spring.datasource.username=your_username
spring.datasource.password=your_password
```

Configure the remaining application properties, including the JWT secret, according to your local environment.

### 4. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Alternatively, open the project in IntelliJ IDEA and run the main Spring Boot application class.

The backend runs on:

```text
http://localhost:8080
```

## Project Context

ShramBazar was developed as part of a **Social Innovation Project at IIMS College**, focusing on **United Nations Sustainable Development Goal 8 (SDG 8): Decent Work and Economic Growth**.

The project aims to make flexible employment more accessible by bridging the gap between people seeking short-term work and organizations or individuals requiring temporary workforce support.

### Backend Contribution

Backend development using Java and Spring Boot, including REST API development, database integration, authentication, authorization, and implementation of core application business logic.

---

**ShramBazar – Making Flexible Work Opportunities More Accessible.**

[View Backend Repository](https://github.com/anchal-joshi/shrambazar-backend)
