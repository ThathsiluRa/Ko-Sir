# Contributing to TutorConnect

Each member must make **3–5 commits** that clearly relate to their module.
Your professor will review the git log — each push should contain meaningful,
focused changes (not one giant dump of all files at once).

---

## Ranasingha — Admin (5 pushes)

| # | Files | Commit message |
|---|-------|----------------|
| 1 | pom.xml, configs, User, DataSeeder | `feat: initial project setup and User model` |
| 2 | AdminService.java | `feat(admin): add AdminService with dashboard stats and user management` |
| 3 | AdminController.java | `feat(admin): add AdminController with login, dashboard, user and booking routes` |
| 4 | login.html, dashboard.html, users.html, bookings.html, admin.css, admin.js | `feat(admin): complete admin dashboard UI with Thymeleaf templates` |
| 5 | README.md, CONTRIBUTING.md, bug fixes | `chore: final integration, add README and CONTRIBUTING docs` |

---

## Januka — Student (4 pushes)

| # | Files | Commit message |
|---|-------|----------------|
| 1 | Student.java, StudentRepository.java | `feat(student): add Student entity and StudentRepository` |
| 2 | StudentService.java | `feat(student): add StudentService with registration, login and CRUD` |
| 3 | StudentController.java | `feat(student): add StudentController REST API` |
| 4 | student.css | `feat(student): add student module CSS stylesheet` |

---

## Mohotty — Tutor (5 pushes)

| # | Files | Commit message |
|---|-------|----------------|
| 1 | Tutor.java, TutorAvailability.java | `feat(tutor): add Tutor and TutorAvailability entities` |
| 2 | TutorRepository.java | `feat(tutor): add TutorRepository with expertise search and rating sort` |
| 3 | TutorService.java | `feat(tutor): add TutorService with registration, profile and availability` |
| 4 | TutorController.java | `feat(tutor): add TutorController REST API` |
| 5 | tutor.css | `feat(tutor): add tutor module CSS stylesheet` |

---

## Amaranayaka — Booking (3 pushes)

| # | Files | Commit message |
|---|-------|----------------|
| 1 | BookingStatus.java, Booking.java, BookingRepository.java | `feat(booking): add Booking entity, BookingStatus enum and BookingRepository` |
| 2 | BookingService.java | `feat(booking): add BookingService with create, confirm, complete, cancel` |
| 3 | BookingController.java, booking.css | `feat(booking): add BookingController REST API and booking CSS` |

---

## Abekoon — Review (4 pushes)

| # | Files | Commit message |
|---|-------|----------------|
| 1 | Review.java, ReviewRepository.java | `feat(review): add Review entity and ReviewRepository` |
| 2 | ReviewService.java | `feat(review): add ReviewService with submit and read operations` |
| 3 | ReviewController.java | `feat(review): add ReviewController REST API` |
| 4 | review.css | `feat(review): add review module CSS stylesheet` |

---

## Javeen — AI (3 pushes)

| # | Files | Commit message |
|---|-------|----------------|
| 1 | AiService.java, AiController.java | `feat(ai): scaffold AI module with placeholder endpoints` |
| 2 | AI implementation files | `feat(ai): implement AI tutor recommendation and chatbot` |
| 3 | Integration + tests | `feat(ai): integrate and test AI features with rest of application` |

---

## Git workflow

```bash
# One-time setup
git init
git remote add origin <your-github-repo-url>

# For each push (example for Push 1)
git add pom.xml Procfile .gitignore system.properties
git add src/main/resources/application.properties
git add src/main/java/com/tutorconnect/TutorConnectApplication.java
# ... add all files for this push
git commit -m "feat: initial project setup and User model"
git push origin main
```

> **Tip:** Stage only the files listed for each push — don't do `git add .`
> on everything at once or it will look like one person did all the work.
