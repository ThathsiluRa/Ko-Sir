package com.tutorconnect.tutor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

/**
 * REST API for tutor operations.
 * Author: Mohotty
 *
 * Endpoints:
 *   POST   /api/tutors/register
 *   POST   /api/tutors/login
 *   GET    /api/tutors
 *   GET    /api/tutors/search?keyword=
 *   GET    /api/tutors/{id}
 *   PUT    /api/tutors/{id}
 *   POST   /api/tutors/{id}/availability
 */
@RestController
@RequestMapping("/api/tutors")
public class TutorController {

    private final TutorService tutorService;

    public TutorController(TutorService tutorService) {
        this.tutorService = tutorService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, Object> body) {
        try {
            Tutor tutor = tutorService.register(
                    (String) body.get("username"),
                    (String) body.get("password"),
                    (String) body.get("email"),
                    (String) body.get("fullName"),
                    (String) body.get("expertise"),
                    (String) body.get("bio"),
                    ((Number) body.getOrDefault("hourlyRate", 0.0)).doubleValue()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(toDto(tutor));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        return tutorService.login(body.get("username"), body.get("password"))
                .map(t -> ResponseEntity.ok(toDto(t)))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null));
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return tutorService.findAllByRating().stream().map(this::toDto).toList();
    }

    @GetMapping("/search")
    public List<Map<String, Object>> search(@RequestParam String keyword) {
        return tutorService.search(keyword).stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return tutorService.findById(id)
                .map(t -> ResponseEntity.ok(toDto(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Long id,
                                           @RequestBody Map<String, Object> body) {
        try {
            Tutor updated = tutorService.updateProfile(
                    id,
                    (String) body.get("expertise"),
                    (String) body.get("bio"),
                    ((Number) body.getOrDefault("hourlyRate", 0.0)).doubleValue()
            );
            return ResponseEntity.ok(toDto(updated));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/availability")
    public ResponseEntity<?> addAvailability(@PathVariable Long id,
                                              @RequestBody Map<String, String> body) {
        try {
            Tutor updated = tutorService.addAvailability(
                    id,
                    DayOfWeek.valueOf(body.get("dayOfWeek").toUpperCase()),
                    LocalTime.parse(body.get("startTime")),
                    LocalTime.parse(body.get("endTime"))
            );
            return ResponseEntity.ok(toDto(updated));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    private Map<String, Object> toDto(Tutor t) {
        return Map.of(
                "id",          t.getId(),
                "fullName",    t.getFullName(),
                "email",       t.getEmail(),
                "expertise",   t.getExpertise() != null ? t.getExpertise() : "",
                "bio",         t.getBio() != null ? t.getBio() : "",
                "hourlyRate",  t.getHourlyRate(),
                "rating",      t.getRating(),
                "totalReviews",t.getTotalReviews()
        );
    }
}
