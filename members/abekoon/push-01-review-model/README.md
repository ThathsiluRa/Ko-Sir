# Push 1 — Review Model & Repository
**Member:** Abekoon | **Role:** Review module

## What to commit
- `src/main/java/com/tutorconnect/review/Review.java`
- `src/main/java/com/tutorconnect/review/ReviewRepository.java`

## Suggested commit message
```
feat(review): add Review entity and ReviewRepository

Review is OneToOne with Booking, ManyToOne with Student and Tutor.
Stores rating (1–5) and comment. Repository provides averageRatingByTutor
JPQL query used to update tutor rating after each review.
```
