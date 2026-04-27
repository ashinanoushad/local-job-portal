# local-job-portal

A full-stack local job portal web application built with **Spring Boot**. It enables two types of users — **Employers** and **Employees** — to interact through a secure, role-based platform for job posting, application, and hiring.

## Features

- **Role-based authentication** via Spring Security (Employee, Employer, Admin roles)
- **Employers** can post jobs with title, description, pay rate, currency, and date range
- **Employees** can browse open jobs and submit applications with their expected rate
- **Employers** can review applicants and accept one, which closes the job to further applications
- **Admin** role can delete job listings
- Duplicate application prevention and closed-job guards
- Server-side rendered UI using Thymeleaf templates

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot, Spring MVC, Spring Security |
| Database | MySQL + Spring Data JPA (Hibernate) |
| Frontend | Thymeleaf, HTML/CSS |
| Build Tool | Maven |
| Utilities | Lombok, Spring Session |

## Getting Started

### Prerequisites
- Java 17+
- MySQL running on port `3306` with a database named `feba`
- Maven

### Run

```bash
# Set up the database
mysql -u root -p -e "CREATE DATABASE feba;"

# Run the app
./mvnw spring-boot:run
```

The app will be available at `http://localhost:8080`.

### Default DB Config
Set in `application.properties`:
- Host: `localhost`
- DB: `feba`
- Username: `root`
- Password: `root`

## Project Structure

```
src/main/java/com/yp/job4u/
├── config/         # Spring Security configuration
├── controller/     # MVC controllers (Job, JobAssignment, User)
├── model/          # JPA entities (User, Employee, Employer, Job, JobAssignment, Rating)
├── service/        # UserDetailsService implementation
└── view/           # Spring Data JPA repositories
```# local-job-portal
