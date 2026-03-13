package com.tutorconnect.booking;

import com.tutorconnect.student.Student;
import com.tutorconnect.tutor.Tutor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * A booking represents a scheduled tutoring session between a Student and a Tutor.
 * Author: Amaranayaka
 */
@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tutor_id")
    private Tutor tutor;

    @Column(nullable = false)
    private LocalDateTime scheduledTime;

    /** Session duration in minutes. */
    private int durationMinutes = 60;

    private String subject;

    @Column(length = 500)
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Booking(Student student, Tutor tutor, LocalDateTime scheduledTime,
                   int durationMinutes, String subject, String notes) {
        this.student         = student;
        this.tutor           = tutor;
        this.scheduledTime   = scheduledTime;
        this.durationMinutes = durationMinutes;
        this.subject         = subject;
        this.notes           = notes;
    }
}
