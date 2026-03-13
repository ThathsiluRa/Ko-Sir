package com.tutorconnect.tutor;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 * Represents a weekly recurring time slot when a tutor is available.
 * e.g. MONDAY 09:00 – 12:00
 * Author: Mohotty
 */
@Entity
@Table(name = "tutor_availabilities")
@Getter
@Setter
@NoArgsConstructor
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

    public TutorAvailability(Tutor tutor, DayOfWeek dayOfWeek,
                              LocalTime startTime, LocalTime endTime) {
        this.tutor     = tutor;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime   = endTime;
    }
}
