# Push 1 — Initial Project Setup
**Member:** Ranasingha | **Role:** Admin

## What to commit in this push
- `pom.xml` (Maven config, all dependencies)
- `Procfile`, `system.properties`, `.gitignore`
- `src/main/resources/application.properties`
- `src/main/resources/application-prod.properties`
- `src/main/java/com/tutorconnect/TutorConnectApplication.java`
- `src/main/java/com/tutorconnect/user/Role.java`
- `src/main/java/com/tutorconnect/user/User.java`
- `src/main/java/com/tutorconnect/user/UserRepository.java`
- `src/main/java/com/tutorconnect/DataSeeder.java`

## Suggested commit message
```
feat: initial project setup and User model

Set up Spring Boot 3 project with Maven, H2/PostgreSQL dual config,
Heroku Procfile. Added base User entity with Role enum and UserRepository.
Added DataSeeder for demo data on startup.
```
