# TutorConnect

An online tutoring management system built with **Spring Boot** (Java) + **Thymeleaf** + **PostgreSQL/H2**.

## Team & Modules

| Member       | Module   | Endpoints                       |
|--------------|----------|---------------------------------|
| Ranasingha   | Admin    | `/admin/*` (full dashboard UI)  |
| Januka       | Student  | `/api/students/*`               |
| Mohotty      | Tutor    | `/api/tutors/*`                 |
| Amaranayaka  | Booking  | `/api/bookings/*`               |
| Abekoon      | Review   | `/api/reviews/*`                |
| Javeen       | AI       | `/api/ai/*`                     |

---

## Running Locally

### Requirements
- Java 17+
- Maven 3.8+

### Steps
```bash
# Clone the repo
git clone <your-repo-url>
cd TutorConnect

# Run (uses H2 in-memory database automatically)
./mvnw spring-boot:run
```

App starts at: http://localhost:8080

| URL                        | Description              |
|----------------------------|--------------------------|
| http://localhost:8080/admin/login | Admin dashboard login  |
| http://localhost:8080/h2-console  | H2 database console    |
| http://localhost:8080/api/students| Student REST API       |
| http://localhost:8080/api/tutors  | Tutor REST API         |
| http://localhost:8080/api/bookings| Booking REST API       |
| http://localhost:8080/api/reviews | Review REST API        |

**Demo login:** `admin` / `admin123`

---

## Deploying to Railway (free)

1. Create a free account at [railway.app](https://railway.app)
2. Create a new project → "Deploy from GitHub repo"
3. Add a PostgreSQL plugin — Railway sets `DATABASE_URL` automatically
4. Set environment variable: `SPRING_PROFILES_ACTIVE=prod`
5. Railway detects the `Procfile` and deploys

## Deploying to Heroku

```bash
heroku create tutorconnect-app
heroku addons:create heroku-postgresql:mini
heroku config:set SPRING_PROFILES_ACTIVE=prod
git push heroku main
```

---

## API Quick Reference

### Students
```
POST   /api/students/register    { username, password, email, fullName, program, yearOfStudy }
POST   /api/students/login       { username, password }
GET    /api/students
GET    /api/students/{id}
PUT    /api/students/{id}        { program, yearOfStudy }
DELETE /api/students/{id}
```

### Tutors
```
POST   /api/tutors/register      { username, password, email, fullName, expertise, bio, hourlyRate }
POST   /api/tutors/login         { username, password }
GET    /api/tutors
GET    /api/tutors/search?keyword=math
GET    /api/tutors/{id}
PUT    /api/tutors/{id}          { expertise, bio, hourlyRate }
POST   /api/tutors/{id}/availability  { dayOfWeek, startTime, endTime }
```

### Bookings
```
POST   /api/bookings             { studentId, tutorId, scheduledTime, durationMinutes, subject, notes }
GET    /api/bookings
GET    /api/bookings/{id}
GET    /api/bookings/student/{studentId}
GET    /api/bookings/tutor/{tutorId}
PATCH  /api/bookings/{id}/confirm
PATCH  /api/bookings/{id}/complete
PATCH  /api/bookings/{id}/cancel
```

### Reviews
```
POST   /api/reviews              { bookingId, rating, comment }
GET    /api/reviews
GET    /api/reviews/{id}
GET    /api/reviews/tutor/{tutorId}
GET    /api/reviews/student/{studentId}
```

---

## Project Structure

```
src/main/java/com/tutorconnect/
├── TutorConnectApplication.java
├── DataSeeder.java
├── user/          (shared User entity + Role enum)
├── admin/         (Ranasingha — AdminService, AdminController)
├── student/       (Januka — Student, StudentService, StudentController)
├── tutor/         (Mohotty — Tutor, TutorAvailability, TutorService, TutorController)
├── booking/       (Amaranayaka — Booking, BookingService, BookingController)
├── review/        (Abekoon — Review, ReviewService, ReviewController)
└── ai/            (Javeen — AiService, AiController [placeholder])

src/main/resources/
├── templates/admin/   (login.html, dashboard.html, users.html, bookings.html)
└── static/
    ├── css/           (admin.css, student.css, tutor.css, booking.css, review.css)
    └── js/            (admin.js)

members/               (per-member commit guide folders)
```
