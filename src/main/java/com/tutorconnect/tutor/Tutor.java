package com.tutorconnect.tutor;

import com.tutorconnect.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Tutor entity.
 * Linked one-to-one with a User account.
 * Author: Mohotty
 */
@Entity
@Table(name = "tutors")
@Getter
@Setter
@NoArgsConstructor
public class Tutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String expertise;      // e.g. "Mathematics, Physics"

    @Column(length = 1000)
    private String bio;

    private double hourlyRate;     // in local currency

    private double rating = 0.0;   // average review rating

    private int totalReviews = 0;

    @OneToMany(mappedBy = "tutor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TutorAvailability> availabilities = new ArrayList<>();

    public Tutor(User user, String expertise, String bio, double hourlyRate) {
        this.user       = user;
        this.expertise  = expertise;
        this.bio        = bio;
        this.hourlyRate = hourlyRate;
    }

    public String getFullName() {
        return user != null ? user.getFullName() : "";
    }

    public String getEmail() {
        return user != null ? user.getEmail() : "";
    }
}
