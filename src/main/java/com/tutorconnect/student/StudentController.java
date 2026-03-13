package com.tutorconnect.student;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API for student operations.
 * Author: Januka
 *
 * Endpoints:
 *   POST   /api/students/register
 *   POST   /api/students/login
 *   GET    /api/students
 *   GET    /api/students/{id}
 *   PUT    /api/students/{id}
 *   DELETE /api/students/{id}
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /** Register a new student. */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, Object> body) {
        try {
            Student student = studentService.register(
                    (String) body.get("username"),
                    (String) body.get("password"),
                    (String) body.get("email"),
                    (String) body.get("fullName"),
                    (String) body.get("program"),
                    (int) body.getOrDefault("yearOfStudy", 1)
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(toDto(student));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /** Student login. */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        return studentService.login(body.get("username"), body.get("password"))
                .map(s -> ResponseEntity.ok(toDto(s)))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(null));
    }

    /** Get all students (admin / tutor use). */
    @GetMapping
    public List<Map<String, Object>> getAll() {
        return studentService.findAll().stream().map(this::toDto).toList();
    }

    /** Get one student by ID. */
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return studentService.findById(id)
                .map(s -> ResponseEntity.ok(toDto(s)))
                .orElse(ResponseEntity.notFound().build());
    }

    /** Update student program / year. */
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody Map<String, Object> body) {
        try {
            Student updated = studentService.update(
                    id,
                    (String) body.get("program"),
                    (int) body.getOrDefault("yearOfStudy", 1)
            );
            return ResponseEntity.ok(toDto(updated));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /** Deactivate a student account. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        try {
            studentService.deactivate(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // --- DTO mapper (keeps JPA entities out of the response) ---
    private Map<String, Object> toDto(Student s) {
        return Map.of(
                "id",            s.getId(),
                "studentNumber", s.getStudentNumber(),
                "fullName",      s.getFullName(),
                "email",         s.getEmail(),
                "program",       s.getProgram() != null ? s.getProgram() : "",
                "yearOfStudy",   s.getYearOfStudy()
        );
    }
}
