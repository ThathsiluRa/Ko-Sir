package com.tutorconnect.tutor;

import jakarta.persistence.*;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Table(name = "tutor_availabilities")
public class TutorAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tutor_id")
    private Tutor tutor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DayOfWeek dayOfWeek;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    public TutorAvailability() {}

    public TutorAvailability(Tutor tutor, DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime) {
        this.tutor     = tutor;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime   = endTime;
    }

    public Long      getId()               { return id; }
    public Tutor     getTutor()            { return tutor; }
    public void      setTutor(Tutor v)     { this.tutor = v; }
    public DayOfWeek getDayOfWeek()        { return dayOfWeek; }
    public void      setDayOfWeek(DayOfWeek v) { this.dayOfWeek = v; }
    public LocalTime getStartTime()        { return startTime; }
    public void      setStartTime(LocalTime v) { this.startTime = v; }
    public LocalTime getEndTime()          { return endTime; }
    public void      setEndTime(LocalTime v)   { this.endTime = v; }
}
