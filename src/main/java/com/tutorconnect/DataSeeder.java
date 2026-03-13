package com.tutorconnect;

import com.tutorconnect.booking.BookingService;
import com.tutorconnect.student.StudentService;
import com.tutorconnect.tutor.TutorService;
import com.tutorconnect.user.Role;
import com.tutorconnect.user.User;
import com.tutorconnect.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Seeds the database with demo data on first startup.
 * Only runs if no users exist yet.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository    userRepository;
    private final StudentService    studentService;
    private final TutorService      tutorService;
    private final BookingService    bookingService;

    public DataSeeder(UserRepository userRepository,
                      StudentService studentService,
                      TutorService tutorService,
                      BookingService bookingService) {
        this.userRepository = userRepository;
        this.studentService = studentService;
        this.tutorService   = tutorService;
        this.bookingService = bookingService;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;   // already seeded

        // --- Admin ---
        User admin = new User("admin", "admin123", "admin@tutorconnect.com",
                              "Ranasingha Admin", Role.ADMIN);
        userRepository.save(admin);

        // --- Tutors ---
        var t1 = tutorService.register("tutor_silva", "pass123",
                "silva@tutorconnect.com", "Dr. Silva",
                "Mathematics, Physics", "PhD in Applied Mathematics with 10 years teaching experience.", 25.0);

        var t2 = tutorService.register("tutor_perera", "pass123",
                "perera@tutorconnect.com", "Ms. Perera",
                "Computer Science, Java, OOP", "Software Engineer and part-time lecturer.", 30.0);

        // --- Students ---
        var s1 = studentService.register("januka_s", "pass123",
                "januka@student.lk", "Januka Kumara",
                "Computer Science", 2);

        var s2 = studentService.register("nimal_s", "pass123",
                "nimal@student.lk", "Nimal Bandara",
                "Mathematics", 1);

        // --- Bookings ---
        bookingService.create(s1.getId(), t2.getId(),
                LocalDateTime.now().plusDays(2).withHour(10).withMinute(0),
                60, "OOP Concepts", "Need help with inheritance and polymorphism.");

        bookingService.create(s2.getId(), t1.getId(),
                LocalDateTime.now().plusDays(1).withHour(14).withMinute(0),
                90, "Calculus", "Integration by parts.");

        System.out.println("=== TutorConnect demo data seeded successfully ===");
        System.out.println("    Admin login:  admin / admin123");
        System.out.println("    H2 Console:   http://localhost:8080/h2-console");
        System.out.println("    Admin panel:  http://localhost:8080/admin/login");
    }
}
