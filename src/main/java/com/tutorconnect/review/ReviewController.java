package com.tutorconnect.review;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API for review operations.
 * Author: Abekoon
 *
 * Endpoints:
 *   POST  /api/reviews
 *   GET   /api/reviews
 *   GET   /api/reviews/{id}
 *   GET   /api/reviews/tutor/{tutorId}
 *   GET   /api/reviews/student/{studentId}
 */
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    /** Submit a review for a completed booking. */
    @PostMapping
    public ResponseEntity<?> submit(@RequestBody Map<String, Object> body) {
        try {
            Review review = reviewService.submit(
                    ((Number) body.get("bookingId")).longValue(),
                    (int) body.get("rating"),
                    (String) body.getOrDefault("comment", "")
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(toDto(review));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return reviewService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return reviewService.findById(id)
                .map(r -> ResponseEntity.ok(toDto(r)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tutor/{tutorId}")
    public List<Map<String, Object>> byTutor(@PathVariable Long tutorId) {
        return reviewService.findByTutor(tutorId).stream().map(this::toDto).toList();
    }

    @GetMapping("/student/{studentId}")
    public List<Map<String, Object>> byStudent(@PathVariable Long studentId) {
        return reviewService.findByStudent(studentId).stream().map(this::toDto).toList();
    }

    private Map<String, Object> toDto(Review r) {
        return Map.of(
                "id",          r.getId(),
                "bookingId",   r.getBooking().getId(),
                "studentName", r.getStudent().getFullName(),
                "tutorName",   r.getTutor().getFullName(),
                "rating",      r.getRating(),
                "comment",     r.getComment() != null ? r.getComment() : "",
                "createdAt",   r.getCreatedAt().toString()
        );
    }
}
