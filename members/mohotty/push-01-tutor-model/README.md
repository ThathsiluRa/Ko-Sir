# Push 1 — Tutor Model & Availability Entity
**Member:** Mohotty | **Role:** Tutor module

## What to commit
- `src/main/java/com/tutorconnect/tutor/Tutor.java`
- `src/main/java/com/tutorconnect/tutor/TutorAvailability.java`

## Suggested commit message
```
feat(tutor): add Tutor and TutorAvailability entities

Tutor stores expertise, bio, hourlyRate, rating, totalReviews.
TutorAvailability holds weekly recurring slots (DayOfWeek + start/end time).
OneToOne with User, OneToMany with TutorAvailability.
```
