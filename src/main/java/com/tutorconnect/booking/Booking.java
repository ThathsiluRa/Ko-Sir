package com.tutorconnect.booking;

import com.tutorconnect.student.Student;
import com.tutorconnect.tutor.Tutor;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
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

    private int durationMinutes = 60;

    private String subject;

    @Column(length = 500)
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Booking() {}

    public Booking(Student student, Tutor tutor, LocalDateTime scheduledTime,
                   int durationMinutes, String subject, String notes) {
        this.student         = student;
        this.tutor           = tutor;
        this.scheduledTime   = scheduledTime;
        this.durationMinutes = durationMinutes;
        this.subject         = subject;
        this.notes           = notes;
    }

    public Long          getId()                        { return id; }
    public Student       getStudent()                   { return student; }
    public void          setStudent(Student v)          { this.student = v; }
    public Tutor         getTutor()                     { return tutor; }
    public void          setTutor(Tutor v)              { this.tutor = v; }
    public LocalDateTime getScheduledTime()             { return scheduledTime; }
    public void          setScheduledTime(LocalDateTime v) { this.scheduledTime = v; }
    public int           getDurationMinutes()           { return durationMinutes; }
    public void          setDurationMinutes(int v)      { this.durationMinutes = v; }
    public String        getSubject()                   { return subject; }
    public void          setSubject(String v)           { this.subject = v; }
    public String        getNotes()                     { return notes; }
    public void          setNotes(String v)             { this.notes = v; }
    public BookingStatus getStatus()                    { return status; }
    public void          setStatus(BookingStatus v)     { this.status = v; }
    public LocalDateTime getCreatedAt()                 { return createdAt; }
}
