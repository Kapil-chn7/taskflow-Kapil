# TaskFlow API

A backend REST API for managing tasks and projects. Built with Spring Boot and PostgreSQL.

## Tech I used

Java 21, Spring Boot 4.0.5, PostgreSQL 16, Flyway, Spring Security, JWT, BCrypt, Docker

## Migration File and Seed Sql

Please find migration schema & seed sql in /main/resources/db/migration.

## PostMan Collection

Please download it from this link 
https://drive.google.com/file/d/1I5gN48Fs7WU_P8GRhvpxvlNt66B7ddb-/view?usp=sharing

## How to run

### With Docker (recommended)

Copy the env file and fill in values

```
cp .env.example .env
docker compose up --build
```

API runs on http://localhost:8080

### Without Docker

You need Java 21, Maven and PostgreSQL running locally. Update application.properties with your DB details then

```
mvn spring-boot:run
```

## Environment variables

```
DB_NAME=taskflow
DB_USERNAME=postgres
DB_PASSWORD=yourpassword
JWT_SECRET=your-secret-key-minimum-32-characters
```

## Seed data

There is already some test data inserted on first run

```
Email: test@example.com
Password: Test@1234
```

## API endpoints

### Auth

POST /auth/register

```json
{
  "userName": "Kapil",
  "email": "kapil@example.com",
  "password": "Test@1234"
}
```

POST /auth/login

```json
{
  "email": "kapil@example.com",
  "password": "Test@1234"
}
```

Both return token and user info. Use the token in Authorization header as Bearer token for all other endpoints.

### Projects

GET /projects - get all your projects

POST /projects - create a project

GET /projects/:id - get a project

PATCH /projects/:id - update a project (only owner)

DELETE /projects/:id - delete a project (only owner)

GET /projects/:id/stats - task counts by status and assignee

### Tasks

GET /projects/:id/tasks - list tasks, supports ?status=todo&page=0&limit=10

POST /projects/:id/tasks - create a task

PATCH /tasks/:id - update a task

DELETE /tasks/:id - delete a task

## Error format

```json
{ "error": "some message" }
```

Validation errors look like

```json
{
  "error": "validation failed",
  "fields": {
    "email": "must not be blank"
  }
}
```

## Status codes

400 validation failed, 401 wrong credentials or missing token, 403 not your resource, 404 not found, 409 duplicate email, 500 something broke

## Running tests

```
mvn test
```

Note the integration tests need a real PostgreSQL DB running so run them with Docker up.

## What I would add with more time

refresh tokens, project member roles so you can invite people, task comments, file attachments, full text search on tasks, rate limiting on auth endpoints, more test coverage
