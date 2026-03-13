package com.tutorconnect.booking;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * REST API for booking operations.
 * Author: Amaranayaka
 *
 * Endpoints:
 *   POST   /api/bookings
 *   GET    /api/bookings
 *   GET    /api/bookings/{id}
 *   GET    /api/bookings/student/{studentId}
 *   GET    /api/bookings/tutor/{tutorId}
 *   PATCH  /api/bookings/{id}/confirm
 *   PATCH  /api/bookings/{id}/complete
 *   PATCH  /api/bookings/{id}/cancel
 */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        try {
            Booking booking = bookingService.create(
                    ((Number) body.get("studentId")).longValue(),
                    ((Number) body.get("tutorId")).longValue(),
                    LocalDateTime.parse((String) body.get("scheduledTime")),
                    (int) body.getOrDefault("durationMinutes", 60),
                    (String) body.get("subject"),
                    (String) body.getOrDefault("notes", "")
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(toDto(booking));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return bookingService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return bookingService.findById(id)
                .map(b -> ResponseEntity.ok(toDto(b)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/student/{studentId}")
    public List<Map<String, Object>> byStudent(@PathVariable Long studentId) {
        return bookingService.findByStudent(studentId).stream().map(this::toDto).toList();
    }

    @GetMapping("/tutor/{tutorId}")
    public List<Map<String, Object>> byTutor(@PathVariable Long tutorId) {
        return bookingService.findByTutor(tutorId).stream().map(this::toDto).toList();
    }

    @PatchMapping("/{id}/confirm")
    public ResponseEntity<?> confirm(@PathVariable Long id) {
        return applyStatusChange(id, "confirm");
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<?> complete(@PathVariable Long id) {
        return applyStatusChange(id, "complete");
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancel(@PathVariable Long id) {
        return applyStatusChange(id, "cancel");
    }

    private ResponseEntity<?> applyStatusChange(Long id, String action) {
        try {
            Booking updated = switch (action) {
                case "confirm"  -> bookingService.confirm(id);
                case "complete" -> bookingService.complete(id);
                case "cancel"   -> bookingService.cancel(id);
                default -> throw new IllegalArgumentException("Unknown action: " + action);
            };
            return ResponseEntity.ok(toDto(updated));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    private Map<String, Object> toDto(Booking b) {
        return Map.of(
                "id",              b.getId(),
                "studentId",       b.getStudent().getId(),
                "studentName",     b.getStudent().getFullName(),
                "tutorId",         b.getTutor().getId(),
                "tutorName",       b.getTutor().getFullName(),
                "scheduledTime",   b.getScheduledTime().toString(),
                "durationMinutes", b.getDurationMinutes(),
                "subject",         b.getSubject() != null ? b.getSubject() : "",
                "status",          b.getStatus().name(),
                "createdAt",       b.getCreatedAt().toString()
        );
    }
}
