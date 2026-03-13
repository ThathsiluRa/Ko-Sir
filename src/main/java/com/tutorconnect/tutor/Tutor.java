package com.tutorconnect.tutor;

import com.tutorconnect.user.User;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tutors")
public class Tutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String expertise;

    @Column(length = 1000)
    private String bio;

    private double hourlyRate;

    private double rating = 0.0;

    private int totalReviews = 0;

    @OneToMany(mappedBy = "tutor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TutorAvailability> availabilities = new ArrayList<>();

    public Tutor() {}

    public Tutor(User user, String expertise, String bio, double hourlyRate) {
        this.user       = user;
        this.expertise  = expertise;
        this.bio        = bio;
        this.hourlyRate = hourlyRate;
    }

    public Long   getId()                                       { return id; }
    public User   getUser()                                     { return user; }
    public void   setUser(User v)                               { this.user = v; }
    public String getExpertise()                                { return expertise; }
    public void   setExpertise(String v)                        { this.expertise = v; }
    public String getBio()                                      { return bio; }
    public void   setBio(String v)                              { this.bio = v; }
    public double getHourlyRate()                               { return hourlyRate; }
    public void   setHourlyRate(double v)                       { this.hourlyRate = v; }
    public double getRating()                                   { return rating; }
    public void   setRating(double v)                           { this.rating = v; }
    public int    getTotalReviews()                             { return totalReviews; }
    public void   setTotalReviews(int v)                        { this.totalReviews = v; }
    public List<TutorAvailability> getAvailabilities()          { return availabilities; }
    public void   setAvailabilities(List<TutorAvailability> v)  { this.availabilities = v; }

    public String getFullName() { return user != null ? user.getFullName() : ""; }
    public String getEmail()    { return user != null ? user.getEmail()    : ""; }
}
