# Push 2 — Review Service
**Member:** Abekoon | **Role:** Review module

## What to commit
- `src/main/java/com/tutorconnect/review/ReviewService.java`

## Suggested commit message
```
feat(review): add ReviewService with submit and read operations

submit() validates booking is COMPLETED and not yet reviewed,
saves review then triggers TutorService.updateRating() to recalculate
the tutor's average rating. findByTutor, findByStudent, findAll.
```
