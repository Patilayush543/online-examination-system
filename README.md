# Online Examination System

A full-stack Spring Boot MCQ examination portal with Student and Admin workflows, a modern navy-and-white Thymeleaf UI, and Docker support for Render deployment.

## Features

### Student Portal

- Register and log in with a student account.
- View and edit profile details.
- Review exam instructions before starting.
- Take interactive multiple-choice exams.
- Receive automatic grading and an instant result breakdown. Scores of 40% or higher pass.

### Admin Portal

- View the admin dashboard.
- Add subjects and create or browse MCQ questions for each subject.

## Technology

- Java 17 and Spring Boot 3.3.5
- Spring Web, Spring Data JPA, and Thymeleaf
- H2 in-memory datasource configuration
- Bootstrap 5.3.3, Google Fonts Inter, and custom CSS
- Maven
- Multi-stage Docker image for Render

> **Storage note:** The H2 datasource and JPA dependency are configured, but the current application stores student accounts, subjects, and questions in in-memory Java collections rather than persisting them through JPA. The configured admin account and sample questions are initialized when the app starts; registered students, subjects, and questions added through the admin portal are lost when the process restarts.

## Accounts

To enable the administrator account, set the `ADMIN_PASSWORD` environment variable before starting the application. The admin username is `admin`; the admin account is disabled when no password is configured. Students can register from the portal before logging in.

The sample question bank contains 10 questions for each of the four exam subjects.

## Project Structure

```text
online-examination-system/
├── Dockerfile
├── .dockerignore
├── pom.xml
├── run.bat
└── src/
    └── main/
        ├── java/com/example/onlineexaminationsystem/
        │   ├── *Controller.java
        │   ├── Student.java
        │   ├── Question.java
        │   ├── QuestionService.java
        │   └── AnswerService.java
        └── resources/
            ├── application.properties
            ├── templates/
            └── static/css/style.css
```

## Run Locally

Requires JDK 17 or newer and Maven.

### Option A — Maven

```bash
git clone https://github.com/Patilayush543/online-examination-system.git
cd online-examination-system
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080).

### Option B — Docker

```bash
docker build -t online-exam-system .
docker run -p 8080:8080 online-exam-system
```

Then open [http://localhost:8080](http://localhost:8080).

## Deploy to Render

The multi-stage `Dockerfile` builds the application with Maven and runs it on a Java 17 JRE image. Spring Boot binds to Render's dynamic `PORT` environment variable, falling back to port `8080` for local use.

The H2 datasource is in-memory and is recreated on restart. The app's seeded admin and sample questions are also initialized again at startup; student registrations and admin-added questions are not persistent.
