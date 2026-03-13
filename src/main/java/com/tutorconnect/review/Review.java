package com.tutorconnect.review;

import com.tutorconnect.booking.Booking;
import com.tutorconnect.student.Student;
import com.tutorconnect.tutor.Tutor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Review left by a Student for a Tutor after a completed session.
 * One booking can only have one review.
 * Author: Abekoon
 */
@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "booking_id", unique = true)
    private Booking booking;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tutor_id")
    private Tutor tutor;

    @Min(1) @Max(5)
    @Column(nullable = false)
    private int rating;

    @Column(length = 1000)
    private String comment;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Review(Booking booking, Student student, Tutor tutor, int rating, String comment) {
        this.booking  = booking;
        this.student  = student;
        this.tutor    = tutor;
        this.rating   = rating;
        this.comment  = comment;
    }
}
