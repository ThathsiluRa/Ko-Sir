package com.tutorconnect.review;

import com.tutorconnect.booking.Booking;
import com.tutorconnect.student.Student;
import com.tutorconnect.tutor.Tutor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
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

    public Review() {}

    public Review(Booking booking, Student student, Tutor tutor, int rating, String comment) {
        this.booking  = booking;
        this.student  = student;
        this.tutor    = tutor;
        this.rating   = rating;
        this.comment  = comment;
    }

    public Long          getId()               { return id; }
    public Booking       getBooking()          { return booking; }
    public void          setBooking(Booking v) { this.booking = v; }
    public Student       getStudent()          { return student; }
    public void          setStudent(Student v) { this.student = v; }
    public Tutor         getTutor()            { return tutor; }
    public void          setTutor(Tutor v)     { this.tutor = v; }
    public int           getRating()           { return rating; }
    public void          setRating(int v)      { this.rating = v; }
    public String        getComment()          { return comment; }
    public void          setComment(String v)  { this.comment = v; }
    public LocalDateTime getCreatedAt()        { return createdAt; }
}
